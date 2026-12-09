import test from "node:test"
import assert from "node:assert/strict"
import { fetchHours, todayKey, readLedger, writeLedger, recordHours, todayUsed } from "../src/backend/hours.ts"
import { fetchAllViewItems } from "../src/backend/tasks.ts"
import { fetchSections } from "../src/backend/sections.ts"
import { fetchLogs } from "../src/backend/logs.ts"

function depsFor(responses: Record<string, unknown>) {
  return {
    fetchImpl: async (url: string) => {
      const full = String(url)
      const key = Object.keys(responses).find((k) => full.endsWith(k)) ?? ""
      return new Response(JSON.stringify(responses[key] ?? {}), { status: 200 })
    },
    token: () => "tok",
  } as any
}

test("fetchHours reads hour snapshot", async () => {
  const hours = await fetchHours(depsFor({ "/api/v1/system/cadre-education/detail-hour-member": { hourSelf: 10, requireCourseHour: 50 } }))
  assert.equal(hours.hourSelf, 10)
})

test("ledger tracks day, base, and used hours", () => {
  const files: Record<string, string> = {}
  const fs = { readFile: (p: string) => files[p] ?? null, writeFile: (p: string, s: string) => { files[p] = s } }
  const now = Date.UTC(2026, 0, 2, 1)
  assert.equal(todayKey(now), "2026-01-02")
  recordHours(fs, 10, now)
  assert.equal(todayUsed(fs, undefined, now), 0)
  recordHours(fs, 14, now)
  assert.equal(todayUsed(fs, undefined, now), 4)
  assert.equal(todayUsed(fs, 16, now), 6)
  writeLedger(fs, { day: "old", used: 99 })
  assert.equal(readLedger(fs, now).used, 0)
  files["today_used.json"] = "not json"
  assert.equal(readLedger(fs, now).used, 0)
})

test("fetchAllViewItems merges task sources", async () => {
  const rows = await fetchAllViewItems(depsFor({
    "/api/v1/course-study/course-study-progress/personCourse-list?page=1&pageSize=500&findStudy=0": { items: [{ id: "a", businessType: 1, status: 2, finishStatus: 0 }] },
    "/api/v1/human/task?page=1&pageSize=500&status=&filterAuthExam=1": { items: [{ id: "b", businessType: 3, status: 1, finishStatus: 0 }] },
  }))
  assert.deepEqual(rows.map((r) => r.bid), ["a", "b"])
})

test("fetchSections registers then reads chapters", async () => {
  const data = await fetchSections(depsFor({
    "/api/v1/course-study/course-front/register": { versionId: "v1", register: true },
    "/api/v1/course-study/subject/chapter-progress?courseId=c1&versionId=v1&isRegister=true": [{ courseChapterSections: [] }],
  }), "c1")
  assert.deepEqual(data, { sections: [], register: true, versionId: "v1", library: false })
})

test("fetchSections falls back to library course on empty register", async () => {
  const data = await fetchSections(depsFor({
    "/api/v1/course-study/course-front/register": {},
    "/api/v1/course-study/course-front/registerStudy": {},
    "/api/v1/course-study/course-front/info/c1?source=1&type=1": { courseChapters: [{ courseChapterSections: [{ id: "s1", attachmentId: "r1", name: "小节", fileType: "mp4" }] }] },
  }), "c1")
  assert.equal(data.library, true)
  assert.equal(data.sections.length, 1)
  assert.deepEqual(data.sections[0], { sectionId: "s1", resourceId: "r1", name: "小节", type: 6, finish: 0, rate: 0, studied: 0 })
})

test("fetchLogs reads course logs", async () => {
  const rows = { items: [{ lastAccessTime: 1, courseInfo: { name: "A" } }] }
  const logs = await fetchLogs({ fetchImpl: async () => new Response(JSON.stringify(rows), { status: 200 }), token: () => "tok" } as any, 0, 7)
  assert.equal(logs.length, 1)
})


test("fetchSections treats non-200 register as library course", async () => {
  const data = await fetchSections(depsFor({
    "/api/v1/course-study/course-front/register": {},
    "/api/v1/course-study/course-front/registerStudy": {},
    "/api/v1/course-study/course-front/info/c2?source=1&type=1": {},
  }), "c2")
  // depsFor 恒 200；用独立 fetchImpl 覆盖非 200
  const d = {
    fetchImpl: async (url: string) => {
      if (url.endsWith("/register")) return new Response("{}", { status: 422 })
      return new Response("{}", { status: 200 })
    },
    token: () => "tok",
  } as any
  const r = await fetchSections(d, "c2")
  assert.equal(r.library, true)
  assert.deepEqual(r.sections, [])
  assert.equal(data.library, true)
})

test("fetchSections library fallback maps secName and unknown fileType", async () => {
  const d = {
    fetchImpl: async (url: string) => {
      if (url.includes("/info/")) return new Response(JSON.stringify({ courseChapters: [
        { courseChapterSections: [
          { sectionName: "备用名", fileType: "weird" },
          {},
        ] },
        {},
      ] }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    token: () => "tok",
  } as any
  const r = await fetchSections(d, "c3")
  assert.equal(r.library, true)
  assert.equal(r.sections.length, 2)
  assert.equal(r.sections[0]!.name, "备用名")
  assert.equal(r.sections[0]!.type, 0)
  assert.equal(r.sections[0]!.sectionId, "")
  assert.equal(r.sections[1]!.resourceId, "")
})


test("fetchSections with non-array chapters falls back to empty list", async () => {
  const d = {
    fetchImpl: async () => new Response(JSON.stringify({ versionId: "v9", register: true }), { status: 200 }),
    token: () => "tok",
  } as any
  const r = await fetchSections(d, "c9")
  assert.equal(r.library, false)
  assert.deepEqual(r.sections, [])
  assert.equal(r.versionId, "v9")
})
