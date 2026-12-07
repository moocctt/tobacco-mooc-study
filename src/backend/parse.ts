import type { FinishStatus, HoursSnapshot, TaskRow } from "./types.ts"

export function bearerHeader(token: string): string {
  return `Bearer__${token}`
}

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

export function parseTasks(items: unknown[]): TaskRow[] {
  return items.flatMap((item) => {
    const raw = item && typeof item === "object" ? item as Record<string, any> : {}
    const type = Number(raw.businessType)
    const status = Number(raw.status)
    const finish = Number(raw.finishStatus ?? 0) as FinishStatus
    if (![1, 2, 5].includes(type) || ![1, 2].includes(status) || raw.expired === true) return []
    
    const required = Number(raw.sourceForm) === 1 || Number(raw.isRequired) === 1 || type === 5
    const state = finish === 1 ? "学习中" : "未开始"
    return [{
      bid: String(raw.id ?? raw.businessId ?? raw.courseId ?? ""),
      type: type === 2 ? "专题" : type === 5 ? "班级" : type === 3 ? "考试" : "课程",
      required: required ? "必修" : "选修",
      state,
      finish,
      expired: false,
      runnable: type !== 3,
      name: String(raw.name ?? ""),
      regTs: Number(raw.registerTime ?? 0),
      pushTs: Number(raw.pushTime ?? 0),
      url: "",
    }] as TaskRow[]
  })
}
