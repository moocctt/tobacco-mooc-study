import type { AppOptions, Key } from "tui"
import type { Mode, StudyGateway } from "../backend/types.ts"
import { createController, type ControllerOptions } from "./controller.ts"
import { view } from "./view.ts"

export interface CreateAppOptions extends ControllerOptions {
  mode?: Mode
  columns?: number
  rows?: number
}

export interface CreatedApp extends AppOptions {
  state: ReturnType<typeof createController>["state"]
  ready: Promise<void>
  columns?: number
  rows?: number
  action?: (action: string, key?: Key) => Promise<void> | void
  attach: ReturnType<typeof createController>["attach"]
}

export function createApp(options: CreateAppOptions): CreatedApp {
  const controller = createController(options)
  controller.view = view(controller.state)
  return controller as CreatedApp
}
