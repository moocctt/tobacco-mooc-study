import { type Frame, split, text } from "tui"
import type { AppState } from "./state.ts"
import type { Hours, HoursSnapshot } from "../backend/types.ts"
import { countsOf, hoursText, layoutFor, sortRows, visibleRows } from "./selectors.ts"
import { MENU_ITEMS } from "./menu.ts"
import { qrAscii } from "../backend/qr.ts"

function clip(value: string, width: number): string {
  return Array.from(value).slice(0, Math.max(0, width)).join("")
}

const zero = 0 as Hours
const EMPTY_HOURS: HoursSnapshot = { hourSelf: zero, requireCourseHour: zero, hourTrain: zero, requireClassHour: zero }

function line(frame: Frame, y: number, value: string, x = 0): void {
  text(frame, x, y, clip(value, frame.rect.columns - x))
}

export function view(state: AppState): (frame: Frame) => void {
  return (frame) => {
    const { columns, rows } = frame.rect
    const counts = countsOf(state.allRows)
    const quota = { cap: 8, used: 3 }
    const status = hoursText(state.hours ?? EMPTY_HOURS, quota, state.dryRun, counts)
    const mode = layoutFor(frame.rect)

    if (rows < 14) {
      line(frame, 0, `自学 ${Number(state.hours?.hourSelf ?? 0).toFixed(1)}/${state.hours?.requireCourseHour ?? 0} 待办 ${counts.undone}${state.dryRun ? " DRY" : ""}`)
    } else {
      line(frame, 0, `自学 ${Number(state.hours?.hourSelf ?? 0).toFixed(1)}/${state.hours?.requireCourseHour ?? 0}  面授 ${state.hours?.hourTrain ?? 0}/${state.hours?.requireClassHour ?? 0}${state.dryRun ? "  DRY-RUN" : ""}`)
      line(frame, 1, status)
      line(frame, 2, "1全部 2必修 3今日 /筛选")
    }
    const lastLog = state.logs.at(-1)
    if (lastLog) line(frame, 3, lastLog.slice(0, Math.max(0, columns - 1)))

    if (state.input.visible) {
      const label = state.input.mode === "hours" ? "学时" : state.input.mode === "filter" ? "筛选" : state.input.mode === "user" ? "账号" : "密码"
      const shown = state.input.secret ? "•".repeat(state.input.value.length) : state.input.value
      text(frame, 2, 3, `${label}: ${shown}`)
      return
    }

    if (state.overlay.kind === "qr") {
      const qr = state.overlay
      text(frame, 2, 3, `二维码 ${qr.channel === "app" ? "APP" : "微信"} ${qr.invert ? "反色" : "正色"}`)
      text(frame, 2, 4, qr.note)
      const png = qr.pngs[qr.channel]
      if (png && png.length) {
        const lines = qrAscii(png, Math.max(8, columns - 4), qr.invert).split("\n")
        const available = Math.max(0, rows - 6)
        if (lines.length > available) text(frame, 2, 5, "码过高，按 o 看 PNG")
        lines.slice(0, available).forEach((value, i) => text(frame, 2, 6 + i, value))
      }
      return
    }

    if (state.overlay.kind === "menu") {
      text(frame, 2, 3, "菜单")
      MENU_ITEMS.forEach((item, i) => {
        if (rows < 14) {
          text(frame, 2 + (i % 2) * 15, 3 + Math.floor(i / 2), `${item.digit} ${item.label}`)
        } else {
          text(frame, 2, 4 + i, `${item.digit} ${item.label}`)
        }
      })
      line(frame, rows - 1, "数字选择  Esc/m 返回")
      return
    }

    const shown = sortRows(visibleRows(state.allRows, state.showDone), state.sortMode)
    if (state.filterKey) {
      const filtered = shown.filter((row) => JSON.stringify(row).includes(state.filterKey))
      shown.length = 0
      shown.push(...filtered)
    }

    if (mode === "wide") {
      const [, body, footer] = split(frame.rect, "rows", [4, -1, 1])
      const [side, main, context] = split(body, "columns", [24, -1, 28], 1)
      const rectLine = (rect: { x: number; y: number; columns: number }, y: number, value: string) =>
        text(frame, rect.x, rect.y + y, clip(value, rect.columns))

      rectLine(side, 0, "统计 / 筛选")
      rectLine(side, 1, `全部 ${counts.all}`)
      rectLine(side, 2, `必修 ${counts.required}`)
      rectLine(side, 3, `今日 ${counts.today}`)
      rectLine(side, 4, `待办 ${counts.undone}`)
      rectLine(side, 5, state.filterKey ? `筛选 ${state.filterKey}` : "筛选 全部")

      const maxRows = Math.max(0, main.rows - 2)
      shown.slice(0, maxRows).forEach((row, i) => {
        const mark = row.bid === state.selectedBid ? ">" : " "
        rectLine(main, i, `${mark} ${clip(row.state, 6)} ${clip(row.name, Math.max(8, main.columns - 14))} ${clip(row.required, 4)}`)
      })

      const selected = shown.find((row) => row.bid === state.selectedBid) ?? shown[0] ?? null
      rectLine(context, 0, "上下文")
      if (selected) {
        rectLine(context, 1, selected.name)
        rectLine(context, 2, `${selected.state} · ${selected.required}`)
        state.logs.slice(-5).forEach((entry, i) => rectLine(context, 4 + i, entry))
      } else {
        rectLine(context, 1, "无选中")
      }
      rectLine(footer, 0, "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q")
    } else {
      const top = 4
      const bottom = Math.max(top + 1, rows - 2)
      const maxRows = bottom - top
      shown.slice(0, maxRows).forEach((row, i) => {
        const mark = row.bid === state.selectedBid ? ">" : " "
        line(frame, top + i, `${mark} ${clip(row.state, 6)}  ${clip(row.name, Math.max(8, columns - 12))}  ${clip(row.required, 4)}`)
      })
      line(frame, rows - 1, mode === "phone" ? "r刷 s学 a全 h时 /搜 m菜单 q退" : "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q")
    }

    if (state.overlay.kind === "confirm") {
      text(frame, 2, 3, "确认完成全部？ Enter 确认 / Esc 取消")
    } else if (state.overlay.kind === "logs") {
      text(frame, 2, 3, "学习记录")
      state.overlay.lines.slice(0, Math.max(0, rows - 6)).forEach((l, i) => text(frame, 2, 4 + i, clip(l, columns - 4)))
    } else if (state.exitCode !== null) {
      text(frame, 2, 3, "已退出")
    }
  }
}
