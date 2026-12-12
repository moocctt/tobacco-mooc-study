import type { CourseId, HoursSnapshot, Mode, QrChannel, SectionRow, TaskRow } from "../backend/types.ts"
import type { MenuItem } from "./menu.ts"

export interface SectionStackEntry {
  row: TaskRow
  data: { sections: SectionRow[]; register: boolean; versionId: string }
}

export type Overlay =
  | { kind: "none" }
  | { kind: "menu" }
  | { kind: "confirm"; message: string; intent: "study-all" }
  | { kind: "sections"; stack: SectionStackEntry[] }
  | { kind: "logs"; lines: string[] }
  | { kind: "qr"; pngs: Partial<Record<QrChannel, Uint8Array>>; paths: Partial<Record<QrChannel, string>>; note: string; invert: boolean; channel: QrChannel; cycle: number }

export type Activity =
  | { kind: "idle" }
  | { kind: "op"; label: string; controller?: AbortController }
  | { kind: "qr"; controller?: AbortController }

export interface InputState {
  visible: boolean
  mode: "hours" | "filter" | "user" | "add"
  value: string
  step: 0 | 1
  username: string
  secret: boolean
}

export interface AppState {
  mode: Mode
  dryRun: boolean
  account: { key: string; displayName: string; source: "password" | "qr-app" | "qr-wechat" }
  accountGeneration: number
  hours: HoursSnapshot | null
  // 今日额度（来自平台按学时算出的工作档），null = 还没拉到
  quota: { cap: number; used: number } | null
  allRows: TaskRow[]
  filterKey: string
  sortMode: number
  showDone: boolean
  selectedBid: CourseId | null
  logs: string[]
  input: InputState
  activity: Activity
  overlay: Overlay
  menu: MenuItem[]
  generations: { refresh: number; hours: number; logs: number; detail: number }
  exitCode: number | null
}

export function createInitialState(mode: Mode = "auto", dryRun = false): AppState {
  return {
    mode,
    dryRun,
    account: { key: "admin", displayName: "admin", source: "password" },
    accountGeneration: 0,
    hours: null,
    quota: null,
    allRows: [],
    filterKey: "",
    sortMode: 0,
    showDone: false,
    selectedBid: null,
    logs: [],
    input: { visible: false, mode: "filter", value: "", step: 0, username: "", secret: false },
    activity: { kind: "idle" },
    overlay: { kind: "none" },
    menu: [],
    generations: { refresh: 0, hours: 0, logs: 0, detail: 0 },
    exitCode: null,
  }
}

export function log(state: AppState, line: string): void {
  state.logs.push(line)
  if (state.logs.length > 300) state.logs.splice(0, state.logs.length - 300)
}
