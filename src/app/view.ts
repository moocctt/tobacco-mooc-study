import { type Frame, text } from "tui"
import type { AppState } from "./state.ts"
import { viewModel } from "./viewModel.ts"
import { STYLES } from "./styles.ts"
import { qrAscii } from "../backend/qr.ts"

export function view(state: AppState): (frame: Frame) => void {
  return (frame) => {
    for (const op of viewModel(state, frame.rect, { qrAscii })) {
      text(frame, op.x, op.y, op.text, STYLES[op.style])
    }
  }
}
