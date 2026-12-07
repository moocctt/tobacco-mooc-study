import { type Frame, text } from "tui"
import type { AppState } from "./state.ts"
import { countsOf, hoursText, layoutFor, sortRows, visibleRows } from "./selectors.ts"
import { MENU_ITEMS } from "./menu.ts"

function clip(value: string, width: number): string {
  return width <= 0 ? "" : Array.from(value).slice(0, width).join("")
}

function line(frame: Frame, y: number, value: string, x = 0): void {
  text(frame, x, y, clip(value, frame.rect.columns - x))
}

export function view(state: AppState): (frame: Frame) => void {
  return (frame) => {
    const { columns, rows } = frame.rect
    const counts = countsOf(state.allRows)
    const quota = { cap: 8, used: 3 }
    const status = hoursText(state.hours ?? { hourSelf: 0, requireCourseHour: 0, hourTrain: 0 }, quota, state.dryRun, counts)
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

    const top = 4
    const bottom = Math.max(top + 1, rows - 2)
    const maxRows = bottom - top
    shown.slice(0, maxRows).forEach((row, i) => {
      const mark = row.bid === state.selectedBid ? ">" : " "
      line(frame, top + i, `${mark} ${clip(row.state, 6)}  ${clip(row.name, Math.max(8, columns - 12))}  ${clip(row.required, 4)}`)
    })

    line(frame, rows - 1, mode === "phone" ? "r刷 s学 a全 h时 /搜 m菜单 q退" : "刷新 r  学习 s  全部 a  学时 h  搜索 /  菜单 m  退出 q")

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
