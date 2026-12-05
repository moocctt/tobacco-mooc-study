# extension 分支打磨审查清单（2026-12-05）

> 四路并行只读审查（页面自动化 / API+加密 / MV3 后台 / console 页面）汇总，共 38 条发现。
> 状态标注：✅已修 ｜ 🔧本轮修复 ｜ 📋建议后续 ｜ ⚠️需产品决策。
> 基线：37 文件 / 252 测试全绿（打磨前）。

## content/mooc-content.js（页面自动化主循环）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| C1 | 高 | `driveOnce` 无重入保护：2s interval 与 play/ended 监听并发触发，函数内多个 await，重试额度被并发烧光、`clickSection` 双击 | ✅已修（driving 标志 + try/finally） |
| C2 | 高 | 无滚动内容课件 `!host` 超时路径不递增 `docFail` → 专题页↔课件页无限往返 | ✅已修（超时路径递增 docFail） |
| C3 | 高 | `docSkip` 记账键借 `pendingRid`：直连进入的课程记空键/记错课 | ✅已修（统一用当前小节 id） |
| C4 | 中 | `mine` 兜底下标错位误判 + `playingIdx` 跨课程不重置 | 🔧已修（resetTick 清 playingIdx；下标兜底问题列入后续） |
| C5 | 中 | `AUTOPILOT_COURSE_DONE` 重复发送 → 队列多弹跳课；发送失败无兜底 | 🔧已修（background 按 courseId 15s 去重） |
| C6 | 中 | 专题页列表重载额度（6 次）被跨课程往返白耗，提前永久停摆 | 🔧已修（hash 变化重置 subjReloadAt） |
| C7 | 中 | 值守 tab pinned+muted 后台化，2s 定时器被浏览器节流，时间窗成倍拉长 | 📋建议后续（感知节流改造较大） |
| C8 | 低 | `ensurePlay` 对在播视频先点切换键制造暂停抖动 | ✅已修（在播早退） |
| C9 | 低 | 登录墙文本启发式可能误停值守 | 📋建议后续（结合 saw401 二次确认） |
| C10 | 低 | `probeLibraryTypes` 把探针失败类型当可用持久化 | 📋建议后续 |

## lib/api.js + lib/platform.js + lib/crypto.js（协议与加密层）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| A1 | 高 | `login()`/`profileFrom()` fetch 无超时：挂起连接把 `state.busy` 永久卡死，所有 /api/run 409 | 🔧待修（本轮） |
| A2 | 高 | `DELETE /api/accounts/<key>` 不写墓碑不删保管箱，flushTokens 复活已删令牌 | 🔧待修（本轮） |
| A3 | 高 | `reLoginFails` 重加账号后不重置：首次 401 直接删新密码，用户陷入移除/重加循环 | 🔧待修（本轮） |
| A4 | 中 | 并发 401 无 single-flight，两客户端互相作废令牌 | 📋建议后续 |
| A5 | 中 | HTTP 200 + 字符串 errorCode 遗漏：假提交计为已提交 | 🔧待修（本轮） |
| A6 | 中 | 心跳 WebSocket URL 用启动时令牌快照，reLogin 后死令牌无限重连 | 🔧待修（本轮） |
| A7 | 中 | 队额误判启发式：2 次相同 rem 即抛配额满终止整场 | 🔧待修（本轮，补测一次） |
| A8 | 中 | `decField` 无 PKCS#7 填充校验（当前无调用方） | 🔧待修（本轮） |

## background.js + lib/core + deadline + manifest（MV3 后台）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| B1 | 高 | `tab.url` 可见性依赖从未请求的可选 host 权限：复用/着陆/一键值守整体静默失效 | ⚠️需产品决策（权限模型：activeTab vs 运行时 permissions.request） |
| B2 | 高 | `AP.queue` 读-改-写无并发保护 → 静默跳课 | 🔧已修（COURSE_DONE 按 courseId 去重，消除重复触发源） |
| B3 | 高 | TICK 无条件 `apOn:true` + 抢占 `AP.tab` → 幽灵值守徽章/无辜标签页被导航 | 🔧待修（本轮） |
| B4 | 中 | `new URLPattern` 无特性守卫 + manifest 缺 minimum_chrome_version | 🔧待修（本轮） |
| B5 | 中 | `fromConsole` 子串判定可被 pushState 伪造 | 🔧待修（本轮） |
| B6 | 中 | 队列元素 url 为空时值守卡死 | 🔧待修（本轮） |
| B7 | 中 | `endTime` 未归一化，截止提醒可能漏报 | 🔧待修（本轮） |
| B8 | 中 | `TOKEN_CAPTURE` activeKey 回退归属任意 | 📋建议后续 |
| B9 | 中 | `maybeRefreshChromeUi` 节流在绘制前置位，UI 可陈旧 60s | 📋建议后续 |
| B10 | 低 | `paintChromeUi` due-badge 分支缺 seq 复查 | 📋建议后续 |

## console/（控制台页面）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| V1 | 高 | 官网令牌自动导入第二次起永远失效（`importWatcherStarted` 一次性标志不复位） | 🔧待修（本轮） |
| V2 | 中 | 任务页类型筛选下拉与过滤条件脱节（状态残留） | 🔧待修（本轮） |
| V3 | 中 | 概览页值守状态 2s 轮询离开页面后不停止（定时器泄漏） | 🔧待修（本轮） |
| V4 | 中 | 登录二维码「刷新」不终止旧轮询循环，N 次点击 N 个并发循环 | 🔧待修（本轮） |
| V5 | 中 | 课程库封面加载失败兜底为破图；URL 未校验；failedCovers 无上限 | 🔧待修（本轮） |
| V6 | 中 | 设置页令牌状态标签不随 needLogin/时间刷新 | 🔧待修（本轮） |
| V7 | 中 | 补齐学时弹窗输入无格式校验，失败前已有成功假象 | 🔧待修（本轮） |
| V8 | 中 | 今日额度空输入静默存 0；缓存输入框显示过期值 | 🔧待修（本轮） |
| V9 | 中 | 专题小节缺 resource_id 时钻取报生硬错误 | 🔧待修（本轮） |
