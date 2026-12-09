import type { SectionRow } from "./types.ts"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { parseSections } from "./parse.ts"

const FTYPE: Record<string, number> = { mp4: 6, mp3: 5, pdf: 1, image: 2, url: 3, epub: 7 }

interface RegisterDetail { versionId?: unknown; register?: unknown }
interface LibrarySection { id?: unknown; attachmentId?: unknown; name?: unknown; sectionName?: unknown; fileType?: unknown }
interface LibraryChapter { courseChapterSections?: LibrarySection[] }
interface LibraryInfo { courseChapters?: LibraryChapter[] }

export interface FetchSectionsResult {
  sections: SectionRow[]
  register: boolean
  versionId: string
  library: boolean
}

export async function fetchSections(deps: HttpDeps, courseId: string): Promise<FetchSectionsResult> {
  const registerRes = await apiFetch(deps, "/api/v1/course-study/course-front/register", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ courseId }).toString(),
  })
  const detail = await registerRes.json() as RegisterDetail
  const versionId = String(detail.versionId ?? "")
  const register = Boolean(detail.register)
  // 课程库课程（未加入"我的课程"）：register 失败或返回空（无 versionId）→ 走课程库路径。
  if (registerRes.status !== 200 || !versionId) {
    return fetchLibrarySections(deps, courseId)
  }
  const chaptersRes = await apiFetch(deps, `/api/v1/course-study/subject/chapter-progress?courseId=${encodeURIComponent(courseId)}&versionId=${encodeURIComponent(versionId)}&isRegister=${register}`)
  const chapters = await chaptersRes.json() as unknown
  return { sections: parseSections(Array.isArray(chapters) ? chapters : []), register, versionId, library: false }
}

async function fetchLibrarySections(deps: HttpDeps, courseId: string): Promise<FetchSectionsResult> {
  // 报名（body 需 type=1&isRequired=0）→ info/<id> 取章节（source=1&type=1）。
  await apiFetch(deps, "/api/v1/course-study/course-front/registerStudy", {
    method: "POST", headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ courseId, type: "1", isRequired: "0" }).toString(),
  })
  const infoRes = await apiFetch(deps, `/api/v1/course-study/course-front/info/${encodeURIComponent(courseId)}?source=1&type=1`)
  const detail = await infoRes.json() as LibraryInfo
  const sections: SectionRow[] = []
  for (const chapter of detail.courseChapters ?? []) {
    for (const sec of chapter.courseChapterSections ?? []) {
      const ft = String(sec.fileType ?? "").toLowerCase()
      sections.push({
        sectionId: String(sec.id ?? ""),
        resourceId: String(sec.attachmentId ?? ""),
        name: String(sec.name ?? sec.sectionName ?? ""),
        type: FTYPE[ft] ?? 0,
        finish: 0,
        rate: 0,
        studied: 0,
      } as SectionRow)
    }
  }
  return { sections, register: false, versionId: "", library: true }
}
