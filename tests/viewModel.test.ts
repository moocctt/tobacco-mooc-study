import test from "node:test"
import assert from "node:assert/strict"
import { createInitialState } from "../src/app/state.ts"
import { clip, viewModel, type Rect } from "../src/app/viewModel.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

const rect: Rect = { x: 0, y: 0, columns: 40, rows: 20 }

function state() {
  const result = createInitialState()
  result.hours = fakeGateway().hours
  const gateway = fakeGateway()
  result.allRows = [...gateway.rows]
  result.selectedBid = result.allRows[0]?.bid ?? null
  result.logs = ["模式 auto"]
  return result
}

test("clip counts code points and never returns negative width", () => {
  assert.equal(clip("中文abc", 2), "中文")
  assert.equal(clip("abc", -1), "")
})

test("viewModel keeps phone rows inside the frame", () => {
  const ops = viewModel(state(), rect)
  assert.ok(ops.some((op) => op.text === "r刷 s学 a全 h时 /搜 m菜单 q退"))
  assert.ok(ops.every((op) => op.text.length <= rect.columns - op.x))
  assert.ok(ops.some((op) => op.style === "selected"))
})

test("viewModel emits wide panes and context styles", () => {
  const ops = viewModel(state(), { x: 0, y: 0, columns: 110, rows: 30 })
  assert.ok(ops.some((op) => op.text === "统计 / 筛选" && op.style === "title"))
  assert.ok(ops.some((op) => op.text === "上下文" && op.style === "title"))
  assert.ok(ops.some((op) => op.text === "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q" && op.style === "muted"))
})

test("viewModel masks secret input and reserves warn style", () => {
  const current = state()
  current.input = { visible: true, mode: "add", value: "secret", step: 1, username: "u", secret: true }
  const ops = viewModel(current, rect)
  assert.ok(ops.some((op) => op.text === "密码: ••••••" && op.style === "warn"))
})

test("viewModel overlays confirm, logs, and exit states", () => {
  const current = state()
  current.overlay = { kind: "confirm", message: "确认完成全部？", intent: "study-all" }
  assert.ok(viewModel(current, rect).some((op) => op.text.includes("确认完成全部") && op.style === "warn"))

  current.overlay = { kind: "logs", lines: ["学习记录 A"] }
  assert.ok(viewModel(current, rect).some((op) => op.text === "学习记录" && op.style === "title"))
  assert.ok(viewModel(current, rect).some((op) => op.text === "学习记录 A" && op.style === "muted"))

  current.overlay = { kind: "none" }
  current.exitCode = 0
  assert.ok(viewModel(current, rect).some((op) => op.text === "已退出" && op.style === "error"))
})
