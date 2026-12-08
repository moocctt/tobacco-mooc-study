import type { DrawOp, Rect } from "../../src/app/viewModel.ts"
import { sanitizeTerminalText } from "../../src/app/ansi.ts"

export interface DomSpan {
  text: string
  style: string
}

export function domLines(ops: DrawOp[], rect: Pick<Rect, "columns" | "rows">): DomSpan[][] {
  const grid: DomSpan[] = Array.from({ length: rect.columns * rect.rows }, () => ({ text: " ", style: "normal" }))
  for (const op of ops) {
    Array.from(sanitizeTerminalText(op.text)).forEach((char, i) => {
      const x = op.x + i
      if (x < 0 || x >= rect.columns || op.y < 0 || op.y >= rect.rows) return
      grid[op.y * rect.columns + x] = { text: char, style: op.style }
    })
  }
  return Array.from({ length: rect.rows }, (_, y) => {
    const spans: DomSpan[] = []
    for (let x = 0; x < rect.columns; x += 1) {
      const cell = grid[y * rect.columns + x]
      const last = spans.at(-1)
      if (last && last.style === cell.style) last.text += cell.text
      else spans.push({ ...cell })
    }
    return spans
  })
}

export function renderDom(host: HTMLElement, ops: DrawOp[], rect: Pick<Rect, "columns" | "rows">): void {
  host.replaceChildren(...domLines(ops, rect).map((spans) => {
    const row = document.createElement("div")
    row.className = "dom-line"
    row.replaceChildren(...spans.map((span) => {
      const el = document.createElement("span")
      el.className = `style-${span.style}`
      el.textContent = span.text
      return el
    }))
    return row
  }))
}
