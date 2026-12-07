import type { AppOptions, Key } from "tui"
import type { Mode, StudyGateway } from "../backend/types.ts"
import { MENU_ITEMS } from "./menu.ts"
import { createInitialState, log, type AppState } from "./state.ts"
import { view } from "./view.ts"
import { handleKey } from "./keys.ts"
import type { MenuItem } from "./menu.ts"

export interface CreateAppOptions {
  gateway: StudyGateway
  mode?: Mode
  dryRun?: boolean
  columns?: number
  rows?: number
}

export interface CreatedApp extends AppOptions {
  state: AppState
  columns?: number
  rows?: number
  action?: (action: string, key?: Key) => Promise<void> | void
  attach: (app: { resize: (columns: number, rows: number) => void }) => void
}

export function createApp(options: CreateAppOptions): CreatedApp {
  const state = createInitialState(options.mode ?? "auto", options.dryRun ?? false)
  state.menu = MENU_ITEMS as MenuItem[]

  let ready: Promise<void> = Promise.resolve()
  let redraw: () => void = () => {}

  const refresh = async () => {
    const generation = ++state.generations.refresh
    log(state, options.dryRun ? "模式 auto · DRY-RUN" : `模式 ${state.mode}`)
    const [hours, rows] = await Promise.all([
      options.gateway.hoursSelf(),
      options.gateway.allViewItems(),
    ])
    if (generation !== state.generations.refresh) return
    state.hours = hours
    state.allRows = rows
    state.selectedBid = state.selectedBid ?? rows[0]?.bid ?? null
    redraw()
  }

  const defaultAction = (action: string, _key?: Key) => {
    switch (action) {
      case "dryrun":
        state.dryRun = !state.dryRun
        state.overlay = { kind: "none" }
        log(state, state.dryRun ? "DRY-RUN 已开启" : "DRY-RUN 已关闭")
        return
      case "sort":
        state.sortMode = (state.sortMode + 1) % 5
        state.overlay = { kind: "none" }
        return
      case "toggleDone":
        state.showDone = !state.showDone
        state.overlay = { kind: "none" }
        return
      case "close":
        state.overlay = { kind: "none" }
        return
      default:
        if (action.startsWith("submit:")) {
          state.input.visible = false
          state.input.value = ""
        }
    }
  }

  const app: CreatedApp = {
    state,
    ready,
    attach: (app) => { redraw = () => app.resize(options.columns ?? 80, options.rows ?? 24) },
    columns: options.columns,
    rows: options.rows,
    view: view(state),
    keys: (key) => handleKey(key, {
      state,
      onRefresh: refresh,
      onAction: (action, k) => app.action?.(action, k) ?? defaultAction(action, k),
    }),
  }

  ready = refresh()
  app.ready = ready
  return app
}
