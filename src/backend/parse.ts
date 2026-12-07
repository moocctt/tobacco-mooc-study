import type { CourseLog, FinishStatus, HoursSnapshot, SectionRow, TaskRow } from "./types.ts"

export { bearerHeader } from "./http.ts"

export function parseHours(raw: unknown): HoursSnapshot {
  const obj = raw && typeof raw === "object" ? raw as Record<string, unknown> : {}
  const hourSelf = Number(obj.hourSelf)
  if (!Number.isFinite(hourSelf)) throw new Error("hourSelf missing or invalid")
  return {
    hourSelf: hourSelf as HoursSnapshot["hourSelf"],
    requireCourseHour: Number(obj.requireCourseHour ?? 0) as HoursSnapshot["requireCourseHour"],
    hourTrain: Number(obj.hourTrain ?? 0) as HoursSnapshot["hourTrain"],
    requireClassHour: Number(obj.requireClassHour ?? 0),
  }
}

const NAMES: Record<number, string> = { 1: "课程", 2: "专题", 3: "考试", 4: "调研", 5: "班级", 6: "直播" }

export function parseTasks(items: unknown[]): TaskRow[] {
  return items.flatMap((item) => {
    const raw = item && typeof item === "object" ? item as Record<string, any> : {}
    const type = Number(raw.businessType)
    const status = Number(raw.status)
    const finish = Number(raw.finishStatus ?? 0) as FinishStatus
    const expired = raw.expired === true
    const name = NAMES[type]
    if (!name || ![1, 2, 3].includes(status)) return []
    const state = expired ? "已过期"
      : finish === 4 ? "已完成"
      : finish === 2 || status === 3 ? "已完成(复习)"
      : finish === 1 || status === 2 ? "学习中"
      : "未开始"
    const done = state.startsWith("已完成") || expired
    const required = Number(raw.sourceForm) === 1 || Number(raw.isRequired) === 1 || type === 5
    const hours = [raw.courseHour, raw.duration, raw.totalTime, raw.studyTotalTime]
      .map(Number).find((n) => Number.isFinite(n)) ?? 0
    return [{
      bid: String(raw.id ?? raw.businessId ?? raw.courseId ?? ""),
      type: name,
      required: required ? "必修" : "选修",
      state,
      finish,
      expired,
      runnable: !done && [1, 2, 5].includes(type),
      name: String(raw.name ?? ""),
      regTs: Number(raw.registerTime ?? raw.createTime ?? 0),
      pushTs: Number(raw.pushTime ?? raw.createTime ?? 0),
      url: String(raw.url ?? ""),
      hours,
    }] as TaskRow[]
  })
}

export function parseTaskList(courseRows: unknown[], taskRows: unknown[]): TaskRow[] {
  const seen = new Set<string>()
  const rows = [...parseTasks(courseRows), ...parseTasks(taskRows)]
  return rows.filter((row) => seen.has(row.bid) ? false : (seen.add(row.bid), true))
}

export function parseSections(chapters: unknown[]): SectionRow[] {
  return chapters.flatMap((chapter) => {
    const ch = chapter && typeof chapter === "object" ? chapter as Record<string, any> : {}
    const sections = Array.isArray(ch.courseChapterSections) ? ch.courseChapterSections : []
    return sections.map((sec: any) => ({
      sectionId: String(sec.referenceId ?? ""),
      resourceId: String(sec.resourceId ?? ""),
      name: String(sec.sectionName ?? sec.name ?? ""),
      type: Number(sec.sectionType ?? 0),
      finish: Number(sec.progress?.finishStatus ?? 0) as FinishStatus,
      rate: 0,
      studied: Number(sec.progress?.studyTotalTime ?? 0),
    })) as SectionRow[]
  })
}

export function parseLogs(rows: unknown[]): CourseLog[] {
  return rows.map((row) => {
    const raw = row as Record<string, any>
    return {
      id: String(raw.id ?? ""),
      name: String(raw.courseInfo?.name ?? ""),
      lastAccessTime: Number(raw.lastAccessTime ?? 0),
      finishStatus: Number(raw.finishStatus ?? 0) as FinishStatus,
      studyTotalTime: Number(raw.studyTotalTime ?? 0),
    }
  }).sort((a, b) => b.lastAccessTime - a.lastAccessTime)
}
