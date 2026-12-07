import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp } from "tui"
import { createApp } from "../src/app/createApp.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

async function boot(columns = 40, rows = 20) {
  const gateway = fakeGateway()
  const created = createApp({ gateway, columns, rows })
  const app = createTestApp({ ...created, columns, rows })
  created.attach(app)
  await created.ready
  await app.settle()
  return { app, created, gateway }
}

async function type(app: any, value: string) {
  app.type(value)
  await app.settle()
}

test("r refreshes hours and rows", async () => {
  const { app, created, gateway } = await boot()
  const before = gateway.calls.filter((c) => c === "hoursSelf").length
  app.press("r")
  await app.settle()
  assert.ok(gateway.calls.filter((c) => c === "hoursSelf").length > before)
  assert.ok(app.screen().some((line) => line.includes("自学 10.0/50")))
})

test("s studies selected row and skips non-runnable exam", async () => {
  const { app, gateway } = await boot()
  app.press("s")
  await app.settle()
  assert.ok(gateway.calls.includes("runCourse:b1"))

  app.press("j")
  await app.settle()
  app.press("s")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("需要真实操作")))
})

test("a confirms then runs all", async () => {
  const { app, gateway } = await boot()
  app.press("a")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("确认完成全部")))
  app.press("enter")
  await app.settle()
  assert.ok(gateway.calls.includes("runTodo"))
})

test("h input calls runHours with submitted value", async () => {
  const { app, gateway } = await boot()
  app.press("h")
  await app.settle()
  await type(app, "5")
  app.press("enter")
  await app.settle()
  assert.ok(gateway.calls.includes("runHours:5"))
})

test("slash filters task rows", async () => {
  const { app } = await boot()
  app.press("/")
  await app.settle()
  await type(app, "资格")
  app.press("enter")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("资格考试")))
  assert.ok(!app.screen().some((line) => line.includes("必修-学习中")))
})

test("o and x change observed state", async () => {
  const { app, created } = await boot()
  app.press("o")
  await app.settle()
  assert.equal(created.state.sortMode, 1)
  app.press("x")
  await app.settle()
  assert.equal(created.state.showDone, true)
  assert.ok(app.screen().some((line) => line.includes("选修-已完成")))
})

test("q marks exit", async () => {
  const { app, created } = await boot()
  app.press("q")
  await app.settle()
  assert.equal(created.state.exitCode, 0)
  assert.ok(app.screen().some((line) => line.includes("已退出")))
})

test("enter opens section detail and escape returns", async () => {
  const { app, gateway, created } = await boot()
  app.press("enter")
  await app.settle()
  assert.ok(gateway.calls.includes("sections"))
  assert.equal(created.state.overlay.kind, "sections")
  app.press("escape")
  await app.settle()
  assert.equal(created.state.overlay.kind, "none")
})

test("menu add account uses two-step input", async () => {
  const { app, gateway } = await boot()
  app.press("m"); await app.settle()
  app.press("5"); await app.settle()
  await type(app, "newuser")
  app.press("enter"); await app.settle()
  await type(app, "secret")
  app.press("enter"); await app.settle()
  assert.ok(gateway.calls.includes("addAccount:newuser"))
})

test("menu QR, logs, and today actions", async () => {
  const { app, gateway } = await boot()
  app.press("m"); await app.settle()
  app.press("6"); await app.settle()
  assert.ok(gateway.calls.includes("qrLoginBoth"))

  app.press("m"); await app.settle()
  app.press("7"); await app.settle()
  assert.ok(gateway.calls.some((c) => c.startsWith("courseLogs:")))

  app.press("m"); await app.settle()
  app.press("8"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("今日 5.0h")))
})
