import type { CourseLog } from "./types.ts"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { parseLogs } from "./parse.ts"

export async function fetchLogs(deps: HttpDeps, businessType: 0 | 2, days: number): Promise<CourseLog[]> {
  const start = Date.now() - days * 86400 * 1000
  const path = businessType === 0 ? "person-courselog" : "subject-log"
  const res = await apiFetch(deps, `/api/v1/course-study/course-study-progress/${path}?businessType=${businessType}&startTime=${start}&endTime=${Date.now()}&page=1&pageSize=100`)
  const data = await res.json() as Record<string, any>
  return parseLogs(Array.isArray(data.items) ? data.items : [])
}
