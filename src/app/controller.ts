import type { AppOptions, Key } from "tui"
import type { Mode, StudyGateway } from "../backend/types.ts"
import { MENU_ITEMS } from "./menu.ts"
import { createInitialState, log, type AppState } from "./state.ts"
import { handleKey } from "./keys.ts"
import type { MenuItem } from "./menu.ts"
import { runAction } from "./actions.ts"

export interface ControllerOptions {
  gateway: StudyGateway
  mode?: Mode
  dryRun?: boolean
  columns?: number
  rows?: number
  writeFile?: (path: string, bytes: Uint8Array) => void
}

export interface Controller {
  state: AppState
  ready: Promise<void>
  columns?: number
  rows?: number
  view?: AppOptions["view"]
  action?: (action: string, key?: Key) => Promise<void> | void
  attach: (app: { resize?: (columns: number, rows: number) => void; redraw?: () => void; exit?: (code?: number) => void }) => void
  keys: (key: Key) => boolean
}

export function createController(options: ControllerOptions): Controller {
  const state = createInitialState(options.mode ?? "auto", options.dryRun ?? false)
  state.menu = MENU_ITEMS as MenuItem[]

  let ready: Promise<void> = Promise.resolve()
  let redraw: (() => void) | undefined
  let exitApp: ((code?: number) => void) | undefined

  const refresh = async () => {
    const generation = ++state.generations.refresh
    log(state, options.dryRun ? "模式 auto · DRY-RUN" : `模式 ${state.mode}`)
    try {
      const [hours, rows] = await Promise.all([
        options.gateway.hoursSelf(),
        options.gateway.allViewItems(),
      ])
      if (generation !== state.generations.refresh) return
      state.hours = hours
      // 额度也按当前学时重算：此前视图里是硬编码常量（cap 8 / used 3），「今日 N h」永远是假的
      state.quota = { cap: options.gateway.todayCapacity().cap, used: options.gateway.todayUsed(hours.hourSelf) }
      state.allRows = rows
      state.selectedBid = state.selectedBid ?? rows[0]?.bid ?? null
    } catch (error) {
      log(state, `刷新失败 ${error instanceof Error ? error.message : String(error)}`)
    } finally {
      redraw?.()
    }
  }

  const controller: Controller = {
    state,
    ready,
    columns: options.columns,
    rows: options.rows,
    attach: (app) => {
      redraw = () => app.resize ? app.resize(options.columns ?? 80, options.rows ?? 24) : app.redraw?.()
      exitApp = app.exit
    },
    keys: (key) => handleKey(key, {
      state,
      onRefresh: refresh,
      onAction: (action, k) => controller.action?.(action, k) ?? runAction({
        state,
        gateway: options.gateway,
        redraw: redraw ?? (() => {}),
        writeFile: options.writeFile,
        exit: exitApp,
      }, action.startsWith("log:") ? "" : action, k).then(() => {
        if (action.startsWith("log:")) log(state, action.slice(4))
      }),
    }),
  }

  ready = refresh()
  controller.ready = ready
  return controller
}
