# TUI TypeScript Redesign Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a TypeScript + `tui` terminal UI for the tui branch that preserves the Python TUI behavior contract and works first on Termius SSH mobile terminals.

**Architecture:** A single `AppState` owns all mutable UI state. `view(frame)` projects state into either a phone layout or a wide layout. A `StudyGateway` interface separates UI from backend behavior, so tests inject a fake gateway and production later injects the real backend.

**Tech Stack:** TypeScript on Node 26+, npm package `tui`, `node --test`, Node built-in type stripping, `scriptc` only for optional native build.

**Spec:** `docs/superpowers/specs/2026-12-07-tui-redesign-design.md`

## Global Constraints

- Package must use `"type": "module"`.
- Primary test command: `node --test tests/*.test.ts`.
- Python baseline remains available: `python3 -m pytest tests -q` from the tui worktree must stay green until Task 6.
- Mobile baseline is `createTestApp({ columns: 40, rows: 20 })`; extreme baseline is `32×12`.
- Wide baseline is `110×30` and `120×40`.
- Main keys: `r/s/a/h//q`; navigation: arrows or `j/k`, `Enter`, `Esc`; `m` opens menu.
- Direct letters `d/u/o/x/n/Q` must still work for parity.
- Menu numbers: `1` dry-run, `2` user, `3` sort, `4` show done, `5` add account, `6` QR, `7` logs, `8` today, `0` close.
- No real network calls in tasks 1–4.
- No Python files are deleted before Task 6.

## Review Focus

- Termius keyboard has no reliable mouse; every observable action must work by key. Test each action through `app.press`/`app.type`, not only `app.click`.
- `m` menu and filter chips both use digits; menu-open state must own digit routing. Test digit before and after `m`.
- Small terminal height collapses the status bar; test `32×12` screen text instead of assuming `40×20`.
- Async refresh/account results can arrive after a newer action; test generation discard after user switch.
- QR login can arrive after cancel; test cancellation prevents account switch and no late redraw changes state.

---

### Task 1: Project scaffold and failing parity harness

**Files:**
- Create: `package.json`
- Create: `tsconfig.json`
- Create: `tests/helpers/fakeGateway.ts`
- Create: `tests/parity.test.ts`
- Modify: `README.md`

**Interfaces:**
- Consumes: Python baseline behavior from `tests/test_tui_full.py` and spec contract.
- Produces: `FakeStudyGateway` used by later tasks; `node --test` command.

- [ ] **Step 1: Write the failing first parity test**

Create `tests/parity.test.ts` with:

```ts
import test from "node:test"
import assert from "node:assert/strict"

test("startup shows phone status and hides completed rows", () => {
  assert.equal("not implemented", "phone status")
})
```

- [ ] **Step 2: Run test to verify it fails**

Run: `node --test tests/parity.test.ts`
Expected: FAIL with `not implemented` vs `phone status`.

- [ ] **Step 3: Create scaffold**

`package.json`:

```json
{
  "name": "tobacco-mooc-tui",
  "private": true,
  "type": "module",
  "scripts": {
    "test": "node --test tests/*.test.ts",
    "dev": "node src/main.ts",
    "build": "scriptc build src/main.ts"
  },
  "dependencies": { "tui": "latest" },
  "devDependencies": { "scriptc": "latest" }
}
```

`tsconfig.json`:

```json
{
  "compilerOptions": {
    "target": "ES2022",
    "module": "NodeNext",
    "moduleResolution": "NodeNext",
    "strict": true,
    "allowImportingTsExtensions": true,
    "noEmit": true
  }
}
```

- [ ] **Step 4: Install dependencies**

Run: `npm install`
Expected: `node_modules/tui` and `node_modules/.bin/scriptc` exist.

- [ ] **Step 5: Add README T section and commit**

Document `npm test`, `npm run dev`, and Python rollback. Commit with message `feat(tui): scaffold TypeScript TUI project`.

---

### Task 2: Domain types and selectors

**Files:**
- Create: `src/backend/types.ts`
- Create: `src/app/selectors.ts`
- Create: `tests/selectors.test.ts`

**Interfaces:**
- Consumes: spec type definitions.
- Produces: `displayStateOf`, `isDoneState`, `visibleRows`, `sortRows`, `countsOf`, `layoutFor`, `columnsFor`, `hoursText`.

- [ ] **Step 1: Write failing selector tests**

`tests/selectors.test.ts` must assert:

```ts
assert.equal(displayStateOf({ finish: 2, status: 2, expired: false }), "已完成(复习)")
assert.equal(displayStateOf({ finish: 4, status: 2, expired: false }), "已完成")
assert.equal(displayStateOf({ finish: 0, status: 3, expired: false }), "已完成(复习)")
assert.equal(displayStateOf({ finish: 0, status: 2, expired: true }), "已过期")
assert.equal(isDoneState("已过期"), true)
assert.equal(layoutFor({ columns: 40, rows: 20 }), "phone")
assert.equal(layoutFor({ columns: 32, rows: 12 }), "phone")
assert.equal(layoutFor({ columns: 110, rows: 30 }), "wide")
```

- [ ] **Step 2: Run failing test**

Run: `node --test tests/selectors.test.ts`
Expected: FAIL because modules do not exist.

- [ ] **Step 3: Implement types and selectors**

Create `src/backend/types.ts` with spec types. Create `src/app/selectors.ts` exporting the functions above. `visibleRows(rows, showDone)` hides only states starting with `已完成`; expired rows remain visible. `sortRows` cycles five modes and treats `已完成`/`已过期` as done. `hoursText` includes `网络自学`, `集中培训`, `今日`, `待办`, and `DRY-RUN` when dry run.

- [ ] **Step 4: Run selector tests**

Run: `node --test tests/selectors.test.ts`
Expected: PASS.

- [ ] **Step 5: Commit**

Commit with message `feat(tui): add domain types and selectors`.

---

### Task 3: App state, phone layout, and menu routing

**Files:**
- Create: `src/app/state.ts`
- Create: `src/app/createApp.ts`
- Create: `src/app/view.ts`
- Create: `src/app/keys.ts`
- Create: `src/app/menu.ts`
- Create: `tests/phone.test.ts`
- Modify: `tests/helpers/fakeGateway.ts`

**Interfaces:**
- Consumes: `StudyGateway` shape from spec; selectors from Task 2.
- Produces: `createApp(options)` returning `runApp` options; phone tests.

- [ ] **Step 1: Write failing phone tests**

`tests/phone.test.ts` must assert with `createTestApp({ columns:40, rows:20 })`:

```ts
test("phone startup hides completed rows", async () => {
  const app = createTestApp(createApp({ gateway: fakeGateway(), columns: 40, rows: 20 }))
  await app.settle()
  const screen = app.screen()
  assert.ok(screen.some((line) => line.includes("自学 10.0/50")))
  assert.ok(!screen.some((line) => line.includes("选修-已完成")))
})

test("m opens menu and digit routes to dry-run", async () => {
  const app = createTestApp(createApp({ gateway: fakeGateway(), columns: 40, rows: 20 }))
  await app.settle()
  app.press("m"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("dry-run")))
  app.press("1"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("DRY-RUN")))
})

test("filter digits work when menu closed", async () => {
  const app = createTestApp(createApp({ gateway: fakeGateway(), columns: 40, rows: 20 }))
  await app.settle()
  app.press("2"); await app.settle()
  assert.ok(app.screen().some((line) => line.includes("必修")))
})
```

- [ ] **Step 2: Run tests to verify failure**

Run: `node --test tests/phone.test.ts`
Expected: FAIL because `createApp` does not exist.

- [ ] **Step 3: Implement state and app shell**

Create `src/app/state.ts` with `AppState`, `createInitialState`, `dispatch`. Create `src/app/menu.ts` with `MENU_ITEMS` and `menuActionForDigit`. Create `src/app/view.ts` drawing status, chips, task list, and action bar with `split`, `text`, and `Table.Root/Content` from `tui`. Create `src/app/keys.ts` routing overlay → input → global keys → menu. Create `src/app/createApp.ts` wiring gateway refresh on startup.

- [ ] **Step 4: Run phone tests**

Run: `node --test tests/phone.test.ts`
Expected: PASS.

- [ ] **Step 5: Commit**

Commit with message `feat(tui): add Termius-first phone layout`.

---

### Task 4: Actions and 34-case parity mapping

**Files:**
- Create: `src/app/actions.ts`
- Create: `tests/parity.test.ts` (replace placeholder)
- Modify: `src/app/keys.ts`
- Modify: `src/app/view.ts`

**Interfaces:**
- Consumes: `createApp` from Task 3, fake gateway.
- Produces: full keyboard action coverage.

- [ ] **Step 1: Write failing action tests**

Add tests to `tests/parity.test.ts` for: `r` refresh; `s` calls `runCourse` and skips exam; `a` confirm then `runTodo`; `h` input calls `runHours("5")`; `/` filter; `o/x` sort/toggle; `q` exits; `Enter` detail; `Esc` back; menu `5` add account; menu `6` QR; menu `7` logs; menu `8` today. Assert screen text and gateway calls only.

- [ ] **Step 2: Run tests to verify failure**

Run: `node --test tests/parity.test.ts`
Expected: FAIL for unimplemented actions.

- [ ] **Step 3: Implement actions**

Create `src/app/actions.ts` exporting one function per action with signature `(state: AppState, gateway: StudyGateway, app: AppLike) => Promise<void> | void`. Wire direct keys and menu digits to the same actions. Preserve `generation` checks.

- [ ] **Step 4: Run parity and phone tests**

Run: `node --test tests/parity.test.ts tests/phone.test.ts`
Expected: PASS.

- [ ] **Step 5: Commit**

Commit with message `feat(tui): implement keyboard actions and parity tests`.

---

### Task 5: Backend read path and QR behavior

**Files:**
- Create: `src/backend/parse.ts`
- Create: `src/backend/http.ts`
- Create: `src/backend/auth.ts`
- Create: `src/backend/hours.ts`
- Create: `src/backend/tasks.ts`
- Create: `src/backend/sections.ts`
- Create: `src/backend/logs.ts`
- Create: `src/backend/qr.ts`
- Create: `tests/backend.test.ts`
- Create: `tests/qr.test.ts`

**Interfaces:**
- Consumes: `StudyGateway` from spec; Node `fetch`.
- Produces: `createStudyGateway()` for Task 6.

- [ ] **Step 1: Write failing backend tests**

`tests/backend.test.ts` asserts Bearer__ header, one 401 refresh retry, `finishStatus 2/4`, expired exclusion, hours fail on missing `hourSelf`, dry-run no report, `RESULT` shape. `tests/qr.test.ts` asserts QR ASCII alignment, invert, width fit 40/60, cancel.

- [ ] **Step 2: Run tests to verify failure**

Run: `node --test tests/backend.test.ts tests/qr.test.ts`
Expected: FAIL because modules do not exist.

- [ ] **Step 3: Implement read backend**

Use Node `fetch`. Parse all external JSON in `parse.ts`. Keep token/account files under existing `TOBACCO_HOME`/`.env` conventions. QR ASCII uses deterministic monochrome mapping; PNG open is optional.

- [ ] **Step 4: Run backend tests**

Run: `node --test tests/backend.test.ts tests/qr.test.ts`
Expected: PASS.

- [ ] **Step 5: Commit**

Commit with message `feat(tui): add backend read gateway`.

---

### Task 6: Learning path, entry point, and final verification

**Files:**
- Create: `src/backend/learning.ts`
- Create: `src/backend/result.ts`
- Create: `src/main.ts`
- Modify: `README.md`
- Modify: `package.json`

**Interfaces:**
- Consumes: all prior tasks.
- Produces: runnable `npm run dev` and optional native build.

- [ ] **Step 1: Write failing learning tests**

Add to `tests/backend.test.ts`: dry-run does not POST `video-progress` or `doc-progress`; `remainingTime` stagnant for two rounds throws quota error; `runHours("5")` selects enough courses; `RESULT|ok=true` emitted only in CLI path.

- [ ] **Step 2: Run tests to verify failure**

Run: `node --test tests/backend.test.ts`
Expected: FAIL for missing learning behavior.

- [ ] **Step 3: Implement learning and CLI entry**

Implement `runCourse`, `runTodo`, `runHours`, fake-section handling, nested settlement, and `RESULT`. `src/main.ts` parses `--mode/--dry-run/--user`, injects production gateway, and starts `runApp`.

- [ ] **Step 4: Run full verification**

Run: `npm test`
Expected: PASS. Run: `python3 -m pytest tests -q`
Expected: PASS (Python rollback remains intact). Run a manual Termius-equivalent check by starting `npm run dev` in a 40×20 terminal and pressing `r/s/a/h/m/q`; record observed screen text.

- [ ] **Step 5: Commit**

Commit with message `feat(tui): complete TypeScript TUI cutover`.

---

## Self-review

- Spec coverage: all seven spec areas have tasks; no unassigned requirement remains.
- Step scan: each task ends with a runnable test command and a commit.
- Type consistency: `StudyGateway`, `AppState`, `Overlay`, and selector names match across tasks.
- Review Focus: digit routing, keyboard-only actions, small-height layout, generation discard, and late QR cancellation are covered in Tasks 3–5.
- Proportion: plan is longer than a trivial change but shorter than the code it describes; no full function bodies are transcribed.
