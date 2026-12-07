import type { Key } from "tui"
import type { AppState } from "./state.ts"
import { log } from "./state.ts"
import { menuActionForDigit } from "./menu.ts"

export interface KeyHandlerDeps {
  state: AppState
  onRefresh: () => Promise<void>
  onAction: (action: string, key?: Key) => Promise<void> | void
}

function keyChar(key: Key): string {
  return key.base || key.text || key.name
}

export function handleKey(key: Key, deps: KeyHandlerDeps): boolean {
  const { state } = deps
  const c = keyChar(key)

  if (state.overlay.kind === "menu") {
    const action = menuActionForDigit(c)
    if (action) {
      void deps.onAction(action, key)
      return true
    }
    if (c === "escape" || c === "m") {
      state.overlay = { kind: "none" }
      return true
    }
    return true
  }

  if (state.input.visible) {
    if (key.name === "escape") {
      state.input.visible = false
      state.input.value = ""
      return true
    }
    if (key.name === "enter") {
      void deps.onAction(`submit:${state.input.mode}`, key)
      return true
    }
    return false
  }

  switch (c) {
    case "r":
      void deps.onRefresh()
      return true
    case "m":
      state.overlay = { kind: "menu" }
      return true
    case "q":
      state.exitCode = 0
      return true
    case "s":
    case "a":
    case "h":
    case "/":
    case "d":
    case "u":
    case "o":
    case "x":
    case "n":
    case "Q":
    case "enter":
    case "escape":
    case "down":
    case "up":
    case "j":
    case "k":
      void deps.onAction(c, key)
      return true
    case "1":
      state.filterKey = ""
      log(state, "筛选 全部")
      return true
    case "2":
      state.filterKey = "必修"
      log(state, "筛选 必修")
      return true
    case "3":
      state.filterKey = "今日"
      log(state, "筛选 今日")
      return true
    default:
      return false
  }
}
