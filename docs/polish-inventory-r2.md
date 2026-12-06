# extension 分支第二轮打磨审查清单

- 审查方式：两路并行复审（lane-1 = content/mooc-content.js + background.js；lane-2 = console/ + lib/ + scripts/ + tests/）。
- 基线：extension @ c40cf74，vitest **272 全绿**（40 文件）；修复后仍 272 全绿 + `node --check` 全部改动 JS 语法通过。
- 重要：审查期间主会话已独立落地 4 项上轮留档（C10/B9/B8/A4 初版），两路均按改后代码复核并给出追修点。
- 合规边界：考试/真实作答不碰，不做破解增强；所有建议仅涉及播放/记账/状态机/渲染健壮性。

## 发现与修复对照（lane-1：15 条）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| X2-01 | 高 | content `finishCourse` | 专题详情页 `COURSE_ID()` 为空串，用 `done:` 空键记账 → 第二门专题被误判已完成，队列永久停滞、15s 去重也失效 | ✅ 用专题 id 作 key（无 id 直接返回），消息 `courseId` 同步用 key |
| X2-02 | 高 | content `ensurePlay` | C8 在播早退把缓冲停顿（paused=false 但时间不前进）的唯一重拉手段也关掉，状态文案还骗人 | ✅ 加 `{force:true}` 选项，停顿分支强制重拉，在播早退仅防抖动 |
| X2-03 | 中 | content `fetchProgress` | 平台接口半开无超时 → `driving` 永真、2s 循环全空转、静默死锁 | ✅ 两处 fetch 加 `AbortSignal.timeout(8000)` |
| X2-04 | 中 | content `saw401` | 只置位不复位，且平台自己续期不触发 storage 事件 → 一次瞬时 401 停到页面重载 | ✅ 成功回读后清 saw401（计数方案留档） |
| X2-05 | 中 | content `visible()` | `offsetParent` 对 `position:fixed` 恒 null → 固定定位登录浮层/底栏按钮被判不可见，点击失败死循环 | ✅ 改 `getClientRects()` + computedStyle 判据 |
| X2-06 | 中 | content `subjReloads` | 额度 per-tab 终身累计，跨会话不清 → 6 次后专题页永久复读「等待列表」 | ✅ 新值守清零；额度耗尽给可辨识失败态 |
| X2-07 | 中 | background/content C7 | pinned+muted 后台化被 timer 节流（2s→1min），sleep/ended 也被拉长；无看门狗 | 📋 留档：需新增 alarm↔content 消息通道 + statusAt 看门狗（新消息类型 + 状态写入，改动面大），本轮只做 M1 超时兜底 |
| X2-08 | 中 | content `docSkip` | 小节页按知识 id、专题页按 resource-id 记跳过，两者不同源时来回空跳 | 📋 留档：需先确认两 id 等价性（平台未钉死），不改以免引入新死循环 |
| X2-09 | 低 | background `AUTOPILOT_COURSE_DONE` | 15s 去重烧在归属校验之前，非属主消息可卡死属主队列 | ✅ 归属校验通过后才占位 + 清理过期表项 |
| X2-10 | 低 | background B9 尾沿 | 节流丢弃的刷新永不补绘（60s 窗口内 onActivated 必丢） | ✅ 补尾沿定时器 |
| X2-11 | 低 | background B8 新面 | 无 activeKey 时不猜账号但仍每 30s 写明文令牌副本 | ✅ 改为「存在任何令牌即跳过」 |
| X2-12 | 低 | background `landedOn` | 读不到 tab.url（B1 权限未决）时两轮 12s 全废并新开 pinned 页 | ✅ 无 url 视为已着陆，不再重复导航/开新页 |
| X2-13 | 低 | actions C10 新面 | 任一类型永久探不通时每次进课程库都重探 12 个接口 | 📋 留档：串行重试一次仍失败可返回已知 ok 集合，收益小 |
| X2-14 | 低 | background TICK | AP.status 在 watched 里 + TICK 每 2s 写 status → 双份绘制、SW 无法空闲回收 | 📋 留档：去掉 AP.status 监听需 TICK 承担全部 badge 语义，需回归 |
| X2-15 | 低 | tests | content/background 零自动化覆盖（8 条修复全靠通读） | 📋 留档：可 node 化的纯函数补单测 + 产物内联副本一致性断言 |

## 发现与修复对照（lane-2：17 条）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| X2-16 | P1 | console views/tasks.js + settings.js | 「只含 tab 名」的指纹让主体首帧后永不刷新——第一轮 V2/V5/V6/V9 全落进不可达分支 | ✅ 分离外壳与内容：仅换 tab 重建外壳，内容每次交给内层带指纹的渲染函数 |
| X2-17 | P1 | console views/home.js | `viewHost` 永远 isConnected，2s 轮询跨路由不停，概览 DOM 会灌进任务页 | ✅ 按 `route==='report'` 守卫渲染与轮询回调 |
| X2-18 | P1 | manifest.json | `minimum_chrome_version:106` 但 console 用 Popover API（114/117）且无特性守卫 → 106–113 抽屉/日志整体抛错 | ✅ 抬到 117（不降级，避免两套 UI 路径） |
| X2-19 | P1 | lib/api.js A4 初版 | single-flight 只覆盖「同一瞬间」并发；错开一个 tick 的 401 仍二次登录作废对方令牌 | ✅ 重登/换发入口加 stale-token 比对：令牌已被换过则直接复用，不再登录 |
| X2-20 | 中 | lib/api.js 墓碑 | 登出后 5min 内重登会被 `flushTokens` 从 vault 删掉新令牌，重启丢登录态 | ✅ 三处登录成功点清墓碑 |
| X2-21 | 中 | overlays.js 补学时 | 无格式校验，NaN 一路流进平台循环盲跑课程 | ✅ 入口正则校验 + toast |
| X2-22 | 中 | overlays.js V9 | 专题小节缺 resource_id 时钻取报生硬错误（第一轮未落地） | 📋 留档：需区分「无资源 id」与「钻取失败」的文案契约 |
| X2-23 | 中 | platform.js A5 | 40909 非 200 分支仍严格相等，字符串码漏判直接放弃小节 | ✅ 统一 `Number(errorCode)===40909` |
| X2-24 | 中 | platform.js A6 长跑 | ensureFresh 另走 login 路径，值守心跳拿旧令牌 | 📋 留档：构造函数加 tokenGetter 的统一改造面较大 |
| X2-25 | 中 | console/ui.js 备份导入 | runs 缺 label 时 `r.label.length` TypeError，且持久化后每次启动崩 | ✅ runChip 用 `String(r.label||'(未命名)')` |
| X2-26 | 中 | console/login.js V4 残留 | 刷新后旧二维码轮询跑完当前 TTL，还把新码 note 改成过期 | ✅ 内层 while 每个 await 后查代际 |
| X2-27 | 中 | lib/crypto.js A8 | PKCS#7 只验末字节范围，填充段不一致静默产出垃圾 | ✅ 整段逐字节一致性校验 |
| X2-28 | 中 | vitest 覆盖配置 | 配了 coverage 但无脚本生成、无阈值、include 含无法触达的大文件，数字会误导 | ✅ 加 `test:coverage`，排除 vendor/content/background，分层阈值（lib 80% / scripts/lib 95%），测试匹配含 .mjs |
| X2-29 | 低 | console failedCovers/failedAvatars | 无上限 Set 可无限增长 | ✅ 加 300 上限 |
| X2-30 | 低 | scripts/lib zip-text | 与 zip-manifest 重复中央目录遍历且无生产调用方 | 📋 留档：抽出共用遍历函数或删除死模块，收益小 |
| X2-31 | 低 | 发布链路文档 | `submit.mjs` 不存在、AMO api/v4/v5 漂移 | 📋 留档：纯文档，本轮不改（不触碰发布脚本） |
| X2-32 | 中 | platform.js profileFrom | 吞网络异常，导入令牌把网络问题报成 401 | 📋 留档：需区分错误类型并调整 adopt-session 状态码（涉及 API 契约） |

## 补充：第一轮遗留项 A7（配额误判）与留档项结论

- **A7**：现有「连续 2 次 rem 不降 → sleep 5s → 第 3 次抛 QuotaExhausted」会把平台偶发缓存升级成整场停摆；新增测试只钉住现状。修复需改熔断契约（改「submitted===0 连续 3 次」）并回归全链路，属**产品/行为决策**，本轮不动，留档。
- 本轮已独立落地 4 项上轮留档：**C10**（探针失败类型不写可用缓存）、**B9**（绘制时打点 + 排队 timer）、**B8**（不猜账号 + 不写明文副本）、**A4 初版**（single-flight），并经复审补出 X2-13/X2-10/X2-11/X2-19 四个追修点。

## 行为变更说明（3 处）

1. **X2-18**：`minimum_chrome_version` 106 → 117（Chrome 106–113 不再可安装）。
2. **X2-19**：401 重登前比对 stale token——已被别人换过就不再登录。
3. **X2-01/X2-02**：专题完成记账键由空串改专题 id；缓冲停顿强制重拉（原先在播早退导致永久卡住）。

## 验证

- `npx vitest run`：40 文件 **272 测试全绿**。
- `node --check`（background/api/crypto/login/overlays）+ `vm.Script`（content 产物）：语法通过。
- 合规红线：未触碰考试/真实作答相关逻辑。
