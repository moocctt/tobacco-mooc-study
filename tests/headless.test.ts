import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp, runApp } from "tui"
import { createApp } from "../src/app/createApp.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

// Keep ANSI rendering deterministic in CI where TERM may be "dumb".
process.env.TERM = "xterm-256color"

const SIZES: Array<[number, number]> = [
  [32, 12],
  [40, 20],
  [70, 24],
  [110, 30],
  [120, 40],
]

async function boot(columns: number, rows: number) {
  const created = createApp({ gateway: fakeGateway(), columns, rows })
  const app = createTestApp({ ...created, columns, rows })
  created.attach({ resize: (c, r) => app.resize(c, r), exit: () => {} })
  await created.ready
  await app.settle()
  return { app, created }
}

for (const [columns, rows] of SIZES) {
  test(`headless layout snapshot ${columns}x${rows}`, async (t) => {
    const { app } = await boot(columns, rows)
    t.assert.snapshot(app.screen())
  })
}

test("headless text assertions verify interactions", async () => {
  const { app } = await boot(40, 20)
  assert.ok(app.find("自学"))

  app.press("m")
  await app.settle()
  assert.ok(app.find("菜单"))

  app.press("1")
  await app.settle()
  assert.ok(app.find("DRY-RUN"))

  app.press("/")
  await app.settle()
  app.type("资格")
  app.press("enter")
  await app.settle()
  assert.ok(app.find("筛选 资格"))
  assert.ok(app.find("资格考试"))
})

test("headless ANSI assertions verify styles", async () => {
  const chunks: string[] = []
  const output = {
    isTTY: true,
    columns: 40,
    rows: 20,
    write: (bytes: Uint8Array | string) => {
      chunks.push(typeof bytes === "string" ? bytes : Buffer.from(bytes).toString("utf8"))
    },
  }
  const input = { isTTY: false, on() {}, off() {}, resume() {}, pause() {} }
  const created = createApp({ gateway: fakeGateway() })
  const app = runApp({ view: created.view, keys: created.keys, output, input, colors: "truecolor" })
  const bytes = () => chunks.join("")
  created.attach(app)

  try {
    await created.ready
    app.settle()
    assert.match(bytes(), /\x1b\[\?1049h/)
    assert.match(bytes(), /\x1b\[0;1;38;2;122;162;255m/)
    assert.match(bytes(), /\x1b\[0;1;38;2;95;215;135m/)

    app.press("m")
    assert.match(bytes(), /\x1b\[0;1;38;2;255;255;255;48;2;31;111;235m/)
    assert.match(bytes(), /菜单/)

    app.press("1")
    assert.match(bytes(), /DRY-RUN/)
  } finally {
    app.stop()
  }
})
