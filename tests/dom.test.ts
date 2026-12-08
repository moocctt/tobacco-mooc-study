import test from "node:test"
import assert from "node:assert/strict"
import { domLines } from "../web/src/dom.ts"
import type { DrawOp } from "../src/app/viewModel.ts"

test("domLines groups cells by style and sanitizes controls", () => {
  const ops: DrawOp[] = [
    { x: 0, y: 0, text: "AB\x1bC", style: "title" },
    { x: 2, y: 0, text: "D", style: "muted" },
    { x: 99, y: 99, text: "out", style: "normal" },
  ]
  const lines = domLines(ops, { columns: 4, rows: 1 })
  assert.deepEqual(lines[0].filter((span) => span.text.trim()), [
    { text: "AB", style: "title" },
    { text: "D", style: "muted" },
  ])
})
