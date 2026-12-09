import test from "node:test"
import assert from "node:assert/strict"
import { apiFetch } from "../src/backend/http.ts"
import { createStudyGateway } from "../src/backend/index.ts"
import { runCourse } from "../src/backend/learning.ts"
import { addAccount, credentialsFor } from "../src/backend/auth.ts"
import { qrLoginBoth } from "../src/backend/qr.ts"
import { decryptField } from "../src/backend/crypto.ts"

function fs(files: Record<string, string> = {}) {
  return { files, readFile: (p: string) => files[p] ?? null, writeFile: (p: string, s: string) => { files[p] = s }, mkdir: () => {} }
}

test("review fix: apiFetch retries on 90901 in body", async () => {
  const seen: string[] = []
  let token = "old"
  const res = await apiFetch({
    fetchImpl: async (_u, init) => {
      seen.push(String(new Headers(init.headers).get("Authorization")))
      return new Response(JSON.stringify(seen.length === 1 ? { errorCode: 90901 } : { ok: true }), { status: 200 })
    },
    token: () => token,
    refresh: async () => { token = "new"; return token },
  }, "/x")
  assert.deepEqual(seen, ["Bearer__old", "Bearer__new"])
  assert.equal((await res.json()).ok, true)
})

test("review fix: addAccount preserves existing env accounts", () => {
  const store = fs({ ".env": "MOOC_LOGIN=a\nMOOC_PASS=1\nOTHER=x\n" })
  addAccount(store, "b", "2")
  assert.match(store.files[".env"], /MOOC_LOGIN=a/)
  assert.match(store.files[".env"], /MOOC_PASS=1/)
  assert.match(store.files[".env"], /OTHER=x/)
  assert.match(store.files[".env"], /MOOC_LOGIN=b/)
  addAccount(store, "a", "3")
  assert.match(store.files[".env"], /MOOC_LOGIN=a\nMOOC_PASS=3/)
})

test("review fix: credentialsFor uses current account", () => {
  const store = fs({ ".env": "MOOC_LOGIN=l\nMOOC_PASS=pw\n" })
  assert.deepEqual(credentialsFor(store, { MOOC_USER: "u", MOOC_PWD: "p", MOOC_LOGIN: "l", MOOC_PASS: "pw" }, "l"), { username: "l", password: "pw" })
  assert.equal(credentialsFor(store, {}, "x"), null)
})

test("review fix: runCourse iterates sections and reports section ids", async () => {
  const seen: string[] = []
  const result = await runCourse({
    fetchImpl: async (url: string) => {
      seen.push(url)
      const remainingTime = url.includes("s1") ? 0 : (seen.filter((u) => u.includes("s2")).length > 1 ? 0 : 10)
      return new Response(JSON.stringify({ remainingTime }), { status: 200 })
    },
    token: () => "t",
    sections: async () => ({ library: false, sections: [
      { sectionId: "s1", type: 6, finish: 2 },
      { sectionId: "s2", type: 6, finish: 0 },
    ] }),
  } as any, "c1")
  assert.equal(result.ok, true)
  assert.ok(seen.some((u) => u.includes("start-progress/s2")))
  assert.ok(!seen.some((u) => u.includes("start-progress/c1")))
})

test("review fix: QR returns token, uses uuid/openId, and supports cancel", async () => {
  const calls: string[] = []
  const result = await qrLoginBoth({
    token: () => "",
    fetchImpl: async (url: string) => {
      calls.push(url)
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "app-uuid", data: "AA==" }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({ access_token: "app-token", userid: "app-user" }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
  } as any)
  assert.equal(result.token, "app-token")
  const checkUrl = calls.find((u) => u.includes("loginCheck")) ?? ""
  assert.ok(checkUrl)
  assert.equal(decryptField(new URL(checkUrl).searchParams.get("uuid") ?? ""), "app-uuid")
  assert.equal(decryptField(new URL(checkUrl).searchParams.get("organizationId") ?? ""), "1")

  await assert.rejects(() => qrLoginBoth({
    token: () => "",
    signal: { aborted: true } as any,
    fetchImpl: async () => new Response("{}", { status: 200 }),
  } as any), /取消/)
})

test("review fix: gateway saves QR token and current-account refresh", async () => {
  const store = fs({ ".env": "MOOC_USER=u\nMOOC_PWD=p\nMOOC_LOGIN=l\nMOOC_PASS=pw\n" })
  const gateway = createStudyGateway({
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "q", data: "AA==" }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({ access_token: "qr-token", userid: "qr-user" }), { status: 200 })
      if (url.includes("app-login")) return new Response(JSON.stringify({ access_token: "fresh" }), { status: 200 })
      if (url.includes("detail-hour-member")) return new Response(JSON.stringify({ hourSelf: 1, requireCourseHour: 2 }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    fs: store,
    env: { MOOC_USER: "u", MOOC_PWD: "p", MOOC_LOGIN: "l", MOOC_PASS: "pw" },
    now: () => 1,
    user: "u",
  } as any)
  const result = await gateway.qrLoginBoth({ signal: undefined })
  assert.equal(result.token, "qr-token")
  assert.equal(JSON.parse(store.files["tokens/mooc_token.qr-user.json"]).access_token, "qr-token")
  await gateway.setUser("l")
  assert.equal((await gateway.hoursSelf()).hourSelf, 1)
})

test("review fix: runHours uses parsed task hours and filters runnable", async () => {
  const store = fs()
  const gateway = createStudyGateway({
    fetchImpl: async (url: string) => {
      if (url.includes("personCourse-list")) return new Response(JSON.stringify({ items: [
        { id: "a", businessType: 1, status: 2, finishStatus: 0, courseHour: 3 },
        { id: "b", businessType: 3, status: 1, finishStatus: 0, courseHour: 4 },
      ] }), { status: 200 })
      if (url.includes("human/task")) return new Response(JSON.stringify({ items: [] }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    fs: store, env: {}, now: () => 1, user: "u",
  } as any)
  const selected = await gateway.runHours("4")
  assert.deepEqual(selected.map((r: any) => r.bid), ["a"])
})

test("review fix: credentialsFor branch fallbacks", () => {
  assert.equal(credentialsFor(fs({}), { MOOC_LOGIN: "l" }, "l"), null)
  assert.deepEqual(credentialsFor(fs({}), { MOOC_USER: "u", MOOC_PASS: "p" }, "u"), { username: "u", password: "p" })
  assert.equal(credentialsFor(fs({}), { MOOC_USER: "u" }, "u"), null)
  assert.deepEqual(credentialsFor(fs({ ".env": "MOOC_USER=x\nMOOC_PWD=y\n" }), {}, "x"), { username: "x", password: "y" })
  assert.deepEqual(credentialsFor(fs({ ".env": "MOOC_LOGIN=z\n" }), {}, "z"), null)
})

test("review fix: apiFetch ignores non-JSON body", async () => {
  let calls = 0
  const res = await apiFetch({
    fetchImpl: async () => { calls += 1; return new Response("not json", { status: 200 }) },
    token: () => "t",
    refresh: async () => "n",
  }, "/x")
  assert.equal(res.status, 200)
  assert.equal(calls, 1)
})

test("review fix: gateway stores WeChat QR token source", async () => {
  const store = fs()
  const gateway = createStudyGateway({
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "a" }), { status: 200 })
      if (url.includes("loginCheck")) return new Response("{}", { status: 200 })
      if (url.includes("createQRCode")) return new Response(JSON.stringify({ uuid: "w" }), { status: 200 })
      if (url.includes("checkUUIDStatus")) return new Response(JSON.stringify({ status: true, openId: "o" }), { status: 200 })
      if (url.includes("weChat-auth")) return new Response(JSON.stringify({ access_token: "wx", userid: "wx-user" }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    fs: store, env: {}, now: () => 1, user: "u",
  } as any)
  const result = await gateway.qrLoginBoth({ signal: undefined })
  assert.equal(result.kind, "wechat")
  assert.equal(JSON.parse(store.files["tokens/mooc_token.wx-user.json"]).token_source, "qr-wechat")
})

test("review fix: gateway learning path logs and section type fallback", async () => {
  let starts = 0
  const gateway = createStudyGateway({
    fetchImpl: async (url: string) => {
      if (url.includes("course-front/register")) return new Response(JSON.stringify({ versionId: "v1", register: true }), { status: 200 })
      if (url.includes("chapter-progress")) return new Response(JSON.stringify([{ courseChapterSections: [{ referenceId: "s1", progress: { finishStatus: 0 } }] }]), { status: 200 })
      if (url.includes("start-progress")) { starts += 1; return new Response(JSON.stringify({ id: `log-${starts}`, remainingTime: starts === 1 ? 10 : 0 }), { status: 200 }) }
      return new Response("{}", { status: 200 })
    },
    fs: fs(), env: {}, now: () => 1, user: "u",
  } as any)
  const result = await gateway.runCourse("c1" as any)
  assert.equal(result.submitted, 10)
})

test("review fix: runCourse section without explicit type", async () => {
  const result = await runCourse({
    fetchImpl: async () => new Response(JSON.stringify({ id: "log-1", remainingTime: 0 }), { status: 200 }),
    token: () => "t",
    sections: async () => ({ library: false, sections: [{ sectionId: "s1" }] }),
  } as any, "c1")
  assert.equal(result.ok, true)
})

test("review fix: credentialsFor handles missing following line", () => {
  assert.equal(credentialsFor(fs({ ".env": "MOOC_LOGIN=z" }), {}, "z"), null)
})
