# web 分支打磨审查清单（Web 控制台：React client + Express/Prisma server）

- 审查方式：两路并行代码审查（lane-1 = client/src 前端 8 文件；lane-2 = server/src 全部 + prisma schema）。
- 测试基线：分支无测试套件（根 tests/ 仅剩 __pycache__），验证以 `npm run build`（client tsc+vite / server tsc）为准；修复前后均 exit=0。
- 合规边界：审查确认引擎对考试(9)/问卷(12)/评估(13)一律显式跳过（engine.ts:103），未触碰自动作答。

## 发现与修复对照（client 18 条 + server 16 条）

### client（前端）

| # | 级别 | 位置 | 触发场景 | 处理 |
|---|------|------|----------|------|
| C-01 | 高 | Tasks.tsx / Schedule.tsx | `['schedule']` 被定时配置与日程表两个接口共用，串缓存后拨开关会把 undefined 的 hour/minute 写回后端 | ✅ Tasks 页改 `['engine-schedule']`（query+invalidate） |
| C-02 | 高 | api.ts / App.tsx / main.tsx | 会话过期后 `['me']` 缓存永不重取，壳内所有请求 401，用户无出口回登录页 | ✅ api.ts 401 统一钩子（me 自身除外防循环）+ main.tsx 注入作废 `['me']` |
| C-03 | 中 | App.tsx Shell | Menu 高亮用非响应式 `location.pathname`，路由变化不更新 | ✅ Shell 内改用 `useLocation()` |
| C-04 | 中 | Dashboard.tsx 解绑按钮 | 裸 async onClick 无错误处理/加载态/确认，误触即解绑且失败无提示 | ✅ 改 useMutation + Popconfirm 确认 |
| C-05 | 中 | Dashboard.tsx heat/hist/tasks | 三处查询错误被吞：热力图空白、下钻 Modal 空白、截止表把出错误报成"没有任务" | ✅ 各处补 isError Alert；emptyText 错误时显示错误信息 |
| C-06 | 中 | main.tsx retry | `failureCount < 1` 恒 false（首次失败已是 1），所有查询从不重试 | ✅ 改 `< 3`，AUTH/UNBOUND 仍提前 false |
| C-07 | 中 | App.tsx logout | 会话过期时点退出：401 被吞报"退出失败"，且不清缓存，用户看似还能用 | ✅ try/catch/finally：401 等效已退出，finally 统一作废缓存 |
| C-08 | 中 | Dashboard.tsx 倒计时 | 截止已过显示"剩 -3 小时"；不足 1 小时 round 成 0 | ✅ `left<=0` 显示「已过期」；`<1h` 显示「不足 1 小时」 |
| C-09 | 中 | sfx.ts / App.tsx | 首次手势发生在静音期时 once 预热被消耗，之后再开音效永远无声 | ✅ toggleSound 开启时立即 warmup()（点击即手势） |
| C-10 | 中 | Tasks.tsx 轮询 | 引擎运行中离开任务页轮询即停，完成音效/通知边沿丢失 | 📋 建议后续：把 engine 轮询提升到 Shell 层（涉及全局状态设计，行为取舍需确认） |
| C-11 | 低 | Dashboard.tsx | 未来日期热力格子可点击查询 /api/history | ✅ onClick/onKeyDown 跳过 `future` 格子 |
| C-12 | 低 | Tasks.tsx 列定义 | 两列共用 `key: 'act'`，React duplicate key 警告 | ✅ 详情列改 `key: 'detail'` |
| C-13 | 低 | Tasks.tsx CSV | 任务名以 `=+-@` 开头时 Excel/WPS 当公式执行（CSV injection） | ✅ esc 对首字符 `=+-@\t` 前置单引号（导出全集为有意设计，按钮文案已标明下载范围） |
| C-14 | 低 | Library.tsx | placeholderData 期间 isLoading 为 false，切换关键词瞬间显示旧结果无加载指示 | ✅ 加载判断补 `isPlaceholderData`（服务端截断问题见 S-04 修复） |
| C-15 | 低 | Schedule.tsx statusOf | start/end 均 null 的日程项落入「进行中」 | ✅ 无时间信息显示「—」 |
| C-16 | 低 | api.ts | fetch 无超时，后端挂起时查询无限 pending | ✅ `AbortSignal.timeout(30_000)` |
| C-17 | 低 | Tasks.tsx 日志滚动 | 依赖 `logs.length`，固定容量滚动窗口后不再滚底 | ✅ 依赖 logs 数组引用 |
| C-18 | 低 | sfx.ts / App.tsx | Safari 无痕模式 localStorage 访问抛 SecurityError 白屏 | ✅ try/catch 降级默认不静音 |

### server（后端）

| # | 级别 | 位置 | 触发场景 | 处理 |
|---|------|------|----------|------|
| S-01 | 高 | engine/runner.ts startRun | 检查 running 与置位之间隔着 `await platformToken`，并发双击/手动+定时同时到会各起一个引擎（顶号风暴+双 EngineRun） | ✅ running/startedAt 同步提前到任何 await 之前，凭据验证失败回滚 |
| S-02 | 中 | engine/scheduler.ts tick | "手动跑着今天算数"注释只 continue 不落 lastRunDay，手动跑结束仍在宽限窗口内时当天又被定时补跑一遍 | ⚠️ 行为变更（对齐注释语义）：continue 前落 lastRunDay，防重复消耗配额 |
| S-03 | 中 | service.ts personCourses | 只拉第 1 页（500 条），课程+专题超限后任务列表/已加入标记/必修截止静默缺课 | ✅ 加翻页循环（recordCount/空页终止，上限 10 页） |
| S-04 | 中 | index.ts / runner.ts | 进程重启后 `reason='running'` 的 EngineRun 永久悬挂；runs Map 对注销用户不回收 | ✅ 启动+关停时 updateMany 清扫悬挂行；Map 回收 📋 建议后续（需权衡完成后日志可见性） |
| S-05 | 中 | scheduler/service/api dayKey | 调度与日聚合依赖服务器本地时区，Docker 默认 UTC 时用户感知偏差最多一天 | 📋 建议后续：docker-compose 显式 TZ=Asia/Shanghai + 聚合统一 +8（涉及部署形态，需确认） |
| S-06 | 低 | routes/api.ts ICS uid | 平台返回的 id/bid 含换行可注入 VEVENT 行 | ✅ uid 过滤 `[^\w:-]` |
| S-07 | 低 | service.ts studyLogs/scheduleItems | 分页失败静默吞错，数据缺失伪装成"零学时" | ✅ 首页失败抛 PlatformError 走统一 502；后续页降级 + console.error |
| S-08 | 低 | app.ts 限流 | 高基数 IPv6 洪泛可挤掉正常用户计数；无账号维度锁定 | 📋 建议后续：按 /64 聚合 + username 维度计数（非阻断） |
| S-09 | 低 | auth/session.ts verifyPassword | 存储哈希损坏时 timingSafeEqual 抛异常，登录 500 而非 401 | ✅ 长度不等先返回 false |
| S-10 | 低 | routes/api.ts:238 | `limit=abc` 时 NaN 透传 Prisma take 抛错 502 | ✅ Number.isFinite 兜底 5 |
| S-11 | 低 | runner.ts runId 建行 | catch {} 全静默 | ✅ console.error |
| S-12 | 低 | index.ts shutdown | prisma.$disconnect 挂住进程不退出，二次 SIGINT 无效 | ✅ 二次信号强杀 + 5s 兜底退出 |
| S-13 | 低 | auth/routes.ts tokens Map | 平台 token 缓存无 TTL，仅靠 401 失效兜底 | 📋 建议后续：加时间戳过期 |
| S-14 | 低 | platform/client.ts | 全局 maxSockets:4 共享 agent，多用户并发时查询排队 | 📋 建议后续：规模上来再按用户拆 agent |
| S-15 | 低 | /api/tasks 等重端点 | 单次触发最多 ~30 个上游请求，脚本刷会放大平台负载 | 📋 建议后续：重端点按用户粗限流 |
| S-16 | — | prisma 两份 schema | 已核对逐字段一致，无漂移 | ✅ 无需改动 |

## 行为变更说明（2 处）

1. **S-02**：手动跑期间定时 tick 现在会落 lastRunDay——原代码与自身注释矛盾（注释说"今天算数"但行为是"结束后仍补跑"），取注释语义，避免当天重复运行消耗配额。
2. **C-08 / C-15**：过期的截止时间与无时间的日程项不再渲染误导性文案（"剩 -3 小时"/"进行中"）。

## 验证

- `npm run build`（client tsc+vite + server tsc）：exit=0，0 error，dist 产物齐全。
- `npx tsc --noEmit`（client/server 分开跑）均通过。
- 合规红线确认：考试/问卷/评估自动跳过逻辑未触碰（engine.ts:103）。
