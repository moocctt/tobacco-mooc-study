# tui 分支 TypeScript 重构设计（Termius 手机优先）

日期：2026-12-07

## 目标与非目标

把 Python/Textual 版 `mooc_tui.py` 的交互层重构为 TypeScript 程序，界面使用 `vercel-labs/tui`（npm 包 `tui`）。第一版优先支持 Termius SSH 手机终端：键盘可用、窄屏可读、无需鼠标。宽屏终端使用同一份状态和同一套动作，投影成更宽的三栏布局。

行为契约对齐 Python 版：完成态、任务态、认证头、学时、dry-run、RESULT、当日额度和 34 个可观察行为不因界面重构改变。不新增业务能力；平台课程库搜索、年度报告、线下培训明细、考试答题仍留在 Python CLI。

## Approaches（arena 结果）

- **Base：候选 B**。`StudyGateway` 隔离后端，单一 `AppState`，整屏 `view`，34 个 Python→TS 测试映射，6 阶段迁移。保留原因：后端/状态骨架完整，风险门清晰。
- **Graft：手机 Termius 布局**。从“宽屏三栏 + 窄屏降级”改成“手机单列 + 宽屏增强”；主操作用单字母，次操作进 `m` 数字菜单；二维码 ASCII 为主，不依赖系统看图。
- **Rejected：候选 A**。它按 parity 布局设计，前提已被“重新设计 UI”推翻。
- **Rejected：触摸优先**。Termius SSH 是键盘输入，触摸命中不可靠。
- **Rejected：`?` 菜单键**。手机键盘输入 `?` 需要 Shift，成本高。
- **Cross-judge**：子代理模型/额度失败，未运行；父代理读完候选 B 后自行综合。

## 采用的原则

- **Foundational Thinking** → 先定义领域类型、`LayoutMode`、`StudyGateway`，再画界面
- **Model the Domain** → `Activity`/`Overlay` 联合类型替代散落布尔；菜单也是 overlay
- **Experience First** → 手机第一屏突出“今日可学 + 待办 + 下一步动作”
- **Minimize Reader Load** → 次要字段折叠，状态两行，动作栏只显示主操作
- **Laziness Protocol** → 后端/网关一行不改也能先跑通 UI；只改 UI 投影和按键路由

## 契约基线

| 区域 | 必须保持的事实 |
| :-- | :-- |
| 完成态 | `finishStatus` 只有 `0/1/2/4`，`2`/`4` 都算完成；`4` 显示“已完成”，`2` 显示“已完成(复习)” |
| 任务态 | 任务 `status=3` 是完成但显示复习语义；`expired` 独立；过期任务不进自动目标 |
| 认证 | `Authorization: Bearer__<token>` 双下划线；账密 `app-login` 30 天有效；扫码为补充 |
| 主界面 | 学时横幅、任务列表、动作栏；日志默认折叠为抽屉 |
| 手机布局 | 40×20 基准，32×12 极端；状态两行；列表 3–4 列；底部动作栏 |
| 主按键 | `r` 刷新，`s` 学习，`a` 全部，`h` 学时，`/` 筛选，`q` 退出 |
| 导航 | 方向键或 `j/k` 移动，`Enter` 详情，`Esc` 返回/关闭 |
| 菜单 | `m` 打开数字菜单：`1` dry-run，`2` 切号，`3` 排序，`4` 显隐完成，`5` 加账号，`6` 扫码，`7` 记录，`8` 今日，`0` 关闭 |
| 兼容 | 直接字母 `d/u/o/x/n/Q` 仍可用，供外接键盘和 parity 测试；手机端不依赖它们 |
| 二维码 | ASCII 为主，`i` 反色，`1/2` 切通道，`o` 尝试打开 PNG；不依赖图形协议 |
| 后端 | dry-run 不上报；`RESULT|...` 只走 CLI stdout；当日额度按北京时间记账，跨日归零 |

## 核心类型

```ts
export type FinishStatus = 0 | 1 | 2 | 4
export type TaskStatus = 1 | 2 | 3
export type DisplayState = "未开始" | "学习中" | "已完成" | "已完成(复习)" | "已过期"
export type Mode = "auto" | "audio" | "video"
export type QrChannel = "app" | "wechat"
export type LayoutMode = "phone" | "compact" | "wide"

export type CourseId = string & { readonly brand: "CourseId" }
export type SectionId = string & { readonly brand: "SectionId" }
export type AccessToken = string & { readonly brand: "AccessToken" }
export type Hours = number & { readonly brand: "Hours" }

export interface TaskRow {
  bid: CourseId
  type: string
  required: "必修" | "选修" | "—"
  state: DisplayState
  finish?: FinishStatus
  expired: boolean
  runnable: boolean
  name: string
  regTs: number
  pushTs: number
  url: string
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
```

## 应用状态

`AppState` 是唯一可写来源。`view(frame)` 不持有游标、不补丁单元格、不保存组件副本。

```ts
export type Overlay =
  | { kind: "none" }
  | { kind: "menu" }
  | { kind: "confirm"; message: string; intent: "study-all" }
  | { kind: "sections"; stack: SectionFrame[] }
  | { kind: "logs"; lines: string[] }
  | { kind: "qr"; pngs: Partial<Record<QrChannel, Uint8Array>>; paths: Partial<Record<QrChannel, string>>; note: string; invert: boolean; channel: QrChannel; cycle: number }

export type Activity =
  | { kind: "idle" }
  | { kind: "op"; label: string; controller: AbortController }
  | { kind: "qr"; controller: AbortController }

export interface AppState {
  mode: Mode
  dryRun: boolean
  account: { key: string; displayName: string; source: "password" | "qr-app" | "qr-wechat" }
  accountGeneration: number
  hours: HoursSnapshot | null
  allRows: TaskRow[]
  filterKey: string
  sortMode: number
  showDone: boolean
  selectedBid: CourseId | null
  logs: string[]
  input: { visible: boolean; mode: "hours" | "filter" | "user" | "add"; value: string; step: 0 | 1; username: string; secret: boolean }
  activity: Activity
  overlay: Overlay
  generations: { refresh: number; hours: number; logs: number; detail: number }
}
```

派生函数全部放 `src/app/selectors.ts`：`layoutFor(frame.rect)`、`shownRows(state)`、`counts(state)`、`hoursText(state)`、`columnsFor(mode,width)`、`actionBarFor(mode)`、`menuItems()`。

`StudyGateway` 是界面与后端的唯一接口。测试注入 `FakeStudyGateway`，生产注入 `createStudyGateway()`。

```ts
export interface StudyGateway {
  hoursSelf(): Promise<HoursSnapshot>
  allViewItems(): Promise<TaskRow[]>
  sections(courseId: CourseId): Promise<{ sections: SectionRow[]; register: boolean; versionId: string }>
  runCourse(courseId: CourseId, opts: RunOptions): Promise<RunResult>
  runTodo(opts: RunOptions): Promise<RunSummary>
  runHours(target: string, opts: RunOptions): Promise<void>
  courseLogs(businessType: 0 | 2, days: number): Promise<CourseLog[]>
  todayCapacity(): { cap: number; profile: { label: string } }
  todayUsed(hourSelf?: number): number
  resolveUser(arg?: string): Promise<string>
  setUser(user: string): Promise<void>
  addAccount(username: string, password: string): Promise<string>
  qrLoginBoth(opts: QrLoginOptions): Promise<QrLoginResult>
}
```

## 模块布局

```text
package.json
tsconfig.json
src/
  main.ts
  app/
    createApp.ts
    state.ts
    actions.ts
    selectors.ts
    view.ts
    keys.ts
    layout.ts
    menu.ts
    components/
      statusBar.ts
      taskList.ts
      actionBar.ts
      contextPane.ts
      dialogs.ts
  backend/
    types.ts
    parse.ts
    auth.ts
    http.ts
    hours.ts
    tasks.ts
    sections.ts
    learning.ts
    logs.ts
    qr.ts
    result.ts
tests/
  helpers/fakeGateway.ts
  selectors.test.ts
  phone.test.ts
  parity.test.ts
  backend.test.ts
  qr.test.ts
```

## 布局与交互

### 手机（phone，`cols<60` 或 `rows<18`）

```text
┌─ 状态 ─────────────────────────┐
│ 自学 133/50 ✓  面授 64/90 ⚠   │
│ 今日 5.0h  待办 12  DRY        │
├────────────────────────────────┤
│ 1全部 2必修 3今日 /筛选        │
├────────────────────────────────┤
│ > 必修-学习中  ● 2.3h          │
│   选修-已完成  ✓               │
├────────────────────────────────┤
│ r刷 s学 a全 h时 /搜 m菜单 q退  │
└────────────────────────────────┘
```

- 方向键/`j`/`k` 移动，`Enter` 打开详情覆盖层，`Esc` 返回
- `m` 打开菜单；菜单打开时数字键路由到菜单，否则数字 1/2/3 切换筛选
- 次要功能同时保留直接字母键，满足 Python parity 和外接键盘

### 宽屏（wide，`cols>=100 && rows>=28`）

同一 `AppState` 投影为状态条 + 侧栏 + 主列表 + 上下文栏 + 动作栏。不是新的状态源。

### 流程

| 流程 | 行为 |
| :-- | :-- |
| 启动 | 初始化后触发 `refresh`；写模式/dry-run 日志；填充 hours/rows |
| 刷新 | `r`；busy 时拒绝；generation 丢弃旧结果 |
| 筛选 | `/` 输入；回车写 `filterKey`；Esc 清空 |
| 排序/显隐 | `3`/`4` 或 `o`/`x`；只改派生条件 |
| 学习 | `s`；非可学习行写“需要真实操作”；可学习则 `runCourse` |
| 全部 | `a` → confirm overlay；确认后 `runTodo` |
| 学时 | `h` → 输入；`runHours("5")` 或 `auto` |
| 今日/记录 | 菜单 `8`/`7`；见候选 B 的额度与日志合并规则 |
| 账号/扫码 | 菜单 `2`/`6` 或 `u`/`Q`；generation 丢弃迟到结果 |
| 退出 | `q`；中止 op/qr controller；`app.exit(0)` |

## 测试与等价验证

- `createTestApp({ columns:40, rows:20 })` 与 `32×12` 是手机主门槛
- 宽屏 `110×30`、`120×40` 验证增强布局
- 34 个 Python TUI 用例映射为 TS 测试，断言屏幕文本、退出码和 gateway 外部效果
- 新增手机测试：菜单路由、数字筛选冲突、窄屏状态压缩、无需鼠标
- 后端 fake fetch：Bearer__ 头、401 续期、完成态解析、dry-run、RESULT、额度账本
- 实机人工检查：Termius SSH 下 `stty size`、按键、二维码 ASCII 可读性

## 迁移阶段

| 阶段 | 内容 | 门 |
| :-- | :-- | :-- |
| 0 | TS scaffold + fake gateway + 首批失败测试 | `node --test` 可运行，Python pytest 全绿 |
| 1 | 领域类型 + selectors | 纯函数测试全绿 |
| 2 | 手机布局 + 菜单 + 整屏 view | 40×20/32×12 createTestApp 核心用例全绿 |
| 3 | 动作与 fake gateway 全流程 | 34 映射中 UI 部分全绿 |
| 4 | 后端读路径 | fake fetch 契约全绿 |
| 5 | 学习路径 + dry-run 等价 | dry-run 日志一致，无真实上报 |
| 6 | 切入口 + README | 三层验证通过；Python 保留回滚路径 |

## 风险与取舍

| 风险 | 处理 |
| :-- | :-- |
| Termius 数字冲突 | 菜单打开时数字归菜单，否则归筛选；测试覆盖两态 |
| 手机行数太小 | `rows<14` 状态压一行，日志进抽屉 |
| 二维码扫不出 | ASCII 主路径；`i` 反色；PNG 路径兜底 |
| 焦点被组件抢走 | Input/Table 使用稳定 id；测试断言 focus |
| 异步旧结果污染 | accountGeneration + 请求 generation 双丢弃 |
| 平台 API 漂移 | 解析集中在 `parse.ts`，Python CLI 仍可核对 |

## 未迁移能力

保留 Python CLI：平台课程库搜索、年度报告、线下培训明细、WebSocket 心跳、考试答题、CORS 代理。TypeScript TUI 不新增这些入口。
