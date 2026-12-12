import test from "node:test"
import assert from "node:assert/strict"
import { runCourse, runTodo, runHours, QuotaExhausted } from "../src/backend/learning.ts"
import { decryptField } from "../src/backend/crypto.ts"

function deps(script: Array<Record<string, any>>, dryRun = false) {
  const posts: string[] = []
  let index = 0
  return {
    posts,
    deps: {
      fetchImpl: async (url: string, init?: RequestInit) => {
        if (init?.method === "POST") posts.push(url)
        const next = script[Math.min(index++, script.length - 1)]
        // start-progress 需返回 logId（逆向确认 video/doc-progress 上报必带）
        const body = url.includes("start-progress") && next && next.remainingTime !== undefined && next.id === undefined
          ? { id: `log-${index}`, ...next }
          : next
        return new Response(JSON.stringify(body), { status: 200 })
      },
      token: () => "tok",
      log: () => {},
      dryRun,
      now: () => 1000000,
    } as any,
  }
}

test("runCourse caps step at 90s and sends terminal flush", async () => {
  const { deps: d, posts } = deps([
    { remainingTime: 200 }, {}, {},
    { remainingTime: 90 }, {}, {},
    { remainingTime: 0 },
  ])
  const result = await runCourse(d, "c1")
  assert.equal(result.rounds, 2)
  assert.equal(result.submitted, 180)
  assert.ok(posts.some((u) => u.includes("video-progress")))
  assert.ok(posts.some((u) => u.includes("doc-progress")) === false)
})

test("doc sections use doc-progress", async () => {
  const { deps: d, posts } = deps([{ remainingTime: 10 }, {}, {}, { remainingTime: 0 }])
  await runCourse(d, "c1", 1)
  assert.ok(posts.some((u) => u.includes("doc-progress")))
})

test("dry-run does not POST progress", async () => {
  const { deps: d, posts } = deps([{ remainingTime: 0 }], true)
  await runCourse(d, "c1")
  assert.deepEqual(posts, [])
})

test("stagnant remainingTime throws quota", async () => {
  const { deps: d } = deps([
    { remainingTime: 100 }, {}, {},
    { remainingTime: 100 }, {}, {},
    { remainingTime: 100 },
  ])
  await assert.rejects(() => runCourse(d, "c1"), QuotaExhausted)
})

test("runTodo stops on quota and runHours selects target", async () => {
  const { deps: d } = deps([
    { remainingTime: 100 }, {}, {},
    { remainingTime: 100 }, {}, {},
    { remainingTime: 100 },
  ])
  await assert.rejects(() => runTodo(d, ["c1"]), QuotaExhausted)
  const selected = await runHours(d, "5", [{ bid: "a", hours: 3 }, { bid: "b", hours: 4 }])
  assert.deepEqual(selected.map((r) => r.bid), ["a", "b"])
})

test("library course uses clientType=0 and AES-encrypted report", async () => {
  const seen: Array<{ url: string; body?: string }> = []
  const d = {
    fetchImpl: async (url: string, init?: RequestInit) => {
      seen.push({ url, body: init?.body as string | undefined })
      if (url.includes("start-progress")) {
        const remainingTime = seen.filter((s) => s.url.includes("start-progress")).length === 1 ? 10 : 0
        return new Response(JSON.stringify({ id: "log-1", remainingTime }), { status: 200 })
      }
      return new Response(JSON.stringify({}), { status: 200 })
    },
    token: () => "tok",
    log: () => {},
    now: () => 1000000,
    sections: async () => ({ library: true, sections: [{ sectionId: "s1", type: 6 }] }),
  } as any
  const result = await runCourse(d, "c1")
  assert.equal(result.submitted, 10)
  const start = seen.find((s) => s.url.includes("start-progress"))
  assert.ok(start?.url.includes("clientType=0"))
  const video = seen.find((s) => s.url.includes("video-progress"))
  assert.ok(video?.body, "video-progress 应有 body")
  assert.ok(!video!.body!.includes("encrypt=false"), "课程库上报不应有 encrypt=false")
  const params = new URLSearchParams(video!.body!)
  assert.equal(decryptField(params.get("logId")!), "log-1")
  assert.equal(decryptField(params.get("organizationId")!), "1")
  assert.equal(decryptField(params.get("studyTime")!), "10")
})


test("library doc section reports AES lessonLocation 999 (no studyTime)", async () => {
  const seen: Array<{ url: string; body?: string }> = []
  const d = {
    fetchImpl: async (url: string, init?: RequestInit) => {
      seen.push({ url, body: init?.body as string | undefined })
      if (url.includes("start-progress")) {
        const n = seen.filter((s) => s.url.includes("start-progress")).length
        return new Response(JSON.stringify({ id: "log-doc", remainingTime: n === 1 ? 10 : 0 }), { status: 200 })
      }
      return new Response(JSON.stringify({}), { status: 200 })
    },
    token: () => "tok",
    log: () => {},
    now: () => 1000000,
    sections: async () => ({ library: true, sections: [{ sectionId: "s-doc", type: 1 }] }),
  } as any
  await runCourse(d, "c-doc")
  const doc = seen.find((s) => s.url.includes("doc-progress"))
  assert.ok(doc?.body, "课程库 doc section 应上报 doc-progress")
  const params = new URLSearchParams(doc!.body!)
  assert.equal(decryptField(params.get("logId")!), "log-doc")
  assert.equal(decryptField(params.get("lessonLocation")!), "999")
  assert.equal(params.get("studyTime"), null, "doc 上报不应带 studyTime")
  assert.equal(params.get("encrypt"), null, "课程库上报不应有 encrypt")
})

test("runTodo 逐门失败不静默：返回 failed 计数并逐门记日志", async () => {
  const lines: string[] = []
  const deps = {
    fetchImpl: (async () => new Response(JSON.stringify({ items: [] }), { status: 200 })) as unknown as typeof fetch,
    token: () => "t",
    log: (l: string) => lines.push(l),
    sections: async () => { throw new Error("平台章节接口 500") },
  }
  const r = await runTodo(deps as never, ["bad1", "bad2"])
  assert.equal(r.total, 2)
  assert.equal(r.failed, 2)
  assert.equal(r.ok, 0)
  // 逐门错误进日志，而不是被吞掉
  assert.equal(lines.length, 2)
  assert.ok(lines[0].includes("平台章节接口 500"))
})

test("runTodo 失败路径在无 log 依赖时也不抛错（可选日志）", async () => {
  const deps = {
    fetchImpl: (async () => new Response("{}", { status: 200 })) as unknown as typeof fetch,
    token: () => "t",
    sections: async () => { throw new Error("boom") },
  }
  const r = await runTodo(deps as never, ["x1"])
  assert.deepEqual(r, { ok: 0, total: 1, failed: 1 })
})

test("runTodo 抛出非 Error 值时日志不炸（字符串错误同样记下）", async () => {
  const lines: string[] = []
  const deps = {
    fetchImpl: (async () => new Response("{}", { status: 200 })) as unknown as typeof fetch,
    token: () => "t",
    log: (l: string) => lines.push(l),
    sections: async () => { throw "平台返回了字符串错误" },
  }
  const r = await runTodo(deps as never, ["s1"])
  assert.equal(r.failed, 1)
  assert.ok(lines[0].includes("平台返回了字符串错误"), `实际日志：${lines[0]}`)
})
