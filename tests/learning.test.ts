import test from "node:test"
import assert from "node:assert/strict"
import { runCourse, runTodo, runHours, QuotaExhausted } from "../src/backend/learning.ts"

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
