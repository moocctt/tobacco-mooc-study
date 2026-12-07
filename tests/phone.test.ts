import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp } from "tui"
import { createApp } from "../src/app/createApp.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

async function appAt(columns = 40, rows = 20) {
  const created = createApp({ gateway: fakeGateway(), columns, rows })
  const app = createTestApp({ ...created, columns, rows })
  created.attach(app)
  await created.ready
  await app.settle()
  return app
}

test("phone startup shows phone status and hides completed rows", async () => {
  const app = await appAt()
  const screen = app.screen()
  assert.ok(screen.some((line) => line.includes("自学 10.0/50")))
  assert.ok(!screen.some((line) => line.includes("选修-已完成")))
  assert.ok(screen.some((line) => line.includes("r刷 s学 a全")))
})

test("m opens menu and digit routes to dry-run", async () => {
  const app = await appAt()
  app.press("m")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("dry-run")))
  app.press("1")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("DRY-RUN")))
})

test("filter digits work when menu closed", async () => {
  const app = await appAt()
  app.press("2")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("必修")))
})
