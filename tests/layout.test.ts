import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp } from "tui"
import { createApp } from "../src/app/createApp.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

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

function has(screen: string[], value: string): boolean {
  return screen.some((line) => line.includes(value))
}

function within(screen: string[], columns: number): boolean {
  return screen.every((line) => Array.from(line).length <= columns)
}

for (const [columns, rows] of SIZES) {
  test(`layout ${columns}x${rows} renders without overflow`, async () => {
    const { app } = await boot(columns, rows)
    const screen = app.screen()
    assert.equal(screen.length, rows)
    assert.ok(within(screen, columns))
    assert.ok(has(screen, "自学"))

    if (columns >= 100 && rows >= 28) {
      assert.ok(has(screen, "统计 / 筛选"))
      assert.ok(has(screen, "上下文"))
      assert.ok(has(screen, "刷新 r"))
    } else if (columns >= 60) {
      assert.ok(has(screen, "刷新 r"))
    } else {
      assert.ok(has(screen, "r刷"))
    }
  })
}

test("wide layout shows filter chip and empty selection", async () => {
  const { app } = await boot(110, 30)
  app.press("2")
  await app.settle()
  assert.ok(has(app.screen(), "筛选 必修"))

  app.press("/")
  await app.settle()
  app.type("不存在")
  app.press("enter")
  await app.settle()
  const screen = app.screen()
  assert.ok(has(screen, "筛选 不存在"))
  assert.ok(has(screen, "无选中"))
})

test("wide layout marks only the selected row", async () => {
  const { app } = await boot(110, 30)
  app.press("x")
  await app.settle()
  const screen = app.screen()
  assert.ok(screen.some((line) => line.includes("> 学习中")))
  assert.ok(screen.some((line) => line.includes("已完成 选修-已完成")))
})

test("resize from phone to wide swaps layout", async () => {
  const { app } = await boot(40, 20)
  assert.ok(has(app.screen(), "r刷"))
  app.resize(110, 30)
  await app.settle()
  assert.ok(has(app.screen(), "统计 / 筛选"))
  assert.ok(has(app.screen(), "上下文"))
})
