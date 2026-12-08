import test from "node:test"
import assert from "node:assert/strict"
import { renderAnsi, sanitizeTerminalText, screenLines } from "../src/app/ansi.ts"
import type { DrawOp } from "../src/app/viewModel.ts"

const ops: DrawOp[] = [
  { x: 0, y: 0, text: "自学 10.0/50", style: "title" },
  { x: 0, y: 1, text: "r刷 s学", style: "muted" },
]

test("sanitizeTerminalText removes control characters", () => {
  assert.equal(sanitizeTerminalText("a\x1b[31mb\x00c\n"), "abc")
})

test("renderAnsi positions styled text and skips invalid ops", () => {
  const ansi = renderAnsi([...ops, { x: 99, y: 99, text: "out", style: "normal" }], { columns: 40, rows: 20 })
  assert.ok(ansi.startsWith("\x1b[?2026h\x1b[H\x1b[2J"))
  assert.ok(ansi.includes("\x1b[1;1H\x1b[1;38;2;122;162;255m自学 10.0/50"))
  assert.ok(ansi.includes("\x1b[2;1H\x1b[38;2;138;138;138mr刷 s学"))
  assert.ok(!ansi.includes("out"))
  assert.ok(ansi.endsWith("\x1b[?2026l"))
})

test("screenLines reconstructs the visible grid", () => {
  assert.deepEqual(screenLines(ops, { columns: 12, rows: 2 }), ["自学 10.0/50", "r刷 s学"])
})
