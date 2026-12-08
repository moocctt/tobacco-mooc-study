import test from "node:test"
import assert from "node:assert/strict"
import { displayStateOf, filterRows, isDoneState, layoutFor, visibleRows, sortRows, countsOf, hoursText } from "../src/app/selectors.ts"

test("display state follows finish status, task status, then expired", () => {
  assert.equal(displayStateOf({ finish: 2, status: 2, expired: false }), "已完成(复习)")
  assert.equal(displayStateOf({ finish: 4, status: 2, expired: false }), "已完成")
  assert.equal(displayStateOf({ finish: 0, status: 3, expired: false }), "已完成(复习)")
  assert.equal(displayStateOf({ finish: 0, status: 2, expired: true }), "已过期")
  assert.equal(displayStateOf({ finish: 1, status: 2, expired: false }), "学习中")
  assert.equal(displayStateOf({ finish: 0, status: 1, expired: false }), "未开始")
})

test("done and expired rows sort as completed", () => {
  assert.equal(isDoneState("已完成"), true)
  assert.equal(isDoneState("已完成(复习)"), true)
  assert.equal(isDoneState("已过期"), true)
  assert.equal(isDoneState("学习中"), false)
})

test("layout mode is phone for Termius sizes and wide for desktop", () => {
  assert.equal(layoutFor({ columns: 40, rows: 20 }), "phone")
  assert.equal(layoutFor({ columns: 32, rows: 12 }), "phone")
  assert.equal(layoutFor({ columns: 70, rows: 24 }), "compact")
  assert.equal(layoutFor({ columns: 110, rows: 30 }), "wide")
})

test("visible rows hide completed but keep expired", () => {
  const rows = [
    { name: "doing", state: "学习中" },
    { name: "done", state: "已完成" },
    { name: "expired", state: "已过期" },
  ]
  assert.deepEqual(visibleRows(rows, false).map((r) => r.name), ["doing", "expired"])
  assert.deepEqual(visibleRows(rows, true).map((r) => r.name), ["doing", "done", "expired"])
})

test("filterRows handles all, today, and text filters", () => {
  const rows = [
    { name: "doing", state: "学习中", required: "必修" },
    { name: "done", state: "已完成", required: "必修" },
    { name: "new", state: "未开始", required: "选修" },
  ]
  assert.deepEqual(filterRows(rows, "").map((r) => r.name), ["doing", "done", "new"])
  assert.deepEqual(filterRows(rows, "全部").map((r) => r.name), ["doing", "done", "new"])
  assert.deepEqual(filterRows(rows, "今日").map((r) => r.name), ["doing", "new"])
  assert.deepEqual(filterRows(rows, "必修").map((r) => r.name), ["doing", "done"])
})

test("sortRows cycles modes without mutating input", () => {
  const rows = [
    { name: "B", state: "学习中", regTs: 1, pushTs: 3, required: "必修" },
    { name: "A", state: "未开始", regTs: 3, pushTs: 1, required: "选修" },
  ]
  const out = sortRows(rows, 1)
  assert.notEqual(out, rows)
  assert.equal(out.length, 2)
})

test("counts and hours text include phone summary", () => {
  const rows = [
    { state: "学习中", required: "必修" },
    { state: "未开始", required: "选修" },
    { state: "已完成", required: "必修" },
    { state: "已过期", required: "必修" },
  ]
  assert.deepEqual(countsOf(rows), { all: 4, required: 3, today: 2, undone: 2 })
  const text = hoursText({
    hourSelf: 10,
    requireCourseHour: 50,
    hourTrain: 5,
    requireClassHour: 90,
  }, { cap: 8, used: 3 }, true, countsOf(rows))
  assert.match(text, /网络自学/)
  assert.match(text, /集中培训/)
  assert.match(text, /今日/)
  assert.match(text, /待办/)
  assert.match(text, /DRY-RUN/)
})
