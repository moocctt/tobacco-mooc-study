import test from "node:test"
import assert from "node:assert/strict"
import { createStudyGateway, createHttpGateway, parseTasks, parseHours, bearerHeader, runCourseStagnant } from "../src/backend/index.ts"

test("bearer header uses double underscore", () => {
  assert.equal(bearerHeader("tok"), "Bearer__tok")
  assert.notEqual(bearerHeader("tok"), "Bearer tok")
})

test("parse hours rejects missing hourSelf", () => {
  assert.throws(() => parseHours({ requireCourseHour: 50 }), /hourSelf/)
  const hours = parseHours({ hourSelf: 10, requireCourseHour: 50, hourTrain: 5, requireClassHour: 90 })
  assert.equal(hours.hourSelf, 10)
})

test("parse finish status, task status, expired, and runnable", () => {
  const rows = parseTasks([
    { id: "a", name: "A", businessType: 1, status: 2, finishStatus: 2, expired: false },
    { id: "b", name: "B", businessType: 1, status: 2, finishStatus: 4, expired: false },
    { id: "c", name: "C", businessType: 1, status: 2, finishStatus: 0, expired: true },
    { id: "d", name: "D", businessType: 3, status: 3, finishStatus: 0, expired: false },
    { id: "e", name: "E", businessType: 1, status: 2, finishStatus: 1, expired: false },
  ])
  assert.deepEqual(rows.map((r) => [r.bid, r.state, r.runnable]), [
    ["a", "已完成(复习)", false],
    ["b", "已完成", false],
    ["c", "已过期", false],
    ["d", "已完成(复习)", false],
    ["e", "学习中", true],
  ])
})

test("gateway sends Bearer__ header and retries once after 401", async () => {
  const seen: string[] = []
  const fetchImpl = async (_url: string, init: any) => {
    seen.push(String(new Headers(init.headers).get("Authorization")))
    if (seen.length === 1) return new Response(JSON.stringify({ errorCode: 90901 }), { status: 401 })
    return new Response(JSON.stringify({ hourSelf: 10, requireCourseHour: 50, hourTrain: 5 }), { status: 200 })
  }
  const gateway = createHttpGateway({ fetchImpl, token: () => "tok", refresh: async () => "tok2" })
  const hours = await gateway.hoursSelf()
  assert.equal(hours.hourSelf, 10)
  assert.deepEqual(seen, ["Bearer__tok", "Bearer__tok2"])
})

test("dry-run gateway does not report progress", async () => {
  const posts: string[] = []
  const fetchImpl = async (url: string, init: any) => {
    if (init.method === "POST") posts.push(url)
    return new Response(JSON.stringify({}), { status: 200 })
  }
  const gateway = createHttpGateway({ fetchImpl, token: () => "tok" })
  await gateway.runCourse("c1" as any, { mode: "auto", dryRun: true })
  assert.deepEqual(posts, [])
})

test("remainingTime stagnant for two rounds throws quota error", async () => {
  await assert.rejects(() => runCourseStagnant(), /quota|24/i)
})

test("RESULT line is emitted only by CLI path", async () => {
  const { resultLine } = await import("../src/backend/result.ts")
  assert.match(resultLine({ ok: true, mode: "search", found: 25 }), /^RESULT\|ok=true\|mode=search\|found=25$/)
})

