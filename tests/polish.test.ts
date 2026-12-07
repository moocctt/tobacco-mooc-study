import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp } from "tui"
import { createApp } from "../src/app/createApp.ts"
import { runAction } from "../src/app/actions.ts"
import { createInitialState } from "../src/app/state.ts"
import { createStudyGateway } from "../src/backend/index.ts"
import { resolveUser } from "../src/backend/auth.ts"
import { qrPngFor } from "../src/backend/qr.ts"

function fs(files: Record<string, string> = {}) {
  return { files, readFile: (p: string) => files[p] ?? null, writeFile: (p: string, s: string) => { files[p] = s }, mkdir: () => {} }
}

function gatewayStub(overrides: Record<string, any> = {}) {
  return {
    hoursSelf: async () => ({ hourSelf: 10, requireCourseHour: 50, hourTrain: 5 }),
    allViewItems: async () => [{ bid: "b1", state: "未开始", name: "课程一", runnable: true, required: "必修", expired: false, regTs: 1, pushTs: 1, url: "" }],
    sections: async () => ({ sections: [], register: false, versionId: "" }),
    runCourse: async () => ({ ok: true, rounds: 1, submitted: 90 }),
    runTodo: async () => ({ ok: 1, total: 1 }),
    runHours: async () => [{ bid: "b1" }],
    courseLogs: async () => [],
    todayCapacity: () => ({ cap: 8, used: 3, profile: { label: "工作档" } }),
    todayUsed: () => 3,
    resolveUser: async (arg?: string) => arg || "admin",
    setUser: async () => {},
    addAccount: async (name: string) => name,
    qrLoginBoth: async () => ({ user: "qr", kind: "app" as const }),
    ...overrides,
  } as any
}

test("polish: refresh failure is logged without rejecting", async () => {
  const gateway = gatewayStub({ hoursSelf: async () => { throw new Error("boom") } })
  const created = createApp({ gateway, columns: 40, rows: 20 })
  created.attach({ resize: () => {}, exit: () => {} })
  await created.ready
  assert.ok(created.state.logs.some((line) => line.includes("刷新失败")))
})

test("polish: study failure resets activity and logs", async () => {
  const state = createInitialState()
  state.allRows = gatewayStub().allViewItems ? await gatewayStub().allViewItems() : []
  state.selectedBid = "b1" as any
  const gateway = gatewayStub({ runCourse: async () => { throw new Error("network") } })
  await runAction({ state, gateway, redraw: () => {} }, "s")
  assert.equal(state.activity.kind, "idle")
  assert.ok(state.logs.some((line) => line.includes("学习失败")))
})

test("polish: QR callbacks populate overlay and render ascii", async () => {
  const png = qrPngFor("uid")
  const gateway = gatewayStub({
    qrLoginBoth: async (opts: any) => {
      opts.onQr?.("app", 1, png, "uid")
      await new Promise((r) => setTimeout(r, 40))
      return { user: "qr", kind: "app" }
    },
  })
  const created = createApp({ gateway, columns: 40, rows: 20 })
  const app = createTestApp({ ...created, columns: 40, rows: 20 })
  created.attach({ resize: (c, r) => app.resize(c, r), exit: () => {} })
  await created.ready; await app.settle()
  app.press("m"); await app.settle()
  app.press("6"); await app.settle()
  assert.ok("pngs" in created.state.overlay && created.state.overlay.kind === "qr")
  assert.ok(app.screen().some((line) => line.includes("█")))
})

test("polish: openImage reports the QR path", async () => {
  const state = createInitialState()
  state.overlay = { kind: "qr", pngs: {}, paths: { app: "/tmp/qr.png" }, note: "", invert: false, channel: "app", cycle: 1 }
  await runAction({ state, gateway: gatewayStub(), redraw: () => {} }, "openImage")
  assert.ok(state.logs.some((line) => line.includes("/tmp/qr.png")))
})

test("polish: QR PNG and redraw callbacks are wired", async () => {
  const writes: Array<[string, Uint8Array]> = []
  let redraws = 0
  const written = qrPngFor("written")
  const state = createInitialState()
  await runAction({
    state,
    gateway: gatewayStub({
      qrLoginBoth: async (opts: any) => {
        opts.onQr?.("app", 1, written, "uid")
        return { user: "qr", kind: "app" }
      },
    }),
    redraw: () => { redraws += 1 },
    writeFile: (path, bytes) => writes.push([path, bytes]),
  }, "Q")
  assert.equal(writes.length, 1)
  assert.equal(writes[0][0], "/tmp/mooc-qr-app.png")
  assert.equal(writes[0][1], written)
  assert.ok(redraws > 0)
})

test("polish: attach supports redraw-only runtime apps", async () => {
  let redraws = 0
  const created = createApp({ gateway: gatewayStub(), columns: 40, rows: 20 })
  created.attach({ redraw: () => { redraws += 1 }, exit: () => {} })
  await created.ready
  assert.ok(redraws > 0)
})

test("polish: non-Error failures are logged", async () => {
  const refreshGateway = gatewayStub({ hoursSelf: async () => { throw "offline" } })
  const created = createApp({ gateway: refreshGateway, columns: 40, rows: 20 })
  created.attach({ resize: () => {}, exit: () => {} })
  await created.ready
  assert.ok(created.state.logs.some((line) => line.includes("刷新失败 offline")))

  const state = createInitialState()
  state.allRows = await gatewayStub().allViewItems()
  state.selectedBid = "b1" as any
  await runAction({ state, gateway: gatewayStub({ runCourse: async () => { throw "network" } }), redraw: () => {} }, "s")
  assert.equal(state.activity.kind, "idle")
  assert.ok(state.logs.some((line) => line.includes("学习失败 network")))
})

test("polish: QR cancellation and invalid callbacks stay inert", async () => {
  const state = createInitialState()
  const gateway = gatewayStub({
    qrLoginBoth: async (opts: any) => {
      const controller = state.activity.kind === "qr" ? state.activity.controller : undefined
      controller?.abort()
      opts.onQr?.("app", 1, qrPngFor("cancelled"), "uid")
      return { user: "qr", kind: "app" }
    },
  })
  await runAction({ state, gateway, redraw: () => {} }, "Q")
  assert.equal(state.overlay.kind, "qr")
  assert.ok("pngs" in state.overlay && Object.keys(state.overlay.pngs).length === 0)

  const stale = createInitialState()
  const staleGateway = gatewayStub({
    qrLoginBoth: async (opts: any) => {
      stale.accountGeneration += 1
      opts.onQr?.("app", 1, qrPngFor("stale"), "uid")
      return { user: "qr", kind: "app" }
    },
  })
  await runAction({ state: stale, gateway: staleGateway, redraw: () => {} }, "Q")
  assert.ok("pngs" in stale.overlay && Object.keys(stale.overlay.pngs).length === 0)

  const hidden = createInitialState()
  const hiddenGateway = gatewayStub({
    qrLoginBoth: async (opts: any) => {
      hidden.overlay = { kind: "none" }
      opts.onQr?.("wechat", 2, qrPngFor("hidden"), "")
      return { user: "qr", kind: "wechat" }
    },
  })
  await runAction({ state: hidden, gateway: hiddenGateway, redraw: () => {} }, "Q")
  assert.equal(hidden.overlay.kind, "none")
})

test("polish: QR failure and openImage fallbacks are logged", async () => {
  const state = createInitialState()
  await runAction({ state, gateway: gatewayStub({ qrLoginBoth: async () => { throw new Error("denied") } }), redraw: () => {} }, "Q")
  assert.equal(state.activity.kind, "idle")
  assert.ok(state.logs.some((line) => line.includes("扫码登录失败 denied")))

  await runAction({ state, gateway: gatewayStub({ qrLoginBoth: async () => { throw "offline" } }), redraw: () => {} }, "Q")
  assert.ok(state.logs.some((line) => line.includes("扫码登录失败 offline")))

  const blankUid = createInitialState()
  const blankUidGateway = gatewayStub({
    qrLoginBoth: async (opts: any) => {
      opts.onQr?.("wechat", 1, qrPngFor("blank"), "")
      return { user: "qr", kind: "wechat" }
    },
  })
  await runAction({ state: blankUid, gateway: blankUidGateway, redraw: () => {} }, "Q")
  assert.equal(blankUid.account.source, "qr-wechat")

  state.overlay = { kind: "qr", pngs: {}, paths: {}, note: "", invert: false, channel: "app", cycle: 1 }
  await runAction({ state, gateway: gatewayStub(), redraw: () => {} }, "openImage")
  assert.ok(state.logs.some((line) => line.includes("当前通道没有图片文件")))

  state.overlay = { kind: "none" }
  await runAction({ state, gateway: gatewayStub(), redraw: () => {} }, "openImage")
  assert.ok(state.logs.some((line) => line.includes("仅二维码页可打开图片")))
})

test("polish: resolveUser finds accounts saved in .env", () => {
  const store = fs({ ".env": "MOOC_LOGIN=a\nMOOC_PASS=1\nMOOC_LOGIN=b\nMOOC_PASS=2\n" })
  assert.equal(resolveUser(store, {}, "b"), "b")
  assert.equal(resolveUser(store, {}, "missing"), null)
  assert.equal(resolveUser(store, {}, undefined), "a")
})

test("polish: runHours actually studies selected courses", async () => {
  const seen: string[] = []
  const gateway = createStudyGateway({
    fetchImpl: async (url: string) => {
      seen.push(url)
      if (url.includes("personCourse-list")) return new Response(JSON.stringify({ items: [{ id: "a", businessType: 1, status: 2, finishStatus: 0, courseHour: 3 }] }), { status: 200 })
      if (url.includes("human/task")) return new Response(JSON.stringify({ items: [] }), { status: 200 })
      if (url.includes("course-front/register")) return new Response(JSON.stringify({ versionId: "v1", register: true }), { status: 200 })
      if (url.includes("chapter-progress")) return new Response(JSON.stringify([{ courseChapterSections: [{ referenceId: "s1", sectionType: 6, progress: { finishStatus: 0 } }] }]), { status: 200 })
      if (url.includes("start-progress")) return new Response(JSON.stringify({ remainingTime: 0 }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    fs: fs(), env: {}, now: () => 1, user: "u",
  } as any)
  await gateway.runHours("5")
  assert.ok(seen.some((u) => u.includes("start-progress/s1")))
})
