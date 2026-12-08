import type {
  CourseId,
  CourseLog,
  DisplayState,
  FinishStatus,
  Hours,
  HoursSnapshot,
  RequiredFlag,
  SectionId,
  SectionRow,
  TaskRow,
} from "../../src/backend/types.ts"
import type { AppState } from "../../src/app/state.ts"

const asHours = (value: number) => value as Hours
const asCourseId = (value: string) => value as CourseId
const asSectionId = (value: string) => value as SectionId

export type WebScenario =
  | "startup"
  | "compact"
  | "wide"
  | "menu"
  | "dry-run"
  | "filter-required"
  | "filter-today"
  | "filter-input"
  | "sort"
  | "sort-done"
  | "show-done"
  | "hours-input"
  | "user-input"
  | "add-user"
  | "add-pass"
  | "add-success"
  | "qr-app"
  | "qr-wechat"
  | "qr-invert"
  | "qr-cancelled"
  | "qr-image-path"
  | "logs"
  | "today"
  | "user-switched"
  | "study-success"
  | "study-all"
  | "study-all-success"
  | "non-runnable"
  | "sections"
  | "refresh-error"
  | "study-error"
  | "selection-moved"
  | "exit"

const hours: HoursSnapshot = {
  hourSelf: asHours(10),
  requireCourseHour: asHours(50),
  hourTrain: asHours(5),
  requireClassHour: 90,
}

function row(
  bid: string,
  name: string,
  state: DisplayState,
  required: RequiredFlag,
  runnable = true,
  finish?: FinishStatus,
  expired = false,
): TaskRow {
  return {
    bid: asCourseId(bid),
    type: "课程",
    required,
    state,
    finish,
    expired,
    runnable,
    name,
    regTs: bid.charCodeAt(1),
    pushTs: bid.charCodeAt(1) + 1,
    url: "",
  }
}

const rows: TaskRow[] = [
  row("b1", "人工智能通识", "学习中", "必修", true, 1),
  row("b2", "消防安全管理", "未开始", "必修", true, 0),
  row("b3", "内部控制及风险管理", "未开始", "选修", true, 0),
  row("b4", "安全生产法规", "已完成(复习)", "必修", true, 2),
  row("b5", "职业健康教育", "已过期", "选修", false, 0, true),
  row("b6", "年度专题问卷", "未开始", "—", false, 0),
]

const logs: CourseLog[] = [
  { id: "l1", name: "人工智能通识", lastAccessTime: 1, finishStatus: 0, studyTotalTime: 1800 },
  { id: "l2", name: "消防安全管理", lastAccessTime: 2, finishStatus: 4, studyTotalTime: 3600 },
  { id: "l3", name: "内部控制及风险管理", lastAccessTime: 3, finishStatus: 1, studyTotalTime: 900 },
]

const sections: SectionRow[] = [
  { sectionId: asSectionId("s1"), resourceId: asCourseId("b1"), name: "认识人工智能", type: 6, finish: 0, rate: 0, studied: 0 },
  { sectionId: asSectionId("s2"), resourceId: asCourseId("b1"), name: "应用场景", type: 5, finish: 4, rate: 100, studied: 420 },
  { sectionId: asSectionId("s3"), resourceId: asCourseId("b1"), name: "课后阅读", type: 2, finish: 0, rate: 0, studied: 0 },
]

export function applyScenario(state: AppState, scenario: WebScenario): void {
  state.hours = { ...hours }
  state.allRows = [...rows]
  state.selectedBid = rows[0].bid
  state.logs = ["模式 auto"]
  state.filterKey = ""
  state.showDone = false
  state.dryRun = false
  state.overlay = { kind: "none" }
  state.input = { visible: false, mode: "filter", value: "", step: 0, username: "", secret: false }
  state.exitCode = null

  switch (scenario) {
    case "startup":
    case "compact":
    case "wide":
      break
    case "menu":
      state.overlay = { kind: "menu" }
      break
    case "dry-run":
      state.dryRun = true
      state.logs = ["模式 auto · DRY-RUN", "DRY-RUN 已开启"]
      break
    case "filter-required":
      state.filterKey = "必修"
      state.logs = ["筛选 必修"]
      break
    case "filter-today":
      state.filterKey = "今日"
      state.logs = ["筛选 今日"]
      break
    case "filter-input":
      state.input = { visible: true, mode: "filter", value: "人工智能", step: 0, username: "", secret: false }
      state.logs = ["模式 auto"]
      break
    case "sort":
      state.sortMode = 1
      state.logs = ["排序 1"]
      break
    case "sort-done":
      state.sortMode = 4
      state.logs = ["排序 4"]
      break
    case "show-done":
      state.showDone = true
      state.logs = ["显示已完成"]
      break
    case "hours-input":
      state.input = { visible: true, mode: "hours", value: "8", step: 0, username: "", secret: false }
      state.logs = ["补学时 8"]
      break
    case "user-input":
      state.input = { visible: true, mode: "user", value: "demo-user", step: 0, username: "", secret: false }
      break
    case "user-switched":
      state.account = { key: "demo-user", displayName: "demo-user", source: "password" }
      state.logs = ["模式 auto", "已切换账号 demo-user"]
      break
    case "add-user":
      state.input = { visible: true, mode: "add", value: "demo-user", step: 0, username: "", secret: false }
      break
    case "add-pass":
      state.input = { visible: true, mode: "add", value: "xxxxxxxx", step: 1, username: "demo-user", secret: true }
      break
    case "add-success":
      state.logs = ["模式 auto", "已添加账号 demo-user"]
      break
    case "qr-app":
    case "qr-wechat":
    case "qr-invert": {
      const channel = scenario === "qr-wechat" ? "wechat" : "app"
      state.overlay = {
        kind: "qr",
        pngs: { [channel]: new Uint8Array([1, 2, 3, 4]) },
        paths: { [channel]: `/tmp/mooc-qr-${channel}.png` },
        note: `已获取 ${channel} 二维码`,
        invert: scenario === "qr-invert",
        channel,
        cycle: 1,
      }
      break
    }
    case "qr-cancelled":
      state.logs = ["模式 auto", "已取消"]
      break
    case "qr-image-path":
      state.overlay = {
        kind: "qr",
        pngs: { app: new Uint8Array([1, 2, 3, 4]) },
        paths: { app: "/tmp/mooc-qr-app.png" },
        note: "已获取 app 二维码",
        invert: false,
        channel: "app",
        cycle: 1,
      }
      state.logs = ["二维码图片 /tmp/mooc-qr-app.png"]
      break
    case "logs":
      state.overlay = { kind: "logs", lines: logs.map((entry) => `${entry.name} ${entry.finishStatus}`) }
      state.logs = ["学习记录 3"]
      break
    case "today":
      state.logs = ["今日额度 5.0h"]
      break
    case "study-all":
      state.overlay = { kind: "confirm", message: "确认完成全部？", intent: "study-all" }
      break
    case "study-all-success":
      state.logs = ["模式 auto", "全部任务已处理"]
      break
    case "non-runnable":
      state.logs = ["模式 auto", "需要真实操作：考试/问卷等请本人完成"]
      break
    case "study-success":
      state.logs = ["开始学习 人工智能通识", "完成 人工智能通识"]
      break
    case "sections":
      state.overlay = { kind: "sections", stack: [{ row: rows[0], data: { sections, register: false, versionId: "v1" } }] }
      state.logs = ["小节 3"]
      break
    case "refresh-error":
      state.allRows = []
      state.hours = null
      state.logs = ["模式 auto", "刷新失败 offline"]
      break
    case "study-error":
      state.logs = ["开始学习 人工智能通识", "学习失败 network"]
      break
    case "selection-moved":
      state.selectedBid = rows[2].bid
      state.logs = ["模式 auto"]
      break
    case "exit":
      state.exitCode = 0
      state.logs = ["模式 auto"]
      break
    default:
      break
  }
}
