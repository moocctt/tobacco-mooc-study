import type { DrawOp, Rect } from "./viewModel.ts"
import { STYLE_ANSI } from "./styles.ts"

export function sanitizeTerminalText(value: string): string {
  return value.replace(/\x1b\[[0-?]*[ -/]*[@-~]|[\x00-\x1f\x7f]/g, "")
}

export function renderAnsi(ops: DrawOp[], rect: Pick<Rect, "columns" | "rows">): string {
  const parts = ["\x1b[?2026h", "\x1b[H\x1b[2J"]
  for (const op of ops) {
    const text = sanitizeTerminalText(op.text)
    if (!text || op.x < 0 || op.y < 0 || op.x >= rect.columns || op.y >= rect.rows) continue
    parts.push(`\x1b[${op.y + 1};${op.x + 1}H`, STYLE_ANSI[op.style], text, "\x1b[0m")
  }
  parts.push("\x1b[?2026l")
  return parts.join("")
}

export function screenLines(ops: DrawOp[], rect: Pick<Rect, "columns" | "rows">): string[] {
  const grid = Array.from({ length: rect.rows }, () => Array.from({ length: rect.columns }, () => " "))
  for (const op of ops) {
    const text = sanitizeTerminalText(op.text)
    Array.from(text).forEach((char, i) => {
      const x = op.x + i
      if (x >= 0 && x < rect.columns && op.y >= 0 && op.y < rect.rows) grid[op.y][x] = char
    })
  }
  return grid.map((row) => row.join("").replace(/\s+$/, ""))
}
