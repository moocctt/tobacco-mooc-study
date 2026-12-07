import type { Key } from "tui"
import type { AppState } from "./state.ts"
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

  if (state.overlay.kind === "qr") {
    const qr = state.overlay
    if (c === "i") { qr.invert = !qr.invert; return true }
    if (c === "1" || c === "2") { qr.channel = c === "1" ? "app" : "wechat"; return true }
    if (c === "o") { void deps.onAction("openImage", key); return true }
    if (c === "escape" || c === "q") { void deps.onAction("escape", key); return true }
    return true
  }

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
      void deps.onAction("escape", key)
      return true
    }
    if (key.name === "enter") {
      void deps.onAction(`submit:${state.input.mode}`, key)
      return true
    }
    if (key.name === "backspace") {
      state.input.value = state.input.value.slice(0, -1)
      return true
    }
    if (key.name === "paste" && key.text) {
      state.input.value += key.text
      return true
    }
    if (key.text && key.text.length === 1) {
      state.input.value += key.text
      return true
    }
    return true
  }

  if (state.overlay.kind === "confirm") {
    if (c === "enter") void deps.onAction("confirm-yes", key)
    else if (c === "escape") void deps.onAction("confirm-no", key)
    return true
  }

  if (state.overlay.kind === "sections" || state.overlay.kind === "logs") {
    if (c === "escape" || c === "q") void deps.onAction("escape", key)
    return true
  }

  switch (c) {
    case "r":
      void deps.onRefresh()
      return true
    case "m":
      state.overlay = { kind: "menu" }
      return true
    case "q":
    case "s":
    case "study":
    case "a":
    case "studyAll":
    case "h":
    case "hours":
    case "/":
    case "filter":
    case "d":
    case "u":
    case "user":
    case "o":
    case "x":
    case "n":
    case "addAccount":
    case "Q":
    case "qrLogin":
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
      void deps.onAction("log:筛选 全部")
      return true
    case "2":
      state.filterKey = "必修"
      void deps.onAction("log:筛选 必修")
      return true
    case "3":
      state.filterKey = "今日"
      void deps.onAction("log:筛选 今日")
      return true
    default:
      return false
  }
}
