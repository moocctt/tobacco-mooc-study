import { spawnSync } from "node:child_process"
import { fileURLToPath } from "node:url"
import { dirname, resolve } from "node:path"
import type { RunOptions, StudyGateway } from "./types.ts"

export interface BridgeDeps {
  user?: string
  runner?: (command: string, payload: Record<string, unknown>) => string
}

const here = dirname(fileURLToPath(import.meta.url))
const repoRoot = resolve(here, "../..")

export function createPythonGateway(deps: BridgeDeps = {}): StudyGateway {
  const call = (command: string, payload: Record<string, unknown> = {}) => {
    const input = JSON.stringify({ ...payload, user: deps.user })
    let stdout: string
    if (deps.runner) stdout = deps.runner(command, { ...payload, user: deps.user })
    else {
      const result = spawnSync("python3", [resolve(repoRoot, "scripts/ts_bridge.py"), command], {
        input, encoding: "utf8", cwd: repoRoot,
      })
      if (result.status !== 0) throw new Error(result.stderr || `bridge ${command} failed`)
      stdout = result.stdout
    }
    const parsed = JSON.parse(stdout)
    if (!parsed.ok) throw new Error(parsed.error || `bridge ${command} failed`)
    return parsed.data
  }

  return {
    async hoursSelf() { return call("hours") },
    async allViewItems() { return call("tasks") },
    async sections(courseId) { return call("sections", { courseId }) },
    async runCourse(courseId, opts?: RunOptions) {
      const data = call("run-course", { courseId, mode: opts?.mode, dryRun: opts?.dryRun })
      return { ok: data.done === data.total, rounds: data.total || 0, submitted: data.done || 0 }
    },
    async runTodo(opts?: RunOptions) {
      const data = call("run-todo", { mode: opts?.mode, dryRun: opts?.dryRun })
      return { ok: data.ok ? 1 : 0, total: 1 }
    },
    async runHours(target, opts?: RunOptions) { call("run-hours", { target, mode: opts?.mode, dryRun: opts?.dryRun }) },
    async courseLogs(businessType, days) { return call("logs", { businessType, days }) },
    todayCapacity() { const data = call("quota"); return { cap: data.cap, used: data.used, profile: data.profile } },
    todayUsed() { return call("quota").used },
    async resolveUser(arg) { return call("resolve-user", { value: arg }).user },
    async setUser(user) { call("set-user", { value: user }) },
    async addAccount(username, password) { return call("add-account", { username, password }).path },
    async qrLoginBoth(opts) { return call("qr", { onQr: !!opts.onQr }) },
  }
}
