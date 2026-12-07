---
name: tobacco-mooc-study
display_name: 烟草网络学院学习助手
display_name_en: Tobacco MOOC Learning Assistant
description: 中国烟草网络学院（mooc.ctt.cn）学习任务管理。当用户需要登录烟草网络学院（微信扫码、APP 扫码或账号密码）、查看学习与班级任务、核对学时与截止日期、按在职工作状态生成学习计划、跟踪学习进度或导出任务清单时使用。先判断凭据是否有效，必修与临期任务优先，支持按目标自动完成学习任务（仅本人账号、用户显式要求时，风险见硬性边界），考试与作业必须本人完成。
description_zh: 自动判断登录态，采集学习任务与学时，按在职工作状态排期；可在用户明确要求时按目标（指定课程/学时缺口/全部未完成）自动完成学习任务。
description_en: Check saved credentials, fetch MOOC tasks and study hours, then build a work-aware study plan that prioritizes required and soon-due tasks.
examples_zh:
  - "登录烟草网络学院，看看我还有哪些学习任务"
  - "我在职坐班，工作日要上班，帮我按必修和临期优先排这周的学习计划"
  - "导出学习任务清单和学时完成情况"
  - "生成2026年的年度学习报告"
examples_en:
  - "Log in to the tobacco MOOC and list my pending learning tasks"
  - "I work office hours on weekdays; plan my study with required and soon-due tasks first"
  - "Export my task list and study-hour progress"
version: 0.1.0
author: "moocctt"
---

# 烟草网络学院学习任务管理

> **tui 分支说明**：本分支运行时已改为 `src/` 下的纯 TypeScript TUI；根目录 Python 文件仅作行为参考与回滚材料。实际使用见 [README.md](README.md)（`npm ci` → `npm run dev`）。下方 Python 命令属于 skill 分支的通用技能流程，不要在 tui 运行时调用。

平台 `https://mooc.ctt.cn`（Vue SPA，hash 路由）。流程：判断凭据 → 登录 → 采集 → 排期 → 跟踪汇报。API 优先，DOM 兜底；接口字段与实测细节见 @//references/api.md、@//references/task-api.md。

## 硬性边界

- **自动学习仅在用户明确要求时执行，且只用于本人账号**。脚本上报学习日志等于绕过平台时长校验，是明确的账号风险（学时清零 / 成绩作废 / 处罚）。执行前先说明风险，给 `--list` / `--dry-run`，用户确认后再真实上报。用户没说"学完/刷完/补齐学时"就不要主动跑。
- **不代考、不代答**。考试和问卷只提供页面导航与截止提醒，需用户本人操作。
- **不处理支付、报名审批等有业务后果的操作**，引导用户在页面自行确认。
- **密码不出现在回复、日志、计划文件、导出报告**；只有用户明确要求时才保存凭据。
- **二维码必须由用户本人扫**，agent 只呈现并等待，不代扫、不绕过。

## 快速开始

```bash
$PY scripts/mooc_tasks.py status --json    # 第一道门禁：凭据是否有效
$PY scripts/mooc_study.py --list           # 任务清单 + 学时缺口
```

没有有效会话、或用户不愿登录时，不要猜任务名。请用户从 APP/网页发脱敏截图（遮住姓名、学号、头像、二维码、验证码和 token），再按必修、7 天内到期、已过期分类；不代学、不代答。

`$PY` = `python3` 或项目虚拟环境的 python。可选环境变量：`MOOC_TOKEN`（直接给 token，优先于本地会话）。`TOBACCO_HOME` 只影响 `mooc_study.py` / `tobacco.py` 的数据路径；`mooc_tasks.py` / `mooc_api.py` 的会话固定写仓库 `data/`，不要用它隔离会话。

## 1 · 登录

先跑 `status --json`；有效就直接用，避免重复登录（同端再登录会把上一个会话顶下线 → 401）。

| 方式 | 命令 | 说明 |
| --- | --- | --- |
| 扫码（默认） | `$PY scripts/dual_login.py --key "<会话key>" --ttl 55 --cycles 3 --out <目录>` | 微信码 + APP 码同时呈现，用户扫任意一个；单通道用 `$PY scripts/flow_test.py watch --channel wechat\|app --key "<会话key>" --widget --out <目录>` |
| 账密（兜底） | `$PY scripts/mooc_tasks.py login-password --username <手机号> --password-stdin --json` | APP 端 `app-login`，无需会话 key / 验证码，签发 30 天 token；**会顶掉手机 APP 登录**，用户正在 App 上看课时不要用 |

会话 key 是登录页下发的前端 `hashKey`：打开 `https://mooc.ctt.cn` → 点登录 → 从任一 `oauth/api` 请求 URL 的 `key=` 取值。可跨请求复用；接口报 `900000` 时先怀疑 key 过期，重新抓一次。账密 `app-login` 不需要这个 key，无浏览器环境下最可靠。

扫码呈现规则：二维码必须内联 `data:image/png;base64,...` 交给宿主 widget（模板 @//templates/qr-widget.html），相对路径 / `file://` 均不可靠；widget 内禁止 `<script>` 和倒计时 JS，码过期后由 agent 重新发一条消息含新码。微信码 55 秒过期，脚本自动换新。

会话与 401：

- 业务接口认证头是 **`Authorization: Bearer__<token>`（双下划线）**，写成 `Bearer ` 会 401。
- token 按端不通用：`app-login` = APP 端；`qr-wechat` / `qr-app` = 网页端。401 先看 `token_source` 与登录时间（`status --json` 可查），再怀疑密码。
- 网页账密 `/auth` 需会话 key 且可能弹验证码；`weChatLogin=0` 只影响界面入口，不代表微信扫码不可用。
- API 全线失败或用户要求"按网页上的样子点"时走浏览器兜底：登录表单 `input[name=username]` / `input[name=pword]`，扫码视图 `#D13step-2`，点击被遮挡时用 JS `.click()`。锚点变化见 @//references/page-map.md。

拿到 token 后可显式保存：`$PY scripts/mooc_tasks.py session --token "<token>" --expires 14400`（默认 4 小时）。

## 2 · 采集任务

```bash
$PY scripts/mooc_tasks.py summary                 # 学时总览，必看
$PY scripts/mooc_tasks.py sync --scope active     # 采集 + 入库 + 打印总览（幂等）
$PY scripts/tobacco.py task list                  # 核对本地任务库
```

- **scope 用 `active`**：只取未完成、未过期任务；真实账号 69 条里绝大多数是已完成 / 历史过期，全量灌入会淹没排期。其它 scope：`pending` / `year` / `all`（归档用）。
- 学时总览两组**独立考核、不能互相抵扣**：网络自学 `courseHourResult.totalHour` / `requireCourseHour`；集中培训 `totalClassHour` / `requireClassHour`。差额单独汇报，不要塞进任务时长。平台 `totalScore` 可能与两组已完成之和不一致，脚本会提示字段含义变化；不要把 `totalScore` 当合计。
- 班级任务（`businessType=5`）是集中培训线下形式，详情接口补真实学时与地点，排期时作为固定日程单列。
- 数据边界：平台不返回逐任务进度百分比（`progress` 只能是 0 或 100），多数任务无 `duration`（`hours` 为估值，注释会写"时长为估值"）。排期前向用户说明。
- DOM 兜底：进入学习中心逐页签读 DOM，按 @//templates/import-template.json 写临时 JSON，`$PY scripts/tobacco.py task import --file <文件>`。读不到的字段留空并标注，不要猜。

## 3 · 排期

```bash
$PY scripts/tobacco.py profile get --json          # 先读在职工作状态
$PY scripts/tobacco.py profile set --work-profile office --weekday-hours 1 --weekend-hours 3 --priority layered
$PY scripts/tobacco.py plan --days 14 --out <输出目录>/plan.md
```

- 用户是在职员工，工作日与周末容量不同：默认 `office`（工作日 1h / 周末 3h）；其它档位 `overtime` / `leave` / `shift` / `flat`。用户提到上班 / 加班 / 出差 / 休假时先问清并保存。
- 不要随手加 `--daily-hours`（会把工作日/周末覆盖成统一值）；临时调整用 `--work-profile` 等参数，不写回配置。默认 `layered` 分层加权：必修大幅优先，但今天/明天截止的选修可插队抢救。
- 任务不排到自身截止日之后；已逾期的尽快补完。空档日也要显示容量。先给结论（今天做什么、最紧的是什么、容量与风险），再给分段表格，并一并摆出学时缺口。
- 免登录链接 `--login-links` 会在计划中写入含 token 的 URL（等于账号密码）：文件顶部标注勿转发，脚本已自动收紧权限；分享用不带该参数的版本。`state` 必须整段 URL 编码。token 过期后重新生成即可。

## 4 · 自动学习（仅用户明确要求时）

```bash
$PY scripts/mooc_study.py --list                                  # 可学目标 + 学时缺口
$PY scripts/mooc_study.py --course "<名称|businessId|URL>" --dry-run  # 体检，不上报
$PY scripts/mooc_study.py --course "<名称>"                       # 学完这一门
$PY scripts/mooc_study.py --hours 8                               # 补 8 学时；--hours 0 补齐到要求线
$PY scripts/mooc_study.py --todo                                  # 全部未完成任务
$PY scripts/mooc_study.py --today                                 # 只学今天的量（按档位容量）
```

- `--course` 给 businessId 或课程 URL 时可直接学平台课程库里未推送的课程；只给名称时按 我的任务 → 我的课程 匹配。课程库关键词检索接口缺必填参数（422），让用户复制课程 URL。
- 完成态 `finishStatus` 2(复习) / 4(完成) 都算完成；任务 `status` 3 是已完成；过期看 `expired` 字段。
- 平台按"小节完成"结算学时，专题层汇总异步延迟 2–18 分钟：刚学完仍显示"学习中"是正常的，**不要重跑**（重跑会重复学习、白扣配额）。需要等待用 `--wait-sync 1200`（只读轮询）。
- 单日累计上限 24 小时：`remainingTime` 连续两轮不降即判定配额满，脚本停止。日常用 `--today` 分批，别一天刷完。
- 考试/作业/调研/SCORM 记 skipped，不代答。关联课程父小节可能被平台复核打回，脚本回读补一次 settle，仍失败报"待平台复核"，不要重跑。
- 当日额度账本 `data/today_used.json`：`used = max(last-base, extra)`，`--today` 额度 = min(档位容量 − used, 缺口)。所有真实上报模式都记账，同日重跑不重复给额度。
- 输出以 `RESULT|ok=...` 机器可读行收尾。汇报口径：目标 → 完成了哪些小节 → 学时变化 → 是否还要等汇总，不要把"平台尚未汇总"报成失败。

## 5 · 跟踪与汇报

```bash
$PY scripts/tobacco.py task stats --json
$PY scripts/mooc_tasks.py sync --scope active          # 平台侧进度变化，按班级名+标题增量合并
$PY scripts/tobacco.py report --format md              # csv 带 BOM，Excel 可直接打开
```

用户在平台上学完后也可用 `task done --id <ID>` 手工记录；平台状态与本地记录是两套数据，以用户实际看到的为准。"每天提醒"类需求可建定时自动化，但 token 只有 4 小时，自动化里要处理重新登录。

## 6 · 年度报告

用户说"年度学习报告 / 总结今年学习情况"时：

```bash
$PY scripts/mooc_annual.py --year 2026 --out 报告.md    # .html 结尾 = 网页版
$PY scripts/mooc_annual.py --year 2026 --json           # 原始数据
$PY scripts/mooc_training.py --year 2026 --refresh      # 线下培训明细
```

三条硬口径：学时接口不接受 year 参数，**学时不能按年拆分**；平台只给 `status`，**没有完成时间**，不要用截止时间冒充；集中培训缺口只能建议报班/面授，逾期待办只能建议确认补学或豁免。`--login-links` 同样含凭据勿外发。

## 故障排查

- 找不到 DOM 锚点 / 点击无效：重新读可见 DOM 找相近文案，再看截图；新锚点补进 @//references/page-map.md。
- 扫码后不跳转：确认用户已关注并绑定公众号；码有效期短，刷新重扫。
- "仅面向烟草行业内职工开放注册"：账号未开通，需用户联系本单位培训管理员。
- 401：token 失效或同端被顶下线 → 重新扫码或 `login-password`，脚本不会自动续期。

## 参考

- @//references/api.md — OAuth 登录、AES 加密、三条登录链路
- @//references/task-api.md — 业务接口、Bearer__ 认证、学时字段、scope
- @//references/planning.md — 工作档位、优先级策略取舍
- @//references/task-schema.md — 任务字段与状态机
- @//references/page-map.md — 站点锚点与校准
- @//references/examples.md — 示例数据
- @//templates/workflow.sh — 端到端命令串
- @//templates/import-template.json — DOM 采集 JSON 模板
- @//templates/qr-widget.html — 二维码内联渲染模板（静态，禁 script）
