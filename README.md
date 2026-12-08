<p align="center">
  <img src="./assets/readme/hero.svg" width="100%" alt="烟草网络学院学习助手：两个油猴脚本。左侧为快速学习模式面板，右侧为自动学习模式面板，各含真实运行日志">
</p>

# 烟草网络学院 · 学习助手

<p>
  <a href="https://greasyfork.org/zh-CN/scripts/604497"><img src="https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fmoocctt%2Ftobacco-mooc-study%2Fmain%2Fassets%2Fbadges%2Fversion-fast.json" alt="⚡ 快速刷课 · GreasyFork 版本"></a> <a href="https://scriptcat.org/zh-CN/script-show-page/9059"><img src="https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fscriptcat.org%2Fapi%2Fv2%2Fscripts%2F9059&query=%24.data.script.meta_json.version%5B0%5D&label=%E2%9A%A1%20%E5%BF%AB%E9%80%9F%E5%88%B7%E8%AF%BE%20%C2%B7%20%E8%84%9A%E6%9C%AC%E7%8C%AB&prefix=v&color=B35900" alt="⚡ 快速刷课 · 脚本猫版本"></a> <a href="https://greasyfork.org/zh-CN/scripts/604496"><img src="https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fmoocctt%2Ftobacco-mooc-study%2Fmain%2Fassets%2Fbadges%2Fversion-unattended.json" alt="▶ 无人值守 · GreasyFork 版本"></a> <a href="https://scriptcat.org/zh-CN/script-show-page/9058"><img src="https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fscriptcat.org%2Fapi%2Fv2%2Fscripts%2F9058&query=%24.data.script.meta_json.version%5B0%5D&label=%E2%96%B6%20%E6%97%A0%E4%BA%BA%E5%80%BC%E5%AE%88%20%C2%B7%20%E8%84%9A%E6%9C%AC%E7%8C%AB&prefix=v&color=1a7f37" alt="▶ 无人值守 · 脚本猫版本"></a>
</p>

两个 Tampermonkey 用户脚本，跑在 `mooc.ctt.cn` 页面里，用你自己的登录态把必修学时走完。

- **⚡ 快速刷课** —— 回填 `createTime`、批量上报，一门课几分钟刷完
- **▶ 无人值守** —— 只驱动页面真实播放，不代报任何进度，学时由平台自己记，节奏与真人一致

装一个就够。**安装步骤、使用方法、常见问题与风险提示**见两份发布页文档：

| 模式 | 使用文档 | GreasyFork | ScriptCat |
| :-- | :-- | :-- | :-- |
| ⚡ 快速刷课 | [docs/tobacco-mooc-fast.additional-info.md](./docs/tobacco-mooc-fast.additional-info.md) | [604497](https://greasyfork.org/zh-CN/scripts/604497-%E7%83%9F%E8%8D%89%E7%BD%91%E7%BB%9C%E5%AD%A6%E9%99%A2-%E5%BF%AB%E9%80%9F%E5%88%B7%E8%AF%BE%E5%AD%A6%E4%B9%A0%E5%8A%A9%E6%89%8B) | [9059](https://scriptcat.org/zh-CN/script-show-page/9059) |
| ▶ 无人值守 | [docs/tobacco-mooc-unattended.additional-info.md](./docs/tobacco-mooc-unattended.additional-info.md) | [604496](https://greasyfork.org/zh-CN/scripts/604496-%E7%83%9F%E8%8D%89%E7%BD%91%E7%BB%9C%E5%AD%A6%E9%99%A2-%E6%97%A0%E4%BA%BA%E5%80%BC%E5%AE%88%E5%AD%A6%E4%B9%A0%E5%8A%A9%E6%89%8B) | [9058](https://scriptcat.org/zh-CN/script-show-page/9058) |

> 两个脚本功能互斥，请勿同时开启。自动化脚本存在账号异常风险，请自行斟酌。

本 README 只讲**原理**：这套东西为什么成立、依赖什么、会在哪里失效。

## 工作原理

<p align="center">
  <img src="./assets/readme/flow.svg" width="100%" alt="上报链路：start-progress 创建学习日志并回溯 createTime，服务端只比日志年龄，video-progress 逐轮入账，剩余时长归零后小节完成">
</p>

### 核心缺口：`createTime` 由客户端提供

`createTime` 是平台给「离线学习记录回放」用的参数，出现在创建学习日志的
`GET /course-front/start-progress/<sectionId>` 里。服务端拿它算**日志年龄**，然后只校验一件事——
本次上报的时长不超过日志年龄。把 `createTime` 挪到过去，每一轮的可用额度就凭空变多了：

- 快刷回填 `单档秒数(默认600) + 60~300s 随机`，让日志年龄永远大于本轮要报的时长；
- 单轮实际上报被平台硬上限卡在 **90s**——实测 ≥120s 会被**静默丢弃**（HTTP 200 但不入账），
  所以单档秒数调大没用，那道墙在服务端；
- 轮间只歇 0.6~1.6s，而不是真的等满一轮时长。

**一个具体例子。** 假设单档秒数 600、现在是 10:00:00：脚本创建学习日志时声明
`createTime = 09:49:00`（回填 600 + 60~300s 随机）。服务端看到这条日志「已存在 11 分钟」，
放行一次 ≤90s 的上报；上报后立刻以 10:00:01 再开一条新日志、同样回填——日志年龄永远大于
本轮要报的时长，额度用之不竭。真实等待只剩网络往返与轮间歇。

完成判定与播放进度无关：累计学时需达课件时长的 100%（`VIDEO_PALY_THRESHOLD=100`，播放进度阈值 0），
所以只要把 `remainingTime` 刷到 0 就算完成。

### 学时入账与日配额

上报成功 ≠ 入账。学时按日累计上限 **24 小时**，到顶后平台继续收上报但不记账。
快刷因此每轮之后核验服务端 `studyTotalTime`：剩余时长归零或长期不动、且服务端学时连续 3 次核验不增长，
就停止并提示「未入账」（最常见原因即当日配额用尽），不会把 100% 当成成功继续空转。
只有平台明确返回配额提示（`errorCode 40999` 或配额文案）时才标记「配额已满」。

无人值守不代报，到顶后表现为平台不再记账，脚本会等到超时后落一条「平台未记录完成」。

### 令牌：两种来源，统一成 `Bearer__`

脚本不再只依赖页面登录态；面板底部现在提供「账密登录」表单：填写账号、密码后点登录，脚本走 APP `app-login` 渠道换取令牌，**无需 APP 验证码，也不尝试破解网页验证码**。这是方便本人账号在浏览器里使用 API 的入口，不是网页 SPA 登录态。详细协议与安全边界见 [docs/app-login-injection.md](./docs/app-login-injection.md)。

无论令牌来自哪里，都会统一成 `Bearer__<token>`：

1. 账密登录成功后把 `{access_token, token_type, expires_in, login_time, token_source}` 写入 `localStorage.token`，并同步更新内存 hunter 的授权头；密码只存在于本次调用的内存局部变量，提交后立即清空输入框，不写 `localStorage`/`GM_setValue`。
2. 也可读 `localStorage.token` 拼成 `Bearer__<access_token>`（注意是双下划线，单空格会 401）；
3. 挂钩 `XMLHttpRequest.prototype.setRequestHeader` 和 `window.fetch`，从页面自己发出的请求里截 `Bearer` 头。
   页面自己请求里捕获的令牌比 localStorage 新，不会被旧值降级。

**捕获令牌 ≠ 可用登录态。** 占位令牌（`null`/`placeholder`/`Bearer` 这类）在采集层就被拒收；
启动时还会拿已有令牌实际拉一次学习任务接口验证，能拉到才提示「登录态可用」。账密登录连续 3 次失败会进入 10 分钟冷却，遇到 `90105`/锁定提示应停止重试。

**失效自愈。** 遇到 `401` 或 `errorCode ∈ {90901, 90902}`，先回读 localStorage 看有没有新令牌并重试一次；
没有就停下报「登录态已失效」，刷新页面重新登录后再点开始。

### 完成与结算

小节完成的判定需要**两样东西同时满足**：学时报满（`remainingTime` 归零）**且最后一轮上报带 `flush=true`**。
平台只在收到 `flush=true` 的终报后才把小节 `finishStatus` 翻成已完成——真实播放器在 `ended` 事件里发的就是这条
（`lessonLocation=resourceTotalTime`，`flush=true`）；快刷的修复是把终报合入最后一轮：本轮 `step` 报满剩余时长时
自动带 `flush=true`。缺了它，视频会永远停在「复习」状态而上级专题不结算。

**小节生命周期是一条显式状态机**：`fresh → reporting → study_full → flushed → settled → verified`。
`study_full`（remainingTime 归零）不等于 `flushed`（终报已发出），`flushed` 也不等于 `settled`
（平台把 finishStatus 翻成 2）——三态各自独立，任何跨态跳跃的假设都会出 bug。0.0.22 之前没有
`flushed` 态，刷满即认为完成，于是出现「视频显示复习但专题不完成」；`rem<=0` 分支的补发终报
吃掉的是 `study_full 但未 flushed` 的存量；`terminalFlushed` 标志必须在终报**成功落地后**置位，
否则 conflict 重试的窗口里会误判已发出。这一系列边界由回归测试 `tests/flush-terminal.test.js` 固定。

关联课程（专题里套的课，类型 10）递归两层：子课程处理完后，还要等**父记录**结算——快刷调 `course-section-progress` 触发并核验；
无人值守打开父课程页，等平台自己结算（最多 30s）。

<details>
<summary>接口清单</summary>

| 用途 | 接口 |
| :-- | :-- |
| 任务列表 | `GET /api/v1/human/task`（10 页 × 500 条，`filterAuthExam=1`） |
| 章节与进度 | `GET /api/v1/course-study/subject/chapter-progress` |
| 课程注册 | `POST …/course-front/register` |
| 创建日志 | `GET …/course-front/start-progress/<sectionId>?clientType=1&createTime=` |
| 音视频上报 | `POST …/course-front/video-progress` |
| 文档上报 | `POST …/course-front/doc-progress` |
| 进度刷新 | `POST …/course-front/course-progress-update` |
| 关联课程结算 | `POST …/course-front/course-section-progress` |

</details>

### 协议怪癖档案

以下是逆向与实测确认的平台行为。单独看都不起眼，合在一起决定了脚本的形状：

| 怪癖 | 行为 | 后果 |
| :-- | :-- | :-- |
| `Bearer__` 双下划线 | API 的 `Authorization` 头是 `Bearer__<token>`，标准单空格直接 401 | 令牌拼装方式 |
| `versionId` 缺省 | `chapter-progress` 缺 `versionId` 返回 900000，字面量 `undefined` 反而能通过 | 章节接口必须显式传值 |
| 单轮上限 90s | `studyTime ≥ 120s` 被静默丢弃（HTTP 200 但不入账） | 客户端硬上限，不可调大 |
| 完成语义 | 平台只在收到播放器 `ended` 事件的 `flush=true` 终报后置 `finishStatus=2` | 快刷须在学时报满的最后一轮携带终报 |
| 静默丢弃 | HTTP 200 ≠ 入账，日配额到顶后照收不认 | 必须回读 `studyTotalTime` 核验 |
| 错误码家族 | `40909` 并发冲突（可重试）、`90901/90902` 鉴权失效、`40999` 配额满 | 分别对应重试、终止、停止 |
| 班级接口 | `businessType=5` 的班级任务与普通任务结构不同，需经 `class-course/activity-list` 展开 | 班级任务（各类培训班）的入口 |

这些怪癖的发现方式只有一种：抓包、解密、对照实测。**它们也是方案最脆弱的部分**——平台任何一次静默调整都可能改动其中一条，这正是把协议知识集中到适配层、并以行为测试固定每一条的理由。

### 两条路径的机制对比

<p align="center">
  <img src="./assets/readme/pacing.svg" width="100%" alt="节奏对比：快速刷课约 5 分钟拿满一门 4 学时课的学时，无人值守下学时与真实时间 1:1 增长">
</p>

| | ⚡ 快速刷课 | ▶ 无人值守 |
| :-- | :-- | :-- |
| 每轮提交时长 | 90s（平台上限） | 不提交 |
| `createTime` 回填 | 660–900s | 不回填 |
| 轮间等待 | 0.6–1.6s | 不适用，进度到哪就是哪 |
| 播放行为 | 不播，直接上报 | 真实播放，静音 + 降到普清 |
| 入账方 | 脚本上报 + 服务端核验 | 平台播放器自记 |
| 完成来源 | `remainingTime` 归零 | 播到底 + `finishStatus` 轮询 |

**关于「600s/轮」**：发布页的 600s 指的是 `createTime` 回填档位（默认 600，油猴菜单可改），
不是单轮提交的时长。快是快在两处：回填让剩余额度永远够用，轮间只歇 1 秒而不是 90 秒。

### 面板主题：采样 + 回退

面板不是固定配色，每 2 秒按三级来源动态采样宿主页面：

1. **强调色**：宿主导航栏取色（`elementsFromPoint(1,1)` 找 fixed/sticky 元素，跳过近白）→
   落空时采样平台主按钮色（出现最多的不透明非中性底色，即平台品牌色）→ 再落空用脚本自带色
   （快刷 `#b35900` / 无人值守 `#1a7f37`）；
2. **面板底色**：页面底色是**浅色中性色**（三通道 >232、极差 <14）才启用，同时派生顶栏/日志/边框色；
   否则保留暖纸底 `#fbf8f3`；
3. **字体**：读平台 body 的 font-family 动态写入，回退系统栈。

保留的脚本身份：12px 圆角卡片、平面层级（无毛玻璃无阴影）、日志区稳定对比度。
面板是悬浮层，完全融入页面会找不到、也读不清日志，所以只对齐「色」与「字」，不对齐形状。

### 互斥与防多开

两个脚本用同一把会话锁（`window.__MOOC_US_LOCK`）：同页互斥、跨标签页 45 秒防多开，
同时启用会直接拒启动。这是因为平台开了 `enableUnique=1` 检测多端同时学习——
同一账号并发学习会触发风控，锁是先于平台拦住这种情况。

## 能刷 / 会跳过

- **能刷**：`mp4`(6)、`mp3`(5)、`pdf`(1)、`epub`(7)、外链(3)、图片(2)、关联课程(10，递归两层)
- **跳过**：考试(9)、问卷(12)、评估(13) 需要真实作答；scorm(4)、任务(8)、课件(15) 暂无上报协议
- 已完成的（`finishStatus ∈ {2,4}`）直接略过
- **无人值守额外**：每 10s 查一次播放进度，卡住 4 次自动 `play()` 唤醒；`wakeLock` 防休眠；
  每 12s 向播放器补一次随机鼠标移动

## 边界与风险

- 单次上报超过 90s 会被平台静默丢弃（HTTP 200 但时长不入账），所以单轮上限不可调高
- 学时按日累计上限 24 小时，到顶后上报不再入账（快刷会核验并停下，无人值守只是平台不记账）
- 平台规则随时可能收紧；`createTime` 一旦改成服务端时钟，这套方案就整体失效
- 完整的风险提示与已知问题见两份使用文档的「风险提示」章节

## 仓库结构

```text
.
├── userscript/
│   ├── tobacco-mooc-fast.user.js                    # ⚡ 快速刷课
│   └── tobacco-mooc-unattended.user.js              # ▶ 无人值守
├── docs/
│   ├── tobacco-mooc-fast.additional-info.md         # ⚡ 发布页「附加说明」（使用/FAQ/风险）
│   └── tobacco-mooc-unattended.additional-info.md   # ▶ 发布页「附加说明」（使用/FAQ/风险）
├── assets/readme/
│   ├── hero.svg                         # 头图：两模式面板对照
│   ├── pacing.svg                       # 学时 / 真实时间曲线
│   └── flow.svg                         # 上报链路
├── scripts/
│   └── changelog.js                    # （已停用）原 CHANGELOG 生成器
├── CHANGELOG.md                        # 更新日志（静态存档）
├── .gitignore
├── README.md                           # 本文件：以原理为主
├── tests/
│   ├── runner.js                       # 零依赖测试入口（npm test）
│   ├── auth.test.js / authflow.test.js # 登录态与失败路径
│   ├── engine.test.js / noreport.test.js
│   └── subline.test.js                 # 副行文案与播放进度
└── docs/
    └── lessons-learned.md             # 账密换票、padding、token 边界等排坑记录
├── .github/workflows/
│   ├── userscript-tests.yml            # 4 矩阵 CI：语法检查 + npm test
│   ├── changelog.yml / live.yml / release.yml
```

两脚本共用同一套面板与引擎；零依赖回归测试在 `tests/`，用 `npm test` 运行。

真实账密联调、APP token 与网页 session 边界、双重 padding 等坑位与防呆见 [docs/lessons-learned.md](./docs/lessons-learned.md)。

两个 `.user.js` 是打包产物（单文件 IIFE，内部按 `// src/xxx.js` 分段），9 个模块完全共用：
`token` `constants` `util` `api` `engine` `lock` `guard` `panel` `routes`，
差异只在入口与播放器。

## 更新日志

`CHANGELOG.md` 为**静态存档**：记录了 0.0.1 至 0.0.24 的完整版本演进。仓库历史已于 2026-12-05 清理为单提交快照，自动生成机制（`scripts/changelog.js` + changelog 工作流）随之停用；此后的版本变更直接在发布页与提交说明中体现。

## 免责

仅供个人账号的学习进度管理与协议研究，不得用于代刷、售卖或商业用途。
使用产生的一切后果（含账号被风控、学时被撤销）由使用者自负。

**详细法律风险评估（含具体条文与判例指引）见 [docs/legal-risk-assessment.md](./docs/legal-risk-assessment.md)**——开发者、分发者、使用者三类角色的风险阶梯不同，务必阅读。
