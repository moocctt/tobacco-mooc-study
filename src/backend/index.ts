import { apiFetch, type HttpDeps } from "./http.ts"
import { parseHours, parseTasks } from "./parse.ts"
import type { StudyGateway } from "./types.ts"
import { runCourseStagnant } from "./learning.ts"
import { createPythonGateway, type BridgeDeps } from "./pythonGateway.ts"

export { bearerHeader, parseHours, parseTasks } from "./parse.ts"
export { qrAscii, qrFits } from "./qr.ts"
export { resultLine } from "./result.ts"

export function createStudyGateway(deps: HttpDeps & BridgeDeps = { token: () => "" }): StudyGateway {
  if (!deps.fetchImpl) return createPythonGateway(deps)
  return createHttpGateway(deps)
}

export function createHttpGateway(deps: HttpDeps): StudyGateway {
  let token = deps.token()
  const current = () => token
  const refresh = deps.refresh ? async () => { token = await deps.refresh!(); return token } : undefined
  const http = { fetchImpl: deps.fetchImpl, token: current, refresh }
  return {
    async hoursSelf() {
      const res = await apiFetch(http, "/api/v1/system/cadre-education/detail-hour-member")
      const data = await res.json()
      return parseHours(data)
    },
    async allViewItems() {
      const res = await apiFetch(http, "/api/v1/human/task?page=1&pageSize=500")
      const data = await res.json()
      return parseTasks(Array.isArray(data?.items) ? data.items : [])
    },
    async sections() { return { sections: [], register: false, versionId: "" } },
    async runCourse() { return { ok: true, rounds: 0, submitted: 0 } },
    runCourseStagnant,
    async runTodo() { return { ok: 0, total: 0 } },
    async runHours() {},
    async courseLogs() { return [] },
    todayCapacity() { return { cap: 8, used: 0, profile: { label: "工作档" } } },
    todayUsed() { return 0 },
    async resolveUser(arg?: string) { return arg || "admin" },
    async setUser() {},
    async addAccount(username: string) { return username },
    async qrLoginBoth() { return { user: "qr-user", kind: "app" as const } },
  }
}
