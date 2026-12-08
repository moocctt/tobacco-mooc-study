import "@xterm/xterm/css/xterm.css"
import { FitAddon } from "@xterm/addon-fit"
import { Terminal } from "@xterm/xterm"
import type { Key } from "tui"
import { createController } from "../../src/app/controller.ts"
import { MENU_ITEMS } from "../../src/app/menu.ts"
import { renderAnsi, screenLines } from "../../src/app/ansi.ts"
import { viewModel } from "../../src/app/viewModel.ts"
import { createWebGateway } from "./gateway.ts"
import { renderDom } from "./dom.ts"
import { applyScenario, type WebScenario } from "./scenarios.ts"
import { harnessQrAscii } from "./qrAscii.ts"

const screen = document.querySelector<HTMLElement>("#screen")!
const terminalHost = document.querySelector<HTMLElement>("#terminal")!
const domScreen = document.querySelector<HTMLElement>("#dom-screen")!
const mobileInput = document.querySelector<HTMLInputElement>("#mobile-input")!
const rendererLabel = document.querySelector<HTMLElement>("#renderer-label")!

const params = new URLSearchParams(location.search)
const forcedDom = params.get("renderer") === "dom" || params.has("scenario")
const scenario = params.get("scenario") as WebScenario | null
const columns = Math.max(1, Number(params.get("cols")) || 40)
const rows = Math.max(1, Number(params.get("rows")) || 20)
const screenshotMode = params.has("scenario")
const isIOS = /iPad|iPhone|iPod/.test(navigator.userAgent) || (navigator.platform === "MacIntel" && navigator.maxTouchPoints > 1)
const domRenderer = forcedDom || isIOS

const controller = createController({ gateway: createWebGateway(), columns, rows })
let terminal: Terminal | undefined
let fit: FitAddon | undefined

function rect() {
  return {
    x: 0,
    y: 0,
    columns: terminal?.cols ?? columns,
    rows: terminal?.rows ?? rows,
  }
}

function render(): void {
  const ops = viewModel(controller.state, rect(), { qrAscii: harnessQrAscii })
  if (domRenderer) {
    renderDom(domScreen, ops, rect())
    return
  }
  terminal?.write(renderAnsi(ops, rect()))
}

function key(base: string, text = base, name = "char"): Key {
  return { name, text, base } as Key
}

function dispatch(pressed: string): void {
  const k = pressed === "enter" || pressed === "\r" ? key("enter", "\r", "enter")
    : pressed === "escape" || pressed === "\x1b" ? key("escape", "\x1b", "escape")
    : pressed === "backspace" || pressed === "\x7f" || pressed === "\b" ? key("backspace", "\x7f", "backspace")
    : pressed === "up" || pressed === "\x1b[A" || pressed === "\x1bOA" ? key("up", "\x1b[A", "up")
    : pressed === "down" || pressed === "\x1b[B" || pressed === "\x1bOB" ? key("down", "\x1b[B", "down")
    : key(pressed)
  controller.keys(k)
  render()
}

function dispatchData(data: string): void {
  if (data === "\r" || data === "\x1b" || data === "\x7f" || data === "\b" || data.startsWith("\x1b[") || data.startsWith("\x1bO")) {
    dispatch(data)
    return
  }
  for (const char of Array.from(data)) dispatch(char)
}

function button(value: string): HTMLButtonElement {
  const el = document.createElement("button")
  el.type = "button"
  el.dataset.key = value
  el.textContent = value === "escape" ? "Esc" : value === "backspace" ? "⌫" : value === "enter" ? "↵" : value === "up" ? "↑" : value === "down" ? "↓" : value
  el.setAttribute("aria-label", `按键 ${value}`)
  el.addEventListener("click", () => dispatch(value))
  return el
}

function setupKeys(): void {
  const mainRow = document.querySelector<HTMLElement>('[data-row="main"]')!
  const digitRow = document.querySelector<HTMLElement>('[data-row="digits"]')!
  for (const value of ["r", "s", "a", "h", "/", "m", "q"]) mainRow.append(button(value))
  for (const value of ["up", "down", "enter", "escape", "backspace", ...MENU_ITEMS.map((item) => item.digit)]) digitRow.append(button(value))
}

function syncViewport(): void {
  const vv = window.visualViewport
  const height = vv?.height ?? window.innerHeight
  document.documentElement.style.setProperty("--app-height", `${Math.floor(height)}px`)
  if (!domRenderer) {
    try { fit?.fit() } catch { /* hidden while soft keyboard transitions */ }
  }
  render()
}

function setupTerminal(): void {
  rendererLabel.textContent = domRenderer ? "DOM" : "xterm.js"
  terminalHost.dataset.active = domRenderer ? "false" : "true"
  domScreen.dataset.active = domRenderer ? "true" : "false"
  if (domRenderer) return

  terminal = new Terminal({
    allowProposedApi: true,
    cursorBlink: false,
    cursorStyle: "block",
    fontFamily: "ui-monospace, SFMono-Regular, Menlo, Consolas, monospace",
    fontSize: 13,
    lineHeight: 1.15,
    scrollback: 0,
    theme: {
      background: "#0b1020",
      foreground: "#d8e0f0",
      black: "#0b1020",
      brightBlack: "#8a8a8a",
      blue: "#7aa2ff",
      brightGreen: "#5fd787",
      yellow: "#ffcf70",
      red: "#ff6166",
    },
  })
  fit = new FitAddon()
  terminal.loadAddon(fit)
  terminal.open(terminalHost)
  fit.fit()
  terminal.onData((data) => dispatchData(data))
  terminal.onResize(render)
}

await controller.ready
if (scenario) applyScenario(controller.state, scenario)
setupTerminal()
setupKeys()
controller.attach({ redraw: render, exit: () => {} })
const vv = window.visualViewport
vv?.addEventListener("resize", syncViewport)
vv?.addEventListener("scroll", syncViewport)
window.addEventListener("resize", syncViewport)
syncViewport()
if (screenshotMode) document.documentElement.dataset.shot = "true"

let composing = false
mobileInput.addEventListener("compositionstart", () => { composing = true })
mobileInput.addEventListener("compositionend", () => {
  composing = false
  const value = mobileInput.value
  mobileInput.value = ""
  for (const char of Array.from(value)) dispatch(char)
})
mobileInput.addEventListener("keydown", (event) => {
  if (event.key === "Enter" && composing) event.preventDefault()
})
mobileInput.addEventListener("input", () => {
  if (composing) return
  const value = mobileInput.value
  mobileInput.value = ""
  for (const char of Array.from(value)) dispatch(char)
})
screen.addEventListener("click", () => {
  if (domRenderer) mobileInput.focus({ preventScroll: true })
  else terminal?.focus()
})

declare global {
  interface Window {
    __TUI__?: {
      screen: () => string[]
      renderer: () => string
      press: (value: string) => void
    }
  }
}
window.__TUI__ = {
  screen: () => screenLines(viewModel(controller.state, rect(), { qrAscii: harnessQrAscii }), rect()),
  renderer: () => (domRenderer ? "dom" : "xterm"),
  press: dispatch,
}
