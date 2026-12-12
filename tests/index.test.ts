import test from "node:test"
import assert from "node:assert/strict"
import { readFileSync, readdirSync, statSync } from "node:fs"
import { join } from "node:path"
import { createStudyGateway, QuotaExhausted } from "../src/backend/index.ts"

function walk(dir: string): string[] {
  return readdirSync(dir).flatMap((name) => {
    const path = join(dir, name)
    return statSync(path).isDirectory() ? walk(path) : [path]
  })
}

test("src contains no Python bridge", () => {
  for (const file of walk("src")) {
    const text = readFileSync(file, "utf8")
    assert.ok(!text.includes("python3"), file)
    assert.ok(!text.includes("child_process"), file)
  }
})

function fakeFs(files: Record<string, string> = {}) {
  return {
    readFile: (p: string) => files[p] ?? null,
    writeFile: (p: string, s: string) => { files[p] = s },
    mkdir: () => {},
  }
}

function deps(files: Record<string, string> = {}) {
  return {
    fetchImpl: async (url: string, init?: RequestInit) => {
      if (url.includes("app-login")) return new Response(JSON.stringify({ access_token: "fresh", expires_in: 2592000 }), { status: 200 })
      if (url.includes("detail-hour-member")) return new Response(JSON.stringify({ hourSelf: 12, requireCourseHour: 50, hourTrain: 5 }), { status: 200 })
      if (url.includes("human/task")) return new Response(JSON.stringify({ items: [{ id: "a", businessType: 1, status: 2, finishStatus: 0, courseHour: 5 }] }), { status: 200 })
      if (url.includes("personCourse-list")) return new Response(JSON.stringify({ items: [] }), { status: 200 })
      if (url.includes("chapter-progress")) return new Response(JSON.stringify([]), { status: 200 })
      if (url.includes("course-front/register")) return new Response(JSON.stringify({ versionId: "v1", register: true }), { status: 200 })
      if (url.includes("courselog") || url.includes("subject-log")) return new Response(JSON.stringify({ items: [] }), { status: 200 })
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "q", data: "" }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({ access_token: "qr", userid: "qr" }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    fs: fakeFs(files),
    env: { MOOC_USER: "u", MOOC_PWD: "p", MOOC_LOGIN: "l", MOOC_PASS: "pw" },
    now: () => 1000000,
    user: "u",
  } as any
}

test("gateway exposes TS methods", async () => {
  const gateway = createStudyGateway(deps())
  assert.equal((await gateway.hoursSelf()).hourSelf, 12)
  assert.equal((await gateway.allViewItems()).length, 1)
  assert.deepEqual((await gateway.sections("c1" as any)).sections, [])
  assert.equal((await gateway.courseLogs(0, 7)).length, 0)
  assert.equal(gateway.todayCapacity().cap, 8)
  assert.equal(gateway.todayUsed(14), 2)
  assert.equal(await gateway.resolveUser("u"), "u")
  assert.equal(await gateway.addAccount("x", "y"), ".env")
  await gateway.setUser("u")
  assert.deepEqual(await gateway.qrLoginBoth({ signal: undefined }), { user: "qr", kind: "app", token: "qr" })
})

test("gateway refresh uses env credentials", async () => {
  const files: Record<string, string> = { "tokens/mooc_token.u.json": JSON.stringify({ access_token: "old" }) }
  let calls = 0
  const d = deps(files)
  d.fetchImpl = async (url: string) => {
    calls += 1
    if (url.includes("app-login")) return new Response(JSON.stringify({ access_token: "fresh" }), { status: 200 })
    if (calls === 1) return new Response("{}", { status: 401 })
    return new Response(JSON.stringify({ hourSelf: 1, requireCourseHour: 2 }), { status: 200 })
  }
  assert.equal((await createStudyGateway(d).hoursSelf()).hourSelf, 1)
})

test("gateway refresh fails without credentials", async () => {
  const d = deps()
  d.env = {}
  d.fetchImpl = async () => new Response("{}", { status: 401 })
  await assert.rejects(() => createStudyGateway(d).hoursSelf(), /缺少平台账密/)
})

test("gateway run methods delegate to learning engine", async () => {
  const d = deps()
  d.fetchImpl = async (url: string) => {
    if (url.includes("human/task")) return new Response(JSON.stringify({ items: [{ id: "a", businessType: 1, status: 2, finishStatus: 0 }] }), { status: 200 })
    if (url.includes("personCourse-list")) return new Response(JSON.stringify({ items: [] }), { status: 200 })
    if (url.includes("start-progress")) return new Response(JSON.stringify({ remainingTime: 0 }), { status: 200 })
    return new Response("{}", { status: 200 })
  }
  const gateway = createStudyGateway(d)
  assert.equal((await gateway.runCourse("a" as any)).ok, true)
  assert.deepEqual(await gateway.runTodo(), { ok: 1, total: 1, failed: 0 })
  assert.equal((await gateway.runHours("5")).length, 1)
})
