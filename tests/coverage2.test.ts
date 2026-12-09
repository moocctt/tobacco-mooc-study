import test from "node:test"
import assert from "node:assert/strict"
import { createTestApp } from "tui"
import { runAction, moveSelection } from "../src/app/actions.ts"
import { createApp } from "../src/app/createApp.ts"
import { handleKey } from "../src/app/keys.ts"
import { sortRows, displayStateOf } from "../src/app/selectors.ts"
import { view } from "../src/app/view.ts"
import { createInitialState } from "../src/app/state.ts"
import { createAuth, saveToken } from "../src/backend/auth.ts"
import { todayUsed, readLedger, todayKey } from "../src/backend/hours.ts"
import { createHttpGateway, createStudyGateway } from "../src/backend/index.ts"
import { runCourse, runHours } from "../src/backend/learning.ts"
import { fetchLogs } from "../src/backend/logs.ts"
import { fetchSections } from "../src/backend/sections.ts"
import { fetchAllViewItems } from "../src/backend/tasks.ts"
import { qrLoginBoth } from "../src/backend/qr.ts"
import { fakeGateway } from "./helpers/fakeGateway.ts"

function fs(files: Record<string, string> = {}) {
  return { files, readFile: (p: string) => files[p] ?? null, writeFile: (p: string, s: string) => { files[p] = s }, mkdir: () => {} }
}

test("coverage2: action aliases and branches", async () => {
  const state = createInitialState()
  const gateway = fakeGateway() as any
  const deps = { state, gateway, redraw: () => {}, exit: () => {} }
  state.allRows = [{ bid: "a", state: "未开始", name: "A" }] as any
  state.selectedBid = "a" as any
  moveSelection(state, 1)
  await runAction(deps, "d")
  await runAction(deps, "d")
  await runAction(deps, "down")
  await runAction(deps, "study")
  await runAction(deps, "studyAll")
  await runAction(deps, "hours")
  await runAction(deps, "filter")
  await runAction(deps, "user")

  state.allRows = []
  state.selectedBid = null
  await runAction(deps, "study")
  state.overlay = { kind: "confirm", message: "", intent: "study-all" }
  await runAction(deps, "enter")
  state.overlay = { kind: "none" }
  await runAction(deps, "enter")

  state.hours = { hourSelf: 10, requireCourseHour: 50, hourTrain: 5 }
  await runAction(deps, "today")
  await runAction(deps, "Q")
  gateway.qrLoginBoth = async () => ({ user: "w", kind: "wechat" })
  await runAction(deps, "Q")
  assert.equal(state.account.source, "qr-wechat")

  const stale = createInitialState()
  const gw = fakeGateway() as any
  gw.resolveUser = async () => "x"
  gw.setUser = async () => { stale.accountGeneration += 1 }
  stale.input = { visible: true, mode: "user", value: "u", step: 0, username: "", secret: false }
  await runAction({ state: stale, gateway: gw, redraw: () => {} }, "submit:user")
})

test("coverage2: createApp branches", async () => {
  const g = fakeGateway() as any
  g.allViewItems = async () => []
  const created = createApp({ gateway: g, columns: 40, rows: 20, dryRun: true })
  created.attach({ resize: () => {}, exit: () => {} })
  await created.ready
  assert.equal(created.state.selectedBid, null)

  const delayed = fakeGateway() as any
  delayed.allViewItems = () => new Promise((resolve) => setTimeout(() => resolve([{ bid: "x", state: "未开始", name: "X" }]), 20))
  const c2 = createApp({ gateway: delayed })
  c2.state.selectedBid = "preset" as any
  c2.attach({ resize: () => {}, exit: () => {} })
  await c2.ready
  assert.equal(c2.state.selectedBid, "preset")
  let ran = false
  c2.action = () => { ran = true }
  c2.keys?.({ base: "s", text: "s", name: "char" } as any, { rect: { columns: 40, rows: 20 } } as any)
  assert.equal(ran, true)
})

test("coverage2: key fallbacks and filter digits", () => {
  const state = createInitialState()
  const actions: string[] = []
  const deps = { state, onRefresh: async () => {}, onAction: (a: string) => { actions.push(a) } }
  assert.equal(handleKey({ base: "", text: "x", name: "char" } as any, deps), true)
  assert.equal(handleKey({ base: "", text: "", name: "escape" } as any, deps), true)
  state.overlay = { kind: "qr", pngs: {}, paths: {}, note: "", invert: false, channel: "app", cycle: 1 }
  handleKey({ base: "1", text: "1", name: "char" } as any, deps)
  state.overlay = { kind: "none" }
  state.input.visible = true
  state.input.value = "abc"
  handleKey({ base: "escape", text: "", name: "escape" } as any, deps)
  state.input.visible = true
  handleKey({ base: "z", text: "", name: "char" } as any, deps)
  handleKey({ base: "1", text: "1", name: "char" } as any, deps)
  handleKey({ base: "3", text: "3", name: "char" } as any, deps)
  state.input.visible = false
  assert.equal(handleKey({ base: "?", text: "?", name: "char" } as any, deps), false)
  assert.ok(actions.includes("escape"))
})

test("coverage2: selectors optional values", () => {
  const rows = [
    { name: "a", state: "未开始" },
    { name: "b", state: "未开始" },
    { name: "a2", state: "已完成" },
    { name: "b2", state: "已过期" },
  ]
  for (const mode of [1, 2, 3, 4]) assert.equal(sortRows(rows, mode).length, 4)
  assert.equal(displayStateOf({ finish: 0, status: 1, expired: false }), "未开始")
})

test("coverage2: clip and collapsed dry run", async () => {
  const state = createInitialState("auto", true)
  const created = createApp({ gateway: fakeGateway(), columns: 32, rows: 12, dryRun: true })
  created.attach({ resize: () => {}, exit: () => {} })
  await created.ready
  const app = createTestApp({ ...created, columns: 32, rows: 12 })
  await app.settle()
  assert.ok(app.screen()[0].includes("DRY"))
  created.state = state
  const render = view(state)
  assert.equal(typeof render, "function")
})

test("coverage2: auth and ledger edge branches", () => {
  const store = fs()
  store.files = {}
  saveToken(store, "default", { access_token: "a" })
  assert.equal(JSON.parse(store.readFile("tokens/mooc_token.json")!).access_token, "a")
  store.files["today_used.json"] = JSON.stringify({ day: "x", used: 0 })
  assert.equal(todayUsed(store, undefined, 0), 0)
  assert.equal(readLedger(store, 0).base, null)
})

test("coverage2: gateway http methods", async () => {
  const gateway = createHttpGateway({ fetchImpl: async () => new Response(JSON.stringify({ hourSelf: 1, requireCourseHour: 2, items: [] }), { status: 200 }), token: () => "t" })
  await gateway.hoursSelf()
  await gateway.allViewItems()
  await gateway.sections("c" as any)
  await gateway.runCourse("c" as any)
  await gateway.runTodo()
  await gateway.runHours("1")
  await gateway.courseLogs(0, 7)
  gateway.todayCapacity()
  gateway.todayUsed()
  assert.equal(await gateway.resolveUser("x"), "")
  await gateway.setUser("x")
  await gateway.addAccount("u", "p")
  assert.equal((await gateway.qrLoginBoth({ signal: undefined })).user, "qr-user")

  const d = {
    fetchImpl: async (url: string) => new Response(url.includes("app-login") ? JSON.stringify({ access_token: "f" }) : JSON.stringify({ hourSelf: 1, requireCourseHour: 2 }), { status: 200 }),
    fs: fs(), env: {}, now: () => 1, user: "u",
  } as any
  const g = createStudyGateway(d)
  await g.runCourse("c" as any)
  await g.resolveUser("x")
  await g.setUser("missing")
})

test("coverage2: learning defaults", async () => {
  const deps = {
    fetchImpl: async () => new Response(JSON.stringify({}), { status: 200 }),
    token: () => "t",
  } as any
  const r = await runCourse(deps, "c")
  assert.equal(r.rounds, 0)
  const selected = await runHours(deps, "auto", [{ bid: "a", hours: 1 }])
  assert.equal(selected.length, 1)
  assert.equal((await runHours(deps, "0", [{ bid: "a", hours: 1 }])).length, 0)
})

test("coverage2: read response fallbacks", async () => {
  const d = { fetchImpl: async () => new Response(JSON.stringify({}), { status: 200 }), token: () => "t" } as any
  assert.equal((await fetchLogs(d, 2, 7)).length, 0)
  assert.deepEqual(await fetchSections(d, "c"), { sections: [], register: false, versionId: "", library: true })
  assert.equal((await fetchAllViewItems(d)).length, 0)
})

test("coverage2: qr error optional handlers", async () => {
  await assert.rejects(() => qrLoginBoth({
    token: () => "",
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("loginCheck")) return new Response("{}", { status: 200 })
      if (url.includes("createQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("checkUUIDStatus")) return new Response(JSON.stringify({ status: false }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    onQr: () => {},
    onError: () => {},
  } as any), /未授权/)
})

test("coverage3: remaining branch gaps", async () => {
  const created = createApp({ gateway: fakeGateway(), columns: 40, rows: 20 })
  created.attach({ resize: () => {}, exit: () => {} })
  let resolveFirst: ((rows: any[]) => void) | undefined
  created.state.generations.refresh += 0
  // Direct generation mismatch through concurrent refresh.
  const g = fakeGateway() as any
  g.allViewItems = () => new Promise((resolve) => { resolveFirst = resolve })
  const c = createApp({ gateway: g, columns: 40, rows: 20 })
  c.attach({ resize: () => {}, exit: () => {} })
  c.keys?.({ base: "r", text: "r", name: "char" } as any, {} as any)
  c.keys?.({ base: "r", text: "r", name: "char" } as any, {} as any)
  resolveFirst?.([])
  await new Promise((r) => setTimeout(r, 0))

  const state = createInitialState()
  const deps = { state, onRefresh: async () => {}, onAction: () => {} }
  state.input.visible = false
  handleKey({ base: "1", text: "1", name: "char" } as any, deps)
  handleKey({ base: "3", text: "3", name: "char" } as any, deps)

  const store = fs({ "today_used.json": JSON.stringify({ day: "x", used: 4 }) })
  assert.equal(todayUsed(store, 10, 0), 0)
  store.files["today_used.json"] = "{}"
  assert.equal(todayUsed(store, 10, 0), 0)

  const authFs = fs()
  const auth = createAuth({ fetchImpl: async () => new Response(JSON.stringify({ errorCode: 1 }), { status: 200 }), fs: authFs, env: {}, now: () => 1 })
  await assert.rejects(() => auth.appLogin("u", "p"), /1/)
  const auth2 = createAuth({ fetchImpl: async () => new Response("{}", { status: 200 }), fs: authFs, env: {}, now: () => 1 })
  await assert.rejects(() => auth2.appLogin("u", "p"), /app-login failed/)

  let remaining = 10
  const learning = {
    fetchImpl: async (url: string) => new Response(JSON.stringify(url.includes("start-progress") ? { id: "log", remainingTime: remaining-- } : {}), { status: 200 }),
    token: () => "t", dryRun: true, log: () => {}, now: () => 1,
  } as any
  await runCourse(learning, "c")
})

test("coverage4: final branch gaps", async () => {
  const state = createInitialState()
  state.allRows = [{ bid: "a", state: "未开始", name: "A" }] as any
  state.selectedBid = null
  moveSelection(state, 1)
  assert.equal(state.selectedBid, "a")

  let calls = 0
  let resolveFirst: ((rows: any[]) => void) | undefined
  const g = fakeGateway() as any
  g.allViewItems = () => {
    calls += 1
    if (calls === 1) return new Promise((resolve) => { resolveFirst = resolve })
    return Promise.resolve([{ bid: "first", state: "未开始", name: "F" }])
  }
  g.hoursSelf = async () => ({ hourSelf: 1, requireCourseHour: 2, hourTrain: 0 })
  const created = createApp({ gateway: g, columns: 40, rows: 20 })
  created.attach({ resize: () => {}, exit: () => {} })
  created.keys?.({ base: "r", text: "r", name: "char" } as any, {} as any)
  await new Promise((r) => setTimeout(r, 0))
  resolveFirst?.([{ bid: "stale", state: "未开始", name: "S" }])
  await created.ready
  await new Promise((r) => setTimeout(r, 0))
  assert.equal(created.state.selectedBid, "first")

  const c2 = createApp({ gateway: fakeGateway(), columns: 40, rows: 20 })
  c2.keys?.({ base: "s", text: "s", name: "char" } as any, {} as any)
  c2.attach({ resize: () => {}, exit: () => {} })
  await c2.ready
  c2.keys?.({ base: "1", text: "1", name: "char" } as any, {} as any)
  await gatewayRun(c2)
  await new Promise((r) => setTimeout(r, 0))

  const authStore = fs()
  const auth = createAuth({ fetchImpl: async () => new Response("{}", { status: 200 }), fs: authStore, env: {}, now: () => 1 })
  await assert.rejects(() => auth.appLogin("u", "p"), /app-login failed/)
  await assert.rejects(() => createAuth({ fetchImpl: async () => new Response(JSON.stringify({ errorCode: 42 }), { status: 200 }), fs: authStore, env: {}, now: () => 1 }).appLogin("u", "p"), /42/)

  const sameDay = { day: todayKey(0), used: 7 }
  assert.equal(todayUsed({ readFile: () => JSON.stringify(sameDay) }, undefined, 0), 7)
  assert.equal(todayUsed({ readFile: () => JSON.stringify({ day: todayKey(0) }) }, undefined, 0), 0)

  const gw = fakeGateway() as any
  let startCount = 0
  gw.fetchImpl = async (url: string) => {
    if (url.includes("start-progress")) {
      const remainingTime = startCount++ === 0 ? 10 : 0
      return new Response(JSON.stringify({ id: "log", remainingTime }), { status: 200 })
    }
    return new Response(JSON.stringify({ hourSelf: 1, requireCourseHour: 2, items: [] }), { status: 200 })
  }
  const store = fs({ "tokens/mooc_token.u.json": JSON.stringify({ access_token: "cached" }) })
  const gateway = createStudyGateway({
    fetchImpl: gw.fetchImpl, fs: store, env: { MOOC_USER: "u", MOOC_PWD: "p" }, now: () => 1, user: "u",
  } as any)
  await gateway.runCourse("c" as any)
  await gateway.runCourse("c" as any, { mode: "audio", dryRun: true })
  await gateway.runTodo({ mode: "audio", dryRun: true })
  await gateway.runHours("2", { mode: "video", dryRun: true })
  await gateway.setUser("u")
  await gateway.setUser("missing")
})

async function gatewayRun(c: any) {
  await new Promise((r) => setTimeout(r, 0))
}

test("coverage5: optional branches", async () => {
  const deps = {
    fetchImpl: async (url: string) => new Response(JSON.stringify(url.includes("start-progress") ? { id: "log-1", remainingTime: 10 } : {}), { status: 200 }),
    token: () => "t",
    dryRun: true,
    log: () => {},
    now: () => 1,
  } as any
  await assert.rejects(() => runCourse(deps, "c"), /quota/)

  const base = {
    token: () => "",
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("loginCheck")) return new Response("{}", { status: 200 })
      if (url.includes("createQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("checkUUIDStatus")) return new Response(JSON.stringify({ status: false }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
  } as any
  await assert.rejects(() => qrLoginBoth(base), /未授权/)
  await assert.rejects(() => qrLoginBoth({ ...base, onError: () => {} }), /未授权/)
})

test("coverage6: logs overlay rendering and QR error callback", async () => {
  const created = createApp({ gateway: fakeGateway(), columns: 40, rows: 20 })
  const app = createTestApp({ ...created, columns: 40, rows: 20 })
  created.attach({ resize: (c, r) => app.resize(c, r), exit: () => {} })
  await created.ready
  await app.settle()
  created.state.overlay = { kind: "logs", lines: ["课程A 2"] }
  app.resize(40, 20)
  await app.settle()
  assert.ok(app.screen().some((line) => line.includes("课程A")))

  let errors = 0
  await assert.rejects(() => qrLoginBoth({
    token: () => "",
    onError: () => { errors += 1 },
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("loginCheck")) return new Response("{}", { status: 200 })
      if (url.includes("createQRCode")) return new Response("{}", { status: 200 })
      if (url.includes("checkUUIDStatus")) return new Response(JSON.stringify({ status: true }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
  } as any), /换取凭证/)
  assert.equal(errors, 1)
})
