import test from "node:test"
import assert from "node:assert/strict"
import { parseHours, parseTasks, parseSections, parseLogs, parseTaskList } from "../src/backend/parse.ts"

test("parseHours requires finite hourSelf and maps fields", () => {
  assert.throws(() => parseHours({}), /hourSelf/)
  assert.deepEqual(parseHours({ hourSelf: 10, requireCourseHour: 50, hourTrain: 5, requireClassHour: 90 }), {
    hourSelf: 10, requireCourseHour: 50, hourTrain: 5, requireClassHour: 90,
  })
})

test("parseTasks maps finish, status, expired, and required", () => {
  const rows = parseTasks([
    { id: "a", businessType: 1, status: 2, finishStatus: 4, expired: false, name: "A" },
    { id: "b", businessType: 2, status: 3, finishStatus: 0, expired: false, name: "B" },
    { id: "c", businessType: 5, status: 2, finishStatus: 0, expired: true, name: "C" },
    { id: "d", businessType: 3, status: 1, finishStatus: 0, expired: false, name: "D" },
    { id: "e", businessType: 1, status: 1, finishStatus: 1, expired: false, name: "E", sourceForm: 1 },
  ])
  assert.deepEqual(rows.map((r) => [r.bid, r.state, r.runnable, r.required]), [
    ["a", "已完成", false, "选修"],
    ["b", "已完成(复习)", false, "选修"],
    ["c", "已过期", false, "必修"],
    ["d", "未开始", false, "选修"],
    ["e", "学习中", true, "必修"],
  ])
})

test("parseTaskList merges course and task sources", () => {
  const rows = parseTaskList(
    [{ id: "p1", name: "P", businessType: 1, status: 2, finishStatus: 0 }],
    [{ id: "h1", name: "H", businessType: 3, status: 1, finishStatus: 0 }],
  )
  assert.deepEqual(rows.map((r) => r.bid), ["p1", "h1"])
})

test("parseSections maps chapter sections", () => {
  const sections = parseSections([
    { courseChapterSections: [{ referenceId: "s1", resourceId: "r1", sectionName: "S", sectionType: 6, progress: { finishStatus: 1, studyTotalTime: 10 } }] },
  ])
  assert.deepEqual(sections, [{ sectionId: "s1", resourceId: "r1", name: "S", type: 6, finish: 1, rate: 0, studied: 10 }])
})

test("parseLogs merges and sorts by access time", () => {
  const logs = parseLogs([
    { lastAccessTime: 1, courseInfo: { name: "A" }, finishStatus: 1, studyTotalTime: 2 },
    { lastAccessTime: 2, courseInfo: { name: "B" }, finishStatus: 2, studyTotalTime: 3 },
  ])
  assert.equal(logs[0].name, "B")
  assert.equal(logs.length, 2)
})
