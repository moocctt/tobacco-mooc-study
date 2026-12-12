import type { CourseId, CourseLog, StudyGateway, TaskRow } from "./types.ts"
import { createAuth, resolveUser, addAccount, credentialsFor, type AuthFS, type Token } from "./auth.ts"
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

function learningDeps(deps: GatewayDeps, http: { fetchImpl: typeof fetch; token: () => string; refresh: () => Promise<string> }, opts?: { mode?: "auto" | "audio" | "video"; dryRun?: boolean }): LearningDeps {
  return {
    fetchImpl: http.fetchImpl, token: http.token, refresh: http.refresh,
    log: () => {},
    dryRun: opts?.dryRun ?? false,
    now: deps.now,
    sections: (courseId) => fetchSections(http, courseId).then((r) => ({ library: r.library, sections: r.sections })),
  }
}

export function createStudyGateway(deps: GatewayDeps): StudyGateway {
  const auth = createAuth(deps)
  let user = deps.user
  let token = auth.loadToken(user)?.access_token ?? ""

  const currentToken = () => token
  const refresh = async (): Promise<string> => {
    const credentials = credentialsFor(deps.fs, deps.env, user)
    if (!credentials) throw new Error("缺少平台账密")
    const next: Token = await auth.appLogin(credentials.username, credentials.password)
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
    async runCourse(courseId, opts) { return runCourse(learningDeps(deps, http, opts), courseId) },
    async runTodo(opts) {
      const rows = await fetchAllViewItems(http)
      const courses = rows.filter((row) => row.runnable).map((row) => row.bid)
      return runTodo(learningDeps(deps, http, opts), courses)
    },
    async runHours(target, opts) {
      const rows: TaskRow[] = await fetchAllViewItems(http)
      const courses = rows.filter((row) => row.runnable).map((row) => ({ bid: row.bid, hours: Number(row.hours) }))
      const selected = await runHours(learningDeps(deps, http, opts), target, courses)
      for (const course of selected) {
        await runCourse(learningDeps(deps, http, opts), course.bid as CourseId)
      }
      return selected
    },
    async courseLogs(businessType, days) {
      // 以前无视 businessType 一次拉两类并合并：调用方按类各调一次（0/2）时同一批记录出现两遍，
      // 上游请求也翻倍。现在按入参取单一类型，合并的事留给调用方。
      return await fetchLogs(http, businessType, days)
    },
    todayCapacity() { return { cap: 8, used: todayUsed(deps.fs, undefined, deps.now()), profile: { label: "工作档" } } },
    todayUsed(hourSelf) { return todayUsed(deps.fs, hourSelf, deps.now()) },
    async resolveUser(arg) { return resolveUser(deps.fs, deps.env, arg) ?? "" },
    async setUser(name) { user = name; token = auth.loadToken(user)?.access_token ?? "" },
    async addAccount(username, password) { return addAccount(deps.fs, username, password) },
    async qrLoginBoth(opts) {
      const result = await qrLoginBoth({ ...http, onQr: opts.onQr, onError: opts.onError, signal: opts.signal, key: deps.env.MOOC_HASH_KEY, poll: opts.poll })
      if (result.token) {
        auth.saveToken(result.user, {
          access_token: result.token,
          token_type: "Bearer",
          login_time: deps.now(),
          token_source: result.kind === "app" ? "qr-app" : "qr-wechat",
        })
        user = result.user
        token = result.token
      }
      return result
    },
  }
}

const noop = () => {}
const emptyFs = { readFile: () => null, writeFile: noop, mkdir: noop }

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
    async runHours() { return [] },
    async courseLogs() { return [] },
    todayCapacity() { return { cap: 8, used: 0, profile: { label: "工作档" } } },
    todayUsed() { return 0 },
    async resolveUser(arg) { return resolveUser(emptyFs, {}, arg) ?? "" },
    async setUser() {},
    async addAccount(username, password) { return addAccount(emptyFs, username, password) },
    async qrLoginBoth() { return { user: "qr-user", kind: "app" } },
  }
}

