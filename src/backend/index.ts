import type { CourseLog, StudyGateway, TaskRow } from "./types.ts"
import { createAuth, resolveUser, addAccount, type AuthFS, type Token } from "./auth.ts"
import { fetchHours, recordHours, todayUsed } from "./hours.ts"
import { fetchAllViewItems } from "./tasks.ts"
import { fetchSections } from "./sections.ts"
import { fetchLogs } from "./logs.ts"
import { runCourse, runTodo, runHours, type LearningDeps } from "./learning.ts"
import { qrLoginBoth } from "./qr.ts"

export { bearerHeader, parseHours, parseTasks, parseSections, parseLogs, parseTaskList } from "./parse.ts"
export { qrAscii, qrFits, pngToAscii } from "./qr.ts"
export { resultLine } from "./result.ts"
export { encField, decryptField } from "./crypto.ts"
export { QuotaExhausted, runCourse, runTodo, runHours, runCourseStagnant } from "./learning.ts"

export interface GatewayDeps {
  fetchImpl: typeof fetch
  fs: AuthFS
  env: Record<string, string | undefined>
  now: () => number
  user: string
}

function learningDeps(deps: GatewayDeps, token: () => string, refresh: () => Promise<string>, opts?: { mode?: "auto" | "audio" | "video"; dryRun?: boolean }): LearningDeps {
  return {
    fetchImpl: deps.fetchImpl, token, refresh,
    log: () => {},
    mode: opts?.mode ?? "auto",
    dryRun: opts?.dryRun ?? false,
    now: deps.now,
  }
}

export function createStudyGateway(deps: GatewayDeps): StudyGateway {
  const auth = createAuth(deps)
  let user = deps.user
  let token = auth.loadToken(user)?.access_token ?? ""

  const currentToken = () => token
  const refresh = async (): Promise<string> => {
    const username = deps.env.MOOC_USER ?? deps.env.MOOC_LOGIN
    const password = deps.env.MOOC_PWD ?? deps.env.MOOC_PASS
    if (!username || !password) throw new Error("缺少平台账密")
    const next: Token = await auth.appLogin(username, password)
    token = next.access_token
    return token
  }
  const http = { fetchImpl: deps.fetchImpl, token: currentToken, refresh }

  return {
    async hoursSelf() {
      const hours = await fetchHours(http)
      recordHours(deps.fs, hours.hourSelf, deps.now())
      return hours
    },
    async allViewItems() { return fetchAllViewItems(http) },
    async sections(courseId) { return fetchSections(http, courseId) },
    async runCourse(courseId, opts) { return runCourse(learningDeps(deps, currentToken, refresh, opts), courseId) },
    async runTodo(opts) {
      const rows = await fetchAllViewItems(http)
      const courses = rows.filter((row) => row.runnable).map((row) => row.bid)
      return runTodo(learningDeps(deps, currentToken, refresh, opts), courses)
    },
    async runHours(target, opts) {
      const rows: TaskRow[] = await fetchAllViewItems(http)
      return runHours(learningDeps(deps, currentToken, refresh, opts), target, rows as Array<{ bid: string; hours: number }>)
    },
    async courseLogs(businessType, days) {
      const [a, b] = await Promise.all([fetchLogs(http, 0, days), fetchLogs(http, 2, days)])
      return [...a, ...b] as CourseLog[]
    },
    todayCapacity() { return { cap: 8, used: todayUsed(deps.fs, undefined, deps.now()), profile: { label: "工作档" } } },
    todayUsed(hourSelf) { return todayUsed(deps.fs, hourSelf, deps.now()) },
    async resolveUser(arg) { return resolveUser(deps.fs, deps.env, arg) ?? "" },
    async setUser(name) { user = name; token = auth.loadToken(user)?.access_token ?? "" },
    async addAccount(username, password) { return addAccount(deps.fs, username, password) },
    async qrLoginBoth(opts) { return qrLoginBoth({ ...http, onQr: opts.onQr }) },
  }
}

export function createHttpGateway(deps: { fetchImpl: typeof fetch; token: () => string; refresh?: () => Promise<string> }): StudyGateway {
  let token = deps.token()
  const current = () => token
  const refresh = deps.refresh ? async () => { token = await deps.refresh!(); return token } : undefined
  const http = { fetchImpl: deps.fetchImpl, token: current, refresh }
  return {
    async hoursSelf() { return fetchHours(http) },
    async allViewItems() { return fetchAllViewItems(http) },
    async sections(courseId) { return fetchSections(http, courseId) },
    async runCourse() { return { ok: true, rounds: 0, submitted: 0 } },
    async runTodo() { return { ok: 0, total: 0 } },
    async runHours() {},
    async courseLogs() { return [] },
    todayCapacity() { return { cap: 8, used: 0, profile: { label: "工作档" } } },
    todayUsed() { return 0 },
    async resolveUser(arg) { return resolveUser(null as any, {}, arg) ?? "" },
    async setUser() {},
    async addAccount(username) { return username },
    async qrLoginBoth() { return { user: "qr-user", kind: "app" } },
  }
}

