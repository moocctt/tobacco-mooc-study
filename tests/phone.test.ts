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

test("32x12 collapses status and keeps all menu digits", async () => {
  const app = await appAt(32, 12)
  app.press("m")
  await app.settle()
  const screen = app.screen()
  assert.ok(screen.some((line) => line.includes("8")))
  assert.ok(screen.some((line) => line.includes("0")))
  assert.ok(!screen.some((line) => line.includes("集中培训")))
})

test("input prompt is visible while typing", async () => {
  const app = await appAt()
  app.press("h")
  await app.settle()
  app.type("5")
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("学时") && line.includes("5")))
})

test("QR overlay receives channel and invert keys", async () => {
  const gateway = fakeGateway() as any
  gateway.qrLoginBoth = async (opts: any) => {
    opts.onQr?.("app", 1, new Uint8Array(), "uid")
    opts.onQr?.("wechat", 1, new Uint8Array(), "uid")
    await new Promise((r) => setTimeout(r, 30))
    return { user: "qr-user", kind: "app" }
  }
  const created = createApp({ gateway, columns: 40, rows: 20 })
  const app = createTestApp({ ...created, columns: 40, rows: 20 })
  created.attach({ resize: (c, r) => app.resize(c, r) })
  await created.ready; await app.settle()
  app.press("m"); await app.settle(); app.press("6"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("二维码")))
  app.press("i"); await app.settle()
  app.press("2"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("微信")))
})

test("wide layout uses full action bar", async () => {
  const app = await appAt(110, 30)
  assert.ok(app.screen().some((line) => line.includes("刷新 r")))
  assert.ok(app.screen().some((line) => line.includes("退出 q")))
})
