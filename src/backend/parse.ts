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
    const expired = raw.expired === true
    const names: Record<number, string> = { 1: "课程", 2: "专题", 3: "考试", 4: "调研", 5: "班级", 6: "直播" }
    if (!names[type] || ![1, 2, 3].includes(status)) return []
    const state = expired ? "已过期"
      : finish === 4 ? "已完成"
      : finish === 2 || status === 3 ? "已完成(复习)"
      : finish === 1 || status === 2 ? "学习中"
      : "未开始"
    const done = state.startsWith("已完成") || expired
    const required = Number(raw.sourceForm) === 1 || Number(raw.isRequired) === 1 || type === 5
    return [{
      bid: String(raw.id ?? raw.businessId ?? raw.courseId ?? ""),
      type: names[type],
      required: required ? "必修" : "选修",
      state,
      finish,
      expired,
      runnable: !done && [1, 2, 5].includes(type),
      name: String(raw.name ?? ""),
      regTs: Number(raw.registerTime ?? raw.createTime ?? 0),
      pushTs: Number(raw.pushTime ?? raw.createTime ?? 0),
      url: String(raw.url ?? ""),
    }] as TaskRow[]
  })
}
