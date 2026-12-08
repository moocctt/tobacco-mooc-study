export type FinishStatus = 0 | 1 | 2 | 4
export type TaskStatus = 1 | 2 | 3
export type DisplayState = "未开始" | "学习中" | "已完成" | "已完成(复习)" | "已过期"
export type LayoutMode = "phone" | "compact" | "wide"
export type RequiredFlag = "必修" | "选修" | "—"

export interface StatusLike {
  finish?: FinishStatus
  status?: TaskStatus
  expired?: boolean
}

export interface RowLike {
  name: string
  state: DisplayState
  required?: RequiredFlag
  regTs?: number
  pushTs?: number
}

export interface Counts {
  all: number
  required: number
  today: number
  undone: number
}

export function displayStateOf(row: StatusLike): DisplayState {
  if (row.expired) return "已过期"
  if (row.finish === 4) return "已完成"
  if (row.finish === 2) return "已完成(复习)"
  if (row.status === 3) return "已完成(复习)"
  if (row.finish === 1) return "学习中"
  return "未开始"
}

export function isDoneState(state: DisplayState): boolean {
  return state.startsWith("已完成") || state === "已过期"
}

export function layoutFor(rect: { columns: number; rows: number }): LayoutMode {
  if (rect.columns < 60 || rect.rows < 18) return "phone"
  if (rect.columns >= 100 && rect.rows >= 28) return "wide"
  return "compact"
}

export function visibleRows<T extends RowLike>(rows: T[], showDone: boolean): T[] {
  return rows.filter((row) => showDone || !row.state.startsWith("已完成"))
}

export function filterRows<T extends RowLike>(rows: T[], filterKey: string): T[] {
  if (!filterKey || filterKey === "全部") return rows
  if (filterKey === "今日") return rows.filter((row) => row.state === "学习中" || row.state === "未开始")
  return rows.filter((row) => JSON.stringify(row).includes(filterKey))
}

export function sortRows<T extends RowLike>(rows: T[], mode: number): T[] {
  const out = [...rows]
  const done = (row: T) => isDoneState(row.state)
  switch (((mode % 5) + 5) % 5) {
    case 1:
      return out.sort((a, b) => (a.regTs ?? 0) - (b.regTs ?? 0))
    case 2:
      return out.sort((a, b) => (b.regTs ?? 0) - (a.regTs ?? 0))
    case 3:
      return out.sort((a, b) => (a.pushTs ?? 0) - (b.pushTs ?? 0))
    case 4:
      return out.sort((a, b) => Number(done(b)) - Number(done(a)) || a.name.localeCompare(b.name))
    default:
      return out.sort((a, b) => Number(done(a)) - Number(done(b)) || a.name.localeCompare(b.name))
  }
}

export function countsOf<T extends RowLike>(rows: T[]): Counts {
  return {
    all: rows.length,
    required: rows.filter((r) => r.required === "必修").length,
    today: rows.filter((r) => r.state === "学习中" || r.state === "未开始").length,
    undone: rows.filter((r) => !isDoneState(r.state)).length,
  }
}

export function hoursText(
  hours: { hourSelf: number; requireCourseHour: number; hourTrain: number; requireClassHour?: number },
  quota: { cap: number; used: number },
  dryRun: boolean,
  counts: Counts,
): string {
  const today = Math.max(0, quota.cap - quota.used)
  return [
    `网络自学 ${hours.hourSelf}/${hours.requireCourseHour}`,
    `集中培训 ${hours.hourTrain}/${hours.requireClassHour ?? "-"}`,
    `今日 ${today.toFixed(1)}h`,
    `待办 ${counts.undone}`,
    dryRun ? "DRY-RUN" : "",
  ].filter(Boolean).join("  ")
}

export function columnsFor(mode: LayoutMode, columns: number): string[] {
  if (mode === "phone") return ["state", "name", "hours"]
  if (columns < 66) return ["state", "name", "required", "hours"]
  if (columns < 78) return ["state", "name", "required", "reg", "push"]
  if (columns < 94) return ["state", "name", "required", "type", "reg", "push"]
  return ["type", "required", "state", "name", "reg", "push", "url"]
}
