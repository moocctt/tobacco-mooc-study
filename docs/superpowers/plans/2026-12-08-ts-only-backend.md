# TS-only Backend Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Remove the Python runtime bridge from the TUI and implement every backend behavior in TypeScript with 100% line, branch, and function coverage.

**Architecture:** All IO is injected. `createStudyGateway()` composes crypto, HTTP, auth, parsing, learning, logs, and QR modules into the existing `StudyGateway` interface. The UI stays unchanged.

**Tech Stack:** TypeScript on Node 26+, Node `crypto`/`fetch`/`fs`, npm `tui` and `pngjs`, `node --test --experimental-test-coverage`.

**Spec:** `docs/superpowers/specs/2026-12-08-ts-only-backend-design.md`

## Global Constraints

- No `spawnSync`, `child_process`, or `python3` in `src/`.
- `Authorization` header is exactly `Bearer__<token>`.
- AES fields use AES-128-ECB/PKCS7/Base64, one field at a time.
- `dry-run` never POSTs progress endpoints.
- QR ASCII must be generated from decoded PNG pixels.
- Coverage command: `node --test --experimental-test-coverage tests/*.test.ts`.
- Required coverage: line 100%, branch 100%, functions 100%.

## Review Focus

- app-login field encryption and empty captcha handling.
- 401 retry exactly once.
- `finishStatus` 2/4 and `expired` parsing.
- 90-second learning step cap and terminal flush.
- Quota stagnation and dry-run no-report.
- QR decode for both channels and failure diagnostics.

---

### Task 1: Coverage gate and crypto/auth

**Files:**
- Modify: `package.json`
- Create: `src/backend/crypto.ts`
- Create: `src/backend/auth.ts`
- Create: `tests/crypto.test.ts`
- Create: `tests/auth.test.ts`

**Interfaces:**
- Produces: `encField`, `appLogin`, `loadToken`, `saveToken`, `resolveUser`, `addAccount`.

- [ ] **Step 1: Write failing crypto/auth tests**
Assert `encField("1")` equals the known base64 from the spec, empty input stays empty, app-login sends all fields with encrypted values, token save/load round-trips under injected fs.
- [ ] **Step 2: Run tests to verify failure**
Run `node --test tests/crypto.test.ts tests/auth.test.ts`; expected FAIL.
- [ ] **Step 3: Implement crypto/auth with DI**
Use `node:crypto`; inject `fetchImpl`, `fs`, `env`, `now`.
- [ ] **Step 4: Run tests**
Run focused tests; expected PASS.
- [ ] **Step 5: Add coverage script**
Add `test:coverage` script and commit.

### Task 2: HTTP, parse, hours, tasks, sections, logs

**Files:**
- Modify: `src/backend/http.ts`, `src/backend/parse.ts`, `src/backend/index.ts`
- Create: `src/backend/hours.ts`, `src/backend/tasks.ts`, `src/backend/sections.ts`, `src/backend/logs.ts`
- Create: `tests/http.test.ts`, `tests/parse.test.ts`, `tests/readGateway.test.ts`

**Interfaces:**
- Consumes: auth token/refresh.
- Produces: read-path gateway methods.

- [ ] **Step 1: Write failing read tests**
Cover Bearer__, 401 retry, bad JSON, done/expired parsing, hours missing field, allViewItems merge, sections fallback, logs merge.
- [ ] **Step 2: Run tests to verify failure**
- [ ] **Step 3: Implement read modules**
- [ ] **Step 4: Run focused tests**
- [ ] **Step 5: Commit**

### Task 3: Learning engine

**Files:**
- Modify: `src/backend/learning.ts`
- Create: `tests/learning.test.ts`

**Interfaces:**
- Consumes: injected fetch and gateway helpers.
- Produces: `runCourse`, `runTodo`, `runHours`, `QuotaExhausted`.

- [ ] **Step 1: Write failing learning tests**
Assert 90s cap, backdated createTime, terminal flush, dry-run no POST, quota stagnation, todo stops on quota, hours target selection.
- [ ] **Step 2: Run tests to verify failure**
- [ ] **Step 3: Implement learning engine**
- [ ] **Step 4: Run focused tests**
- [ ] **Step 5: Commit**

### Task 4: QR and accounts

**Files:**
- Modify: `src/backend/qr.ts`, `src/backend/auth.ts`
- Create: `tests/qr.test.ts`, `tests/accounts.test.ts`

**Interfaces:**
- Produces: PNG-to-ASCII, invert/channel, dual QR flow, account add/resolve.

- [ ] **Step 1: Write failing QR/account tests**
Include real tiny PNG fixtures via injected pngjs-compatible decoder.
- [ ] **Step 2: Run tests to verify failure**
- [ ] **Step 3: Implement QR and account flows**
- [ ] **Step 4: Run focused tests**
- [ ] **Step 5: Commit**

### Task 5: Remove bridge and reach 100% coverage

**Files:**
- Delete: `src/backend/pythonGateway.ts`, `scripts/ts_bridge.py`
- Modify: `src/backend/index.ts`, `src/main.ts`, tests
- Create: `tests/index.test.ts`

**Interfaces:**
- Consumes: all prior tasks.
- Produces: `createStudyGateway()` with no Python path.

- [ ] **Step 1: Write failing no-bridge tests**
Assert source contains no `python3`/`child_process`; gateway exposes all methods.
- [ ] **Step 2: Run tests to verify failure**
- [ ] **Step 3: Remove bridge and wire TS gateway**
- [ ] **Step 4: Run coverage and close every uncovered branch with a test**
Expected `node --test --experimental-test-coverage tests/*.test.ts` reports 100/100/100.
- [ ] **Step 5: Commit**
