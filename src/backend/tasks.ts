import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { parseTaskList } from "./parse.ts"
import type { TaskRow } from "./types.ts"

export async function fetchAllViewItems(deps: HttpDeps): Promise<TaskRow[]> {
  const [courseRes, taskRes] = await Promise.all([
    apiFetch(deps, "/api/v1/course-study/course-study-progress/personCourse-list?page=1&pageSize=500&findStudy=0"),
    apiFetch(deps, "/api/v1/human/task?page=1&pageSize=500&status=&filterAuthExam=1"),
  ])
  const courseData = await courseRes.json() as Record<string, any>
  const taskData = await taskRes.json() as Record<string, any>
  return parseTaskList(
    Array.isArray(courseData.items) ? courseData.items : [],
    Array.isArray(taskData.items) ? taskData.items : [],
  )
}
