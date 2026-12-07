import type { Key } from "tui"
import type { StudyGateway } from "../backend/types.ts"
import { sortRows, visibleRows } from "./selectors.ts"
import type { AppState } from "./state.ts"
import { log } from "./state.ts"

export interface ActionDeps {
  state: AppState
  gateway: StudyGateway
  redraw: () => void
  exit?: (code?: number) => void
}

function selectedVisibleRow(state: AppState) {
  const rows = sortRows(visibleRows(state.allRows, state.showDone), state.sortMode)
  return rows.find((row) => row.bid === state.selectedBid) ?? rows[0] ?? null
}

export function moveSelection(state: AppState, delta: number): void {
  const rows = sortRows(visibleRows(state.allRows, state.showDone), state.sortMode)
  if (!rows.length) return
  const index = rows.findIndex((row) => row.bid === state.selectedBid)
  const next = Math.min(rows.length - 1, Math.max(0, (index < 0 ? 0 : index) + delta))
  state.selectedBid = rows[next].bid
}

export async function runAction(deps: ActionDeps, action: string, key?: Key): Promise<void> {
  const { state, gateway, redraw, exit } = deps

  switch (action) {
    case "d":
    case "dryrun":
      state.dryRun = !state.dryRun
      state.overlay = { kind: "none" }
      log(state, state.dryRun ? "DRY-RUN 已开启" : "DRY-RUN 已关闭")
      break
    case "o":
    case "sort":
      state.sortMode = (state.sortMode + 1) % 5
      log(state, `排序 ${state.sortMode}`)
      state.overlay = { kind: "none" }
      break
    case "x":
    case "toggleDone":
      state.showDone = !state.showDone
      state.overlay = { kind: "none" }
      break
    case "close":
      state.overlay = { kind: "none" }
      break
    case "up":
    case "k":
      moveSelection(state, -1)
      break
    case "down":
    case "j":
      moveSelection(state, 1)
      break
    case "study":
    case "s": {
      const row = selectedVisibleRow(state)
      if (!row) break
      if (!row.runnable) {
        log(state, "需要真实操作：考试/问卷等请本人完成")
        break
      }
      state.activity = { kind: "op", label: `学习 ${row.name}` }
      log(state, `开始学习 ${row.name}`)
      await gateway.runCourse(row.bid, { mode: state.mode, dryRun: state.dryRun })
      state.activity = { kind: "idle" }
      log(state, `完成 ${row.name}`)
      break
    }
    case "studyAll":
    case "a":
      state.overlay = { kind: "confirm", message: "确认完成全部？", intent: "study-all" }
      break
    case "confirm-yes":
      state.overlay = { kind: "none" }
      state.activity = { kind: "op", label: "完成全部" }
      await gateway.runTodo({ mode: state.mode, dryRun: state.dryRun })
      state.activity = { kind: "idle" }
      log(state, "全部任务已处理")
      break
    case "confirm-no":
      state.overlay = { kind: "none" }
      log(state, "已取消")
      break
    case "hours":
    case "h":
      state.overlay = { kind: "none" }
      state.input = { visible: true, mode: "hours", value: "", step: 0, username: "", secret: false }
      break
    case "filter":
    case "/":
      state.overlay = { kind: "none" }
      state.input = { visible: true, mode: "filter", value: "", step: 0, username: "", secret: false }
      break
    case "user":
    case "u":
      state.overlay = { kind: "none" }
      state.input = { visible: true, mode: "user", value: "", step: 0, username: "", secret: false }
      break
    case "addAccount":
    case "n":
      state.overlay = { kind: "none" }
      state.input = { visible: true, mode: "add", value: "", step: 0, username: "", secret: false }
      break
    case "submit:hours": {
      const target = state.input.value || "auto"
      state.input.visible = false
      log(state, `补学时 ${target}`)
      await gateway.runHours(target, { mode: state.mode, dryRun: state.dryRun })
      break
    }
    case "submit:filter":
      state.filterKey = state.input.value
      state.input.visible = false
      log(state, `筛选 ${state.filterKey || "全部"}`)
      break
    case "submit:user": {
      const generation = ++state.accountGeneration
      const requested = state.input.value
      state.input.visible = false
      const name = await gateway.resolveUser(requested)
      if (generation !== state.accountGeneration) break
      await gateway.setUser(name)
      if (generation !== state.accountGeneration) break
      state.account = { key: name, displayName: name, source: "password" }
      log(state, `已切换账号 ${name}`)
      break
    }
    case "submit:add": {
      const input = state.input
      if (input.step === 0) {
        input.username = input.value
        input.value = ""
        input.step = 1
        input.secret = true
        break
      }
      input.visible = false
      await gateway.addAccount(input.username, input.value)
      log(state, `已添加账号 ${input.username}`)
      break
    }
    case "enter": {
      if (state.overlay.kind === "confirm") {
        await runAction(deps, "confirm-yes", key)
      } else {
        const row = selectedVisibleRow(state)
        if (row) {
          const data = await gateway.sections(row.bid)
          state.overlay = { kind: "sections", stack: [{ row, data }] }
          log(state, `小节 ${data.sections.length}`)
        }
      }
      break
    }
    case "escape": {
      const active = state.activity
      if (active.kind === "qr") active.controller?.abort()
      state.accountGeneration += 1
      state.overlay = { kind: "none" }
      state.input.visible = false
      state.activity = { kind: "idle" }
      log(state, "已取消")
      break
    }
    case "q":
      state.exitCode = 0
      exit?.(0)
      break
    case "logs": {
      const rows = [
        ...await gateway.courseLogs(0, 7),
        ...await gateway.courseLogs(2, 7),
      ]
      state.overlay = { kind: "logs", lines: rows.map((r) => `${r.name} ${r.finishStatus}`) }
      log(state, `学习记录 ${rows.length}`)
      break
    }
    case "today": {
      const quota = gateway.todayCapacity()
      const used = gateway.todayUsed(state.hours?.hourSelf)
      const need = state.hours ? Math.max(0, state.hours.requireCourseHour - state.hours.hourSelf) : 0
      const left = Math.max(0, Math.min(quota.cap - used, need))
      log(state, left > 0 ? `今日额度 ${left.toFixed(1)}h` : "今天不用再学")
      break
    }
    case "Q":
    case "qrLogin": {
      const generation = ++state.accountGeneration
      const controller = new AbortController()
      state.overlay = { kind: "qr", pngs: {}, paths: {}, note: "等待扫码…", invert: false, channel: "app", cycle: 1 }
      state.activity = { kind: "qr", controller }
      const result = await gateway.qrLoginBoth({ signal: controller.signal })
      if (generation !== state.accountGeneration || controller.signal.aborted) break
      state.account = { key: result.user, displayName: result.user, source: result.kind === "app" ? "qr-app" : "qr-wechat" }
      state.overlay = { kind: "none" }
      state.activity = { kind: "idle" }
      log(state, `扫码登录成功 ${result.user}`)
      break
    }
    default:
      break
  }
  redraw()
}
