import { apiFetch, type HttpDeps } from "./http.ts"
import type { FinishStatus } from "./types.ts"

export class QuotaExhausted extends Error {
  constructor() { super("quota exhausted") }
}

export interface LearningDeps extends HttpDeps {
  log?: (line: string) => void
  dryRun?: boolean
  now?: () => number
  sections?: (courseId: string) => Promise<Array<{ sectionId: string; type?: number; finish?: FinishStatus }>>
}

const MAX_STEP = 90

function say(deps: LearningDeps, line: string): void {
  if (deps.log) deps.log(line)
}

async function startRound(deps: LearningDeps, sectionId: string, step: number): Promise<{ logId: string | null; remaining: number }> {
  const now = deps.now ? deps.now() : Date.now()
  const createTime = now - (step + 60) * 1000
  const res = await apiFetch(deps, `/api/v1/course-study/course-front/start-progress/${encodeURIComponent(sectionId)}?clientType=1&createTime=${createTime}`)
  const body = await res.json() as { id?: string; remainingTime?: number | string }
  return { logId: body.id ? String(body.id) : null, remaining: Number(body.remainingTime ?? 0) }
}

async function report(deps: LearningDeps, courseId: string, sectionId: string, logId: string, step: number, final: boolean, type: number): Promise<void> {
  if (deps.dryRun) return
  const path = type === 5 || type === 6 ? "video-progress" : "doc-progress"
  const data = type === 5 || type === 6
    ? new URLSearchParams({ encrypt: "false", logId, studyTime: String(step), lessonLocation: String(step), resourceTotalTime: String(step), flush: final ? "true" : "false" })
    : new URLSearchParams({ encrypt: "false", logId, lessonLocation: "999" })
  await apiFetch(deps, `/api/v1/course-study/course-front/${path}`, {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: data.toString(),
  })
  await apiFetch(deps, "/api/v1/course-study/course-front/course-progress-update", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ encrypt: "false", courseId, resourceIds: sectionId }).toString(),
  })
}

async function runSection(deps: LearningDeps, courseId: string, sectionId: string, type: number): Promise<{ rounds: number; submitted: number }> {
  let submitted = 0
  let rounds = 0
  let previous = Number.POSITIVE_INFINITY
  let stagnant = 0
  for (;;) {
    const { logId, remaining } = await startRound(deps, sectionId, MAX_STEP)
    if (remaining <= 0 || logId === null) break
    if (remaining >= previous) stagnant += 1
    else stagnant = 0
    if (stagnant >= 2) throw new QuotaExhausted()
    previous = remaining
    const step = Math.min(MAX_STEP, remaining)
    const final = remaining - step <= 0
    say(deps, `report ${step}s${final ? " flush" : ""}`)
    await report(deps, courseId, sectionId, logId, step, final, type)
    submitted += step
    rounds += 1
  }
  return { rounds, submitted }
}

export async function runCourse(deps: LearningDeps, courseId: string, type = 6): Promise<{ ok: boolean; rounds: number; submitted: number }> {
  const sections = deps.sections
    ? await deps.sections(courseId)
    : [{ sectionId: courseId, type }]
  let rounds = 0
  let submitted = 0
  for (const section of sections) {
    if (section.finish === 2 || section.finish === 4) continue
    const result = await runSection(deps, courseId, section.sectionId, section.type ?? type)
    rounds += result.rounds
    submitted += result.submitted
  }
  return { ok: true, rounds, submitted }
}

export async function runTodo(deps: LearningDeps, courses: string[]): Promise<{ ok: number; total: number }> {
  let ok = 0
  for (const course of courses) {
    try {
      const result = await runCourse(deps, course)
      if (result.ok) ok += 1
    } catch (error) {
      if (error instanceof QuotaExhausted) throw error
    }
  }
  return { ok, total: courses.length }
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
