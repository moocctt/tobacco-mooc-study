import type { AppState } from "./state.ts"
import type { Hours, HoursSnapshot } from "../backend/types.ts"
import { countsOf, filterRows, hoursText, layoutFor, sortRows, visibleRows } from "./selectors.ts"
import { MENU_ITEMS } from "./menu.ts"

export type StyleKey = "normal" | "title" | "muted" | "selected" | "warn" | "error" | "accent"

export interface Rect {
  x: number
  y: number
  columns: number
  rows: number
}

export interface DrawOp {
  x: number
  y: number
  text: string
  style: StyleKey
}

interface DrawArea {
  x: number
  y: number
  columns: number
}

const zero = 0 as Hours
const EMPTY_HOURS: HoursSnapshot = { hourSelf: zero, requireCourseHour: zero, hourTrain: zero, requireClassHour: zero }

export function clip(value: string, width: number): string {
  return Array.from(value).slice(0, Math.max(0, width)).join("")
}

export interface ViewOptions {
  qrAscii?: (png: Uint8Array, maxWidth: number, invert: boolean) => string
}

function wideAreas(rect: Rect) {
  const [, body, footer] = [
    { ...rect, rows: 4 },
    { ...rect, y: rect.y + 4, rows: Math.max(0, rect.rows - 5) },
    { ...rect, y: rect.y + rect.rows - 1, rows: 1 },
  ]
  const side = { ...body, columns: 24 }
  const main = { ...body, x: body.x + 25, columns: Math.max(0, body.columns - 54) }
  const context = { ...body, x: main.x + main.columns + 1, columns: 28 }
  return { side, main, context, footer }
}

export function viewModel(state: AppState, rect: Rect, options?: ViewOptions): DrawOp[] {
  const ops: DrawOp[] = []
  const { columns, rows } = rect
  const add = (area: DrawArea, y: number, value: string, style: StyleKey = "normal") => {
    const text = clip(value, area.columns)
    if (text) ops.push({ x: area.x, y: area.y + y, text, style })
  }
  const at = (x: number, y: number, value: string, style: StyleKey = "normal") =>
    add({ x, y, columns: Math.max(0, columns - x) }, 0, value, style)

  const counts = countsOf(state.allRows)
  const quota = state.quota ?? { cap: 0, used: 0 }
  const status = hoursText(state.hours ?? EMPTY_HOURS, quota, state.dryRun, counts)
  const mode = layoutFor(rect)

  if (rows < 14) {
    at(0, 0, `自学 ${Number(state.hours?.hourSelf ?? 0).toFixed(1)}/${state.hours?.requireCourseHour ?? 0} 待办 ${counts.undone}${state.dryRun ? " DRY" : ""}`, "title")
  } else {
    at(0, 0, `自学 ${Number(state.hours?.hourSelf ?? 0).toFixed(1)}/${state.hours?.requireCourseHour ?? 0}  面授 ${state.hours?.hourTrain ?? 0}/${state.hours?.requireClassHour ?? 0}${state.dryRun ? "  DRY-RUN" : ""}`, "title")
    at(0, 1, status)
    at(0, 2, "1全部 2必修 3今日 /筛选", "muted")
  }
  const lastLog = state.logs.at(-1)
  if (lastLog && state.overlay.kind !== "qr") at(0, 3, clip(lastLog, columns - 1), "muted")

  if (state.input.visible) {
    const label = state.input.mode === "hours" ? "学时" : state.input.mode === "filter" ? "筛选" : state.input.mode === "user" ? "账号" : "密码"
    const shown = state.input.secret ? "•".repeat(state.input.value.length) : state.input.value
    at(2, 3, `${label}: ${shown}`, "warn")
    return ops
  }

  if (state.overlay.kind === "qr") {
    const qr = state.overlay
    at(2, 3, `二维码 ${qr.channel === "app" ? "APP" : "微信"} ${qr.invert ? "反色" : "正色"}`, "accent")
    at(2, 4, qr.note, "warn")
    const png = qr.pngs[qr.channel]
    const renderQr = options?.qrAscii
    if (png && png.length && renderQr) {
      const lines = renderQr(png, Math.max(8, columns - 4), qr.invert).split("\n")
      const available = Math.max(0, rows - 6)
      const qrLog = state.logs.at(-1) ?? ""
      if (qrLog.includes("二维码图片") || qrLog.includes("图片文件")) at(2, 5, clip(qrLog, columns - 4), "warn")
      else if (lines.length > available) at(2, 5, "码过高，按 o 看 PNG", "warn")
      lines.slice(0, available).forEach((value, i) => at(2, 6 + i, value))
    }
    return ops
  }

  if (state.overlay.kind === "menu") {
    at(2, 3, "菜单", "accent")
    MENU_ITEMS.forEach((item, i) => {
      if (rows < 14) {
        at(2 + (i % 2) * 15, 3 + Math.floor(i / 2), `${item.digit} ${item.label}`)
      } else {
        at(2, 4 + i, `${item.digit} ${item.label}`)
      }
    })
    at(0, rows - 1, "数字选择  Esc/m 返回", "muted")
    return ops
  }

  if (state.overlay.kind === "sections") {
    at(2, 3, "小节", "title")
    const entry = state.overlay.stack.at(-1)
    if (entry) {
      at(2, 4, entry.row.name, "selected")
      entry.data.sections.slice(0, Math.max(0, rows - 7)).forEach((section, i) => {
        const done = section.finish === 2 || section.finish === 4
        at(2, 6 + i, `${done ? "✓" : " "} ${i + 1}. ${clip(section.name, columns - 8)}`, done ? "muted" : "normal")
      })
    }
    at(0, rows - 1, "Esc/q 返回", "muted")
    return ops
  }

  const shown = sortRows(filterRows(visibleRows(state.allRows, state.showDone), state.filterKey), state.sortMode)

  if (mode === "wide") {
    const { side, main, context, footer } = wideAreas(rect)

    add(side, 0, "统计 / 筛选", "title")
    add(side, 1, `全部 ${counts.all}`, "muted")
    add(side, 2, `必修 ${counts.required}`, "muted")
    add(side, 3, `今日 ${counts.today}`, "muted")
    add(side, 4, `待办 ${counts.undone}`, "muted")
    add(side, 5, state.filterKey ? `筛选 ${state.filterKey}` : "筛选 全部", state.filterKey ? "warn" : "muted")

    const maxRows = Math.max(0, main.rows - 2)
    shown.slice(0, maxRows).forEach((row, i) => {
      const mark = row.bid === state.selectedBid ? ">" : " "
      const style = row.bid === state.selectedBid ? "selected" : "normal"
      add(main, i, `${mark} ${clip(row.state, 6)} ${clip(row.name, Math.max(8, main.columns - 14))} ${clip(row.required, 4)}`, style)
    })

    const selected = shown.find((row) => row.bid === state.selectedBid) ?? shown[0] ?? null
    add(context, 0, "上下文", "title")
    if (selected) {
      add(context, 1, selected.name, "selected")
      add(context, 2, `${selected.state} · ${selected.required}`, "muted")
      state.logs.slice(-5).forEach((entry, i) => add(context, 4 + i, entry, "muted"))
    } else {
      add(context, 1, "无选中", "warn")
    }
    add(footer, 0, "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q", "muted")
  } else {
    const top = 4
    const bottom = Math.max(top + 1, rows - 2)
    const maxRows = bottom - top
    shown.slice(0, maxRows).forEach((row, i) => {
      const mark = row.bid === state.selectedBid ? ">" : " "
      const style = row.bid === state.selectedBid ? "selected" : "normal"
      at(0, top + i, `${mark} ${clip(row.state, 6)}  ${clip(row.name, Math.max(8, columns - 12))}  ${clip(row.required, 4)}`, style)
    })
    at(0, rows - 1, mode === "phone" ? "r刷 s学 a全 h时 /搜 m菜单 q退" : "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q", "muted")
  }

  if (state.overlay.kind === "confirm") {
    at(2, 3, "确认完成全部？ Enter 确认 / Esc 取消", "warn")
  } else if (state.overlay.kind === "logs") {
    at(2, 3, "学习记录", "title")
    state.overlay.lines.slice(0, Math.max(0, rows - 6)).forEach((entry, i) => at(2, 4 + i, clip(entry, columns - 4), "muted"))
  } else if (state.exitCode !== null) {
    at(2, 3, "已退出", "error")
  }

  return ops
}
