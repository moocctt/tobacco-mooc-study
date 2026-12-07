import test from "node:test"
import assert from "node:assert/strict"
import { qrAscii, qrFits } from "../src/backend/qr.ts"

function png(rows: string[]) {
  return new TextEncoder().encode(rows.join("\n"))
}

test("qr ascii aligns rows and applies invert", () => {
  const source = png(["##..", "##..", "....", "####"])
  const normal = qrAscii(source, 12)
  const inverted = qrAscii(source, 12, true)
  const lines = normal.split("\n")
  assert.equal(new Set(lines.map((l) => Array.from(l).length)).size, 1)
  assert.notEqual(normal, inverted)
})

test("qr fits 40 and 60 column terminals", () => {
  assert.equal(qrFits(33, 40, 20), true)
  assert.equal(qrFits(60, 40, 20), false)
  assert.equal(qrFits(56, 60, 20), true)
})
