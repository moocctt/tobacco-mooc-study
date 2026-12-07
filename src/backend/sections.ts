import type { SectionRow } from "./types.ts"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { parseSections } from "./parse.ts"

export async function fetchSections(deps: HttpDeps, courseId: string): Promise<{ sections: SectionRow[]; register: boolean; versionId: string }> {
  const registerRes = await apiFetch(deps, "/api/v1/course-study/course-front/register", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ courseId }).toString(),
  })
  const detail = await registerRes.json() as Record<string, any>
  const versionId = String(detail.versionId ?? "")
  const register = Boolean(detail.register)
  const chaptersRes = await apiFetch(deps, `/api/v1/course-study/subject/chapter-progress?courseId=${encodeURIComponent(courseId)}&versionId=${encodeURIComponent(versionId)}&isRegister=${register}`)
  const chapters = await chaptersRes.json() as unknown
  return { sections: parseSections(Array.isArray(chapters) ? chapters : []), register, versionId }
}
