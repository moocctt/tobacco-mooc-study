# web 分支第二轮打磨审查清单

- 审查方式：两路并行复审（lane-1 = client/src；lane-2 = server/src + prisma + 部署文件）。
- 重点：第一轮修复自身引入的回归、覆盖率测试的质量、第一轮遗漏漏洞、上轮留档项逐条处理。
- 基线：web @ 5ed78e0，vitest 52 全绿 + `npm run build` exit=0；修复后同样全绿（vitest 52 / tsc 双工程 / build exit=0）。
- 合规边界：考试(9)/问卷(12)/评估(13) SKIP 守卫原样未动，本轮未触碰。

## 发现与修复对照（21 条 + 4 处测试/契约更新）

### client（lane-1）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| C2-01 | 中 | Dashboard.tsx 截止列 | C-08 修复留错文案：剩 20 小时显示「不足 1 小时」，紧急度夸大近 24 倍 | ✅ 改按小时粒度 `剩 N 小时`（d<1 分支） |
| C2-02 | 中 | Tasks.tsx 引擎边沿 | 引擎跑完只播音效/通知，不失效 `['tasks']`/`['hours']`/`['heatmap']`——用户盯日志页看完「全部完成」，任务表/总览仍是旧值 | ✅ 边沿处统一失效三组缓存 |
| C2-03 | 中 | App.tsx useMe | `retry:false` 对所有错误生效：瞬时网络错误/超时也把有效会话用户弹回登录页 | ✅ 改函数式重试：仅 AUTH 不重试，其余重试 2 次 |
| C2-04 | 中 | Library.tsx | 课程库检索 >20 条静默截断：服务端按页返回且支持 page，前端从不传 page | ✅ 加 Pagination：page 入 state/queryKey/URL，关键词/类型变化回第 1 页（C-14 落地） |
| C2-05 | 低 | App.tsx logout | `catch {}` 吞掉的不只是 401：网络失败时也报「已退出」并作废缓存，把没退出的用户弹去登录页 | ✅ 401 静默退出；网络失败如实提示、留在壳内 |
| C2-06 | 低 | main.tsx retry | retry<3 连带后果：重端点最坏 ≈100s 无反馈（3×30s 超时+退避）；每次查询最多 3 遍上游放大 | 📋 记档：重端点限流（S-15）落地后放大已被约束；超时降级留待后续 |
| C2-07 | 低 | Tasks.tsx CSV | 导出全集与界面筛选不一致，按钮文案未标明范围 | ✅ 按钮 title 注明「导出全部任务（不受搜索/筛选影响）」 |
| C2-08 | 低 | Schedule.tsx statusOf | start 已过、end 为 null（考试/调研常见）恒显「进行中」 | ⚠️ 行为变更：显示「已开始（无结束时间）」 |

### server（lane-2）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| S2-01 | P2 | runner.ts stopRun | 启动窗口（startRun 200 后、engine 建立前的平台登录最长 20s）内 stop 返回「没有运行中任务」，与 status 的 running:true 自相矛盾 | ✅ RunState 加 stopPending：engine 未建时记下意图，建好后立即 stop |
| S2-02 | P2 | runner.ts 回滚路径 | 凭据失败回滚先 await DB 再复位 running：DB 慢时用户重试吃 409；engine 残影未清 | ✅ 同步复位前置（running/startedAt/engine），DB 收尾 fire-and-forget |
| S2-03 | P2 | index.ts | 启动清扫未 await 即接受请求：清扫 updateMany 可能误标首笔运行行 | ✅ 清扫完成后再启动调度器 |
| S2-04 | P2 | scheduler.ts 宽限窗口 | 不跨午夜：23:50 的排程在 00:05 tick 永不补跑 | ✅ `delta = (minutesNow < due ? 1440 : 0) + minutesNow - due` 归一 |
| S2-05 | P2 | scheduler.ts lastRunDay | 先落 lastRunDay 后 startRun 失败 → 当天定时运行零产出消失 | ⚠️ 行为变更：失败（非「已在运行中」）回滚 lastRunDay=null，宽限窗口内重试 |
| S2-06 | P2 | engine.ts + runner.ts | EngineRun.submitted 只记最后一小节（state.submitted 每小节清零），运行历史严重低估 | ✅ state 加 totalSubmitted run 级累计，落库读它 |
| S2-07 | P2 | service.ts studyLogs/scheduleItems | 两处覆盖缺口：后续页 auth 错误落入降级分支（不触发重登）；page 1 返回非 200（body null）不抛错 → 静默零数据 | ✅ auth PlatformError 穿透；page 1 非 200 显式抛错 |
| S2-08 | P2 | service.ts personCourses | 首页失败返回 `[]`，前端渲染「没有任务」——与 S-07 修复理由自相矛盾 | ⚠️ 行为变更：首页失败抛 PlatformError 走 502；对应测试契约同步更新 |
| S2-09 | P2 | service.ts personCourses | recordCount 缺失（num(undefined)=0）时 `seen.size >= 0` 恒真 → 满页也 break，>500 门静默截断 | ✅ 该终止条件仅在 `total > 0` 时启用 |
| S2-10 | P2 | engine.ts undoneTasks | seen 跨 businessType 共享，而 recordCount 是单 bt 口径 → 提前断页漏任务 | ✅ 每 bt 独立 seen；recordCount 终止同加 `total > 0` 守卫 |
| S2-11 | P2 | app.ts 错误兜底 | 畸形 JSON 请求（express 自带 400 属性）被兜成 500 | ✅ `entity.parse.failed`/status 400 → 返 400 |
| S2-12 | P2 | app.ts | 无 frame 防护头：控制台含启动引擎/解绑等点击型操作，可被 iframe 套壳 | ✅ `X-Frame-Options: DENY` 中间件 |
| S2-13 | P2 | server/tests | runner.ts 零测试覆盖（第一轮风险最高的 startRun 占位/回滚/stop 窗口无用例）；buildIcs 组合契约只靠 mock 后人眼 | 📋 建议后续：补 startRun 并发/回滚/stop 窗口用例（mock prisma + platformToken） |

## 上轮留档项处理结论（本轮落地 5 项，S-14 维持）

| # | 结论 |
|---|------|
| C-10 | ✅ 落地：engine 状态轮询提升到 Shell（同 key 共享缓存，空闲不轮询），边沿音效/通知/失效全部上移；EnginePanel 保持原样 |
| C-14 | ✅ 落地：Library 前端分页（C2-04） |
| S-05 | ✅ 落地：docker-compose app 服务加 `TZ: Asia/Shanghai` + Dockerfile `apk add tzdata`（alpine 无 tzdata 时 musl 按 UTC 解释时区名——最易踩的坑）；代码不改，调度/聚合/ICS 三处自然一致 |
| S-08 | ✅ 落地：IPv6 按 /64 聚合（前 4 组 hextet）+ 登录/注册按 IP+用户名 二级计数（失败 10 次/15min 封禁该组合） |
| S-13 | ✅ 落地：平台令牌惰性 TTL 6h；两条硬约束——引擎运行中用户不失效（runner 注入 setEngineRunningCheck）、重登走现有 in-flight 去重 |
| S-14 | 维持现状：单实例小规模下 maxSockets:4 不阻塞；将来按用户拆 agent 或调大（代价是平台频控 90903 风险），已留档 |
| S-15 | ✅ 落地：重端点（tasks/library/ics/joined/heatmap/history/hours）按用户滑动窗 10 次/分钟，超限 429 |

## 行为变更说明（4 处）

1. **S2-05**：定时启动失败回滚 lastRunDay——失败不消耗当天，宽限窗口内重试（上限 30 分钟内逐分钟）。
2. **S2-08**：personCourses 首页失败从「返回空数组」改为「抛错走 502」——数据缺失不再伪装成「没有任务」；测试契约同步更新。
3. **S2-12/C2-08**：无结束时间的已开始日程显示「已开始（无结束时间）」；新增 429 限流响应（S-08/S-15）。
4. **S-13**：平台令牌 6 小时惰性过期——运行中用户豁免。

## 验证

- `npx vitest run`：7 文件 52 测试全绿（含更新的 person-courses 首页失败契约、api-routes mock 补 setEngineRunningCheck）。
- `npm run build`：exit=0（client tsc+vite + server tsc，0 error）。
- 合规红线确认：引擎对考试/问卷/评估的 SKIP 守卫原样未动。
