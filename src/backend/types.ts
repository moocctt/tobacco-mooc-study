export type FinishStatus = 0 | 1 | 2 | 4
export type TaskStatus = 1 | 2 | 3
export type DisplayState = "未开始" | "学习中" | "已完成" | "已完成(复习)" | "已过期"
export type Mode = "auto" | "audio" | "video"
export type QrChannel = "app" | "wechat"
export type CourseId = string & { readonly brand: "CourseId" }
export type SectionId = string & { readonly brand: "SectionId" }
export type AccessToken = string & { readonly brand: "AccessToken" }
export type Hours = number & { readonly brand: "Hours" }
export type RequiredFlag = "必修" | "选修" | "—"

export interface TaskRow {
  bid: CourseId
  type: string
  required: RequiredFlag
  state: DisplayState
  finish?: FinishStatus
  expired: boolean
  runnable: boolean
  name: string
  regTs: number
  pushTs: number
  url: string
  hours?: number
}

export interface HoursSnapshot {
  hourSelf: Hours
  requireCourseHour: Hours
  hourTrain: Hours
  requireClassHour?: number
}

export interface SectionRow {
  sectionId: SectionId
  resourceId: CourseId
  name: string
  type: number
  finish: FinishStatus
  rate: number
  studied: number
}

export interface RunOptions {
  signal?: AbortSignal
  mode: Mode
  dryRun: boolean
  log?: (line: string) => void
}

export interface RunResult { ok: boolean; rounds: number; submitted: number }
/** failed = 本次未完成/抛错的门数；调用方据此如实回报，而不是一律「全部已处理」 */
export interface RunSummary { ok: number; total: number; failed?: number }
export interface CourseLog { id: string; name: string; lastAccessTime: number; finishStatus: FinishStatus; studyTotalTime: number }
export interface QrLoginOptions { signal?: AbortSignal; key?: string; onQr?: (channel: QrChannel, cycle: number, png: Uint8Array, uid: string) => void; onError?: (channel: QrChannel, message: string) => void; poll?: { ttlMs?: number; cycles?: number; intervalMs?: number; sleep?: (ms: number) => Promise<void> } }
export interface QrLoginResult { user: string; kind: QrChannel; token?: string; source?: string }

export interface StudyGateway {
  hoursSelf(): Promise<HoursSnapshot>
  allViewItems(): Promise<TaskRow[]>
  sections(courseId: CourseId): Promise<{ sections: SectionRow[]; register: boolean; versionId: string; library: boolean }>
  runCourse(courseId: CourseId, opts?: RunOptions): Promise<RunResult>
  runTodo(opts?: RunOptions): Promise<RunSummary>
  runHours(target: string, opts?: RunOptions): Promise<Array<{ bid: string }>>
  courseLogs(businessType: 0 | 2, days: number): Promise<CourseLog[]>
  todayCapacity(): { cap: number; profile: { label: string } }
  todayUsed(hourSelf?: number): number
  resolveUser(arg?: string): Promise<string>
  setUser(user: string): Promise<void>
  addAccount(username: string, password: string): Promise<string>
  qrLoginBoth(opts: QrLoginOptions): Promise<QrLoginResult>
}
