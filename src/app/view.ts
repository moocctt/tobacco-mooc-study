import { type Frame, text, type StyleInput } from "tui"
import type { AppState } from "./state.ts"
import { viewModel, type StyleKey } from "./viewModel.ts"

const STYLES: Record<StyleKey, StyleInput> = {
  normal: {},
  title: { fg: "#7aa2ff", bold: true },
  muted: { fg: "#8a8a8a" },
  selected: { fg: "#5fd787", bold: true },
  warn: { fg: "#ffcf70" },
  error: { fg: "#ff6166", bold: true },
  accent: { fg: "#ffffff", bg: "#1f6feb", bold: true },
}

export function view(state: AppState): (frame: Frame) => void {
  return (frame) => {
    for (const op of viewModel(state, frame.rect)) {
      text(frame, op.x, op.y, op.text, STYLES[op.style])
    }
  }
}
