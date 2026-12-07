import { apiFetch, type HttpDeps } from "./http.ts"

export class QuotaExhausted extends Error {
  constructor() { super("quota exhausted") }
}

export interface LearningDeps extends HttpDeps {
  log?: (line: string) => void
  dryRun?: boolean
  now?: () => number
}

const MAX_STEP = 90

function say(deps: LearningDeps, line: string): void {
  if (deps.log) deps.log(line)
}

async function startRound(deps: LearningDeps, sectionId: string, step: number): Promise<number> {
  const now = deps.now ? deps.now() : Date.now()
  const createTime = now - (step + 60) * 1000
  const res = await apiFetch(deps, `/api/v1/course-study/course-front/start-progress/${encodeURIComponent(sectionId)}?clientType=1&createTime=${createTime}`)
  const body = await res.json() as Record<string, any>
  return Number(body.remainingTime ?? 0)
}

async function report(deps: LearningDeps, sectionId: string, step: number, final: boolean, type: number): Promise<void> {
  if (deps.dryRun) return
  const path = type === 5 || type === 6 ? "video-progress" : "doc-progress"
  const data = type === 5 || type === 6
    ? { encrypt: "false", studyTime: step, lessonLocation: step, resourceTotalTime: step, flush: final ? "true" : "false" }
    : { encrypt: "false", lessonLocation: 999 }
  await apiFetch(deps, `/api/v1/course-study/course-front/${path}`, {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams(data as Record<string, string>).toString(),
  })
  await apiFetch(deps, "/api/v1/course-study/course-front/course-progress-update", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ encrypt: "false", courseId: sectionId }).toString(),
  })
}

export async function runCourse(deps: LearningDeps, courseId: string, type = 6): Promise<{ ok: boolean; rounds: number; submitted: number }> {
  let submitted = 0
  let rounds = 0
  let previous = Number.POSITIVE_INFINITY
  let stagnant = 0
  for (;;) {
    const remaining = await startRound(deps, courseId, MAX_STEP)
    if (remaining <= 0) break
    if (remaining >= previous) stagnant += 1
    else stagnant = 0
    if (stagnant >= 2) throw new QuotaExhausted()
    previous = remaining
    const step = Math.min(MAX_STEP, remaining)
    const final = remaining - step <= 0
    say(deps, `report ${step}s${final ? " flush" : ""}`)
    await report(deps, courseId, step, final, type)
    submitted += step
    rounds += 1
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
