import { randomUUID } from "node:crypto"
import { apiFetch, type HttpDeps } from "./http.ts"
import type { FinishStatus } from "./types.ts"
import { encField } from "./crypto.ts"

export class QuotaExhausted extends Error {
  constructor() { super("quota exhausted") }
}

export interface LearningSection { sectionId: string; type?: number; finish?: FinishStatus }

export interface LearningDeps extends HttpDeps {
  log?: (line: string) => void
  dryRun?: boolean
  now?: () => number
  sections?: (courseId: string) => Promise<{ library: boolean; sections: LearningSection[] }>
}

const MAX_STEP = 90

function say(deps: LearningDeps, line: string): void {
  if (deps.log) deps.log(line)
}

async function startRound(deps: LearningDeps, sectionId: string, step: number, clientType: number): Promise<{ logId: string | null; remaining: number }> {
  const now = deps.now ? deps.now() : Date.now()
  const createTime = now - (step + 60) * 1000
  const res = await apiFetch(deps, `/api/v1/course-study/course-front/start-progress/${encodeURIComponent(sectionId)}?clientType=${clientType}&createTime=${createTime}`)
  const body = await res.json() as { id?: string; remainingTime?: number | string }
  return { logId: body.id ? String(body.id) : null, remaining: Number(body.remainingTime ?? 0) }
}

function buildReportData(library: boolean, type: number, logId: string, step: number, final: boolean, singleMark: string | null): URLSearchParams {
  if (!library) {
    return type === 5 || type === 6
      ? new URLSearchParams({ encrypt: "false", logId, studyTime: String(step), lessonLocation: String(step), resourceTotalTime: String(step), flush: final ? "true" : "false" })
      : new URLSearchParams({ encrypt: "false", logId, lessonLocation: "999" })
  }
  // 课程库：全字段 AES-128-ECB，无 encrypt/flush；organizationId 恒 1；singleMark 课程内复用。
  const data = new URLSearchParams()
  data.set("logId", encField(logId))
  if (type === 5 || type === 6) {
    data.set("studyTime", encField(String(step)))
    data.set("lessonLocation", encField(String(step)))
    data.set("resourceTotalTime", encField(String(step)))
  } else {
    data.set("lessonLocation", encField("999"))
  }
  data.set("organizationId", encField("1"))
  if (singleMark) data.set("singleMark", encField(singleMark))
  return data
}

async function report(deps: LearningDeps, courseId: string, sectionId: string, logId: string, step: number, final: boolean, type: number, library: boolean, singleMark: string | null): Promise<void> {
  if (deps.dryRun) return
  const path = type === 5 || type === 6 ? "video-progress" : "doc-progress"
  await apiFetch(deps, `/api/v1/course-study/course-front/${path}`, {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: buildReportData(library, type, logId, step, final, singleMark).toString(),
  })
  await apiFetch(deps, "/api/v1/course-study/course-front/course-progress-update", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ encrypt: "false", courseId, resourceIds: sectionId }).toString(),
  })
}

async function runSection(deps: LearningDeps, courseId: string, sectionId: string, type: number, library: boolean, singleMark: string | null): Promise<{ rounds: number; submitted: number }> {
  let submitted = 0
  let rounds = 0
  let previous = Number.POSITIVE_INFINITY
  let stagnant = 0
  const clientType = library ? 0 : 1
  for (;;) {
    const { logId, remaining } = await startRound(deps, sectionId, MAX_STEP, clientType)
    if (remaining <= 0 || logId === null) break
    if (remaining >= previous) stagnant += 1
    else stagnant = 0
    if (stagnant >= 2) throw new QuotaExhausted()
    previous = remaining
    const step = Math.min(MAX_STEP, remaining)
    const final = remaining - step <= 0
    say(deps, `report ${step}s${final ? " flush" : ""}`)
    await report(deps, courseId, sectionId, logId, step, final, type, library, singleMark)
    submitted += step
    rounds += 1
  }
  return { rounds, submitted }
}

export async function runCourse(deps: LearningDeps, courseId: string, type = 6): Promise<{ ok: boolean; rounds: number; submitted: number }> {
  const opened = deps.sections
    ? await deps.sections(courseId)
    : { library: false, sections: [{ sectionId: courseId, type }] }
  const library = opened.library
  const singleMark = library ? randomUUID() : null
  let rounds = 0
  let submitted = 0
  for (const section of opened.sections) {
    if (section.finish === 2 || section.finish === 4) continue
    const result = await runSection(deps, courseId, section.sectionId, section.type ?? type, library, singleMark)
    rounds += result.rounds
    submitted += result.submitted
  }
  return { ok: true, rounds, submitted }
}

export async function runTodo(deps: LearningDeps, courses: string[]): Promise<{ ok: number; total: number; failed: number }> {
  let ok = 0
  const failures: string[] = []
  for (const course of courses) {
    try {
      await runCourse(deps, course)
      ok += 1 // runCourse 正常返回即视为已处理；真出问题会抛错进下面的 catch
    } catch (error) {
      // 配额耗尽只能中止整批（后面的课也没配额）；其余错误逐门记下继续，不静默吞掉
      if (error instanceof QuotaExhausted) throw error
      failures.push(course)
      deps.log?.(`课程 ${course.slice(0, 8)} 失败：${error instanceof Error ? error.message : String(error)}`)
    }
  }
  return { ok, total: courses.length, failed: failures.length }
}

export async function runHours(deps: LearningDeps, target: string, courses: Array<{ bid: string; hours: number }>): Promise<Array<{ bid: string }>> {
  const wanted = target === "auto" ? Number.POSITIVE_INFINITY : Number(target)
  const selected: Array<{ bid: string }> = []
  let total = 0
  for (const course of courses) {
    if (total >= wanted) break
    selected.push({ bid: course.bid })
    total += course.hours
  }
  return selected
}

export async function runCourseStagnant(): Promise<never> {
  throw new QuotaExhausted()
}
