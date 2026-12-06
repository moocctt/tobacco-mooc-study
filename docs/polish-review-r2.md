# tui 分支第二轮打磨审查清单

- 审查方式：两路并行复审（lane-1 = mooc_tui.py + mooc_client.py；lane-2 = mooc_auto_study.py / mooc_ws.py / mooc_api_login.py / mooc_tasks.py + 本轮新增测试文件）。
- 重点：第一轮修复自身引入的回归、第一轮遗漏的边界条件、新增测试的质量缺陷。
- 基线：tui @ a39eaa0，pytest 264 全绿；修复后 pytest 全绿 + tmux E2E 30/30（E2E 需在 tui venv 下运行：系统 python3 缺 textual，`PATH=~/venvs/tui/bin:$PATH bash tests/tmux_e2e.sh`）。
- 真实环境验证：账密登录 → token 落盘 → 学时读回链路真实平台通过（只登录+读数，未触发学习上报）。

## 发现与修复对照（26 条）

### 第一轮修复自身引入的问题（复审重点）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| R2-01 | P1 | mooc_auto_study.py run_hours | L-04 修复把 wait_sync 清零后从不恢复：跑过一次「今日学时」后，TUI 会话内后续所有课程复核等待（2-18 分钟）永久丢失 | ✅ 清零移入 try、finally 统一恢复（任何退出路径） |
| R2-02 | P1 | mooc_auto_study.py 修复循环 | 修复段无异常保护：异常炸出 run_course 时 report 不回填，run_hours 配额记账漏计已提交秒数（重复给额度） | ✅ 逐节 try/except（BotStopped/QuotaExhausted 穿透），失败记 ⏳ 继续 |
| R2-03 | P1 | mooc_auto_study.py 账本兜底 | 收尾读数失败 + last_known=None 时账本落 0，同日重跑重复给额度；base=0 起始落账被守卫拦掉，账本无基准 | ✅ 兜底改 `max(last_known, base + local_sec/3600)`；record 守卫只拒 None（hourSelf=0 允许注册基线） |
| R2-04 | P1 | tests/test_logic.py + test_coverage_study2.py | run_hours 用例写真实 `data/today_used.json`：污染开发者当日账本且用例间顺序依赖 | ✅ 两文件加 autouse TOBACCO_HOME=tmp_path 隔离 |
| R2-05 | 中 | mooc_tui.py _ensure_bot | 第一轮加的锁本身懒初始化（hasattr 竞态），首建仍可双 bot | ✅ 锁移入 __init__ 构造期创建 |
| R2-06 | 中 | mooc_tui.py _today_apply | 学时读数失败按 got=0 继续算缺口 → 误报「✅ 今天不用再学」 | ✅ 读数失败直接 return 并提示，不再继续 |
| R2-07 | 中 | mooc_tui.py action_today/_today_apply | 请求在途期间切号：旧账号的缺口口径打到新账号的 bot 上执行 run_hours | ✅ worker 捕获当前账号，_today_apply 比对不一致即作废并提示重按 |
| R2-08 | P2 | mooc_ws.py / 心跳层 | L-06 修复把「空闲超时」也当 WSClosed 抛出，但心跳层不重连、同连接继续 PING——契约自相矛盾 | ✅ recv_text 区分：未消费任何字节的纯空闲超时原样抛 socket.timeout（节奏不变）；半帧残留才弃连接。心跳层 WSClosed 上抛走重连。按「本轮消费字节数」判定半帧（帧头可能已出 buf） |

### 第一轮遗漏的逻辑漏洞

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| R2-09 | 中 | mooc_auto_study.py 账本 | today_used.json 单文件不分账号：切号后 `last − base` 口径互相污染（夹成 0 或虚高） | ⚠️ 行为变更：账本按账号分文件 `today_used.<user>.json`（旧文件一次性弃用，损失仅当日部分记账） |
| R2-10 | 中 | mooc_tui.py 输入收尾 | 隐藏后的输入框仍持焦点：切号/加号后的自动刷新被 `_typing()` 闸门吞掉，界面显示新账号名但数据是旧的 | ✅ 切号/添加成功分支统一 `blur()` 后再刷新；tmux E2E 30/30 确认无回归（此前失败为环境缺 textual，非代码问题） |
| R2-11 | 中 | mooc_tui.py QR 流程 | QR 屏 Esc 关屏后 busy 卡死（两路最长 ~165s），期间所有动作被拦、无中止通道 | ✅ Esc 置 `_qr_aborted` + stop Event + busy 立即复位；迟到成功按放弃处理不切号 |
| R2-12 | 中 | mooc_api_login.py qr_login | 双路扫码一路成功后另一路不收手（轮询循环无 stop 检查），成功回调被拖延至 ~165s | ✅ qr_login/qr_login_both 接受 stop Event，轮询间隙与换码前检查；一路成功 stop.set() 另一路立刻返回 |
| R2-13 | 中 | mooc_client.py fresh_token | 双 401 并发重登两次（单会话互顶必有一个作废）；账号被删后 `next()` 抛 StopIteration 报错不可读 | ✅ 重登加互斥锁+拿锁后双检；账号缺失显式 SystemExit 可读提示 |
| R2-14 | 低 | mooc_client.py api() | 每次调用新建 Session 不 close（库内循环积压连接） | ✅ try/finally 显式 close |
| R2-15 | 低 | mooc_tui.py say 桥接 | 吞错范围过大且日志无声丢失 | ✅ 吞错时退写 `_log_buffer` 内存缓冲保底 |
| R2-16 | 低 | mooc_client/api_login token tmp | tmp 文件名仅含 pid：同进程双线程（双路扫码均成功）并发写同一 token 文件互截 | ✅ tmp 名追加 `threading.get_ident()` |
| R2-17 | 低 | mooc_tui.py SectionScreen._fill | 详情屏 Esc 后迟到回调 query_one 抛 NoMatches，二次回调无兜底刷屏 | ✅ 对齐 append_log 包裹 |
| R2-18 | 低 | mooc_tui.py 添加账号 | 空值 `return False` 后半途状态悬挂（掩码输入框/input_mode） | ✅ 失败前复位 input_mode/password |

### 学习/任务层遗漏

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| R2-19 | P2 | mooc_auto_study.py fake_section | 预算耗尽时每个回退小节仍先调一次 `_start` 白建服务端日志；`st.get("sent")` 是全库无此键的死键；修复段不透传 partial | ✅ 预算检查前置到首节 _start 之前；删 sent；修复段透传 partial |
| R2-20 | P2 | mooc_tasks.py + course_logs + search_courses | 三处分页：recordCount 缺失/改名时静默只取第 1 页 | ✅ recordCount 有效时按其翻页；缺失时按页满启发式续页（防静默截断） |
| R2-21 | P2 | mooc_tasks.py print_subject | 完成判定漏 finishStatus=4（与引擎 DONE_FINISH={2,4} 同源） | ✅ `fin in (2, 4)` |

### 新增测试本身的缺陷

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| R2-22 | P2 | tests/test_coverage_study2.py | run_hours↔run_course 的 budget/report 接线零覆盖（桩函数吞掉 kwargs，参数传错照样绿） | ✅ 新增接线用例：断言 budget>0、report 回填、结束后 wait_sync 恢复 600（锁死 R2-01 回归） |
| R2-23 | P2 | tests/test_tui_logic.py | 排序测试断言是恒真式（同输入排两次必相等），未测任何排序语义 | ✅ 补语义断言：必修优先模式必修行排最前 |
| R2-24 | P2 | tests/test_ws_frames.py | 半帧超时用例只覆盖单侧；空闲超时新契约无用例 | ✅ 补 idle timeout 用例（未消费字节 → socket.timeout 原样上抛） |
| R2-25 | 报备 | tests | ① Heartbeat token_fn 重连取新令牌无测试；② FakeSocket 抛裸 TimeoutError 依赖 py≥3.10 别名（CI 3.10/3.12 没问题，本地 3.9 会假红） | 📋 建议后续：token_fn 重连用例；FakeSocket 改抛 socket.timeout |
| R2-26 | 报备 | tests/fake_tui_app.py 等 | QR 假实现签名与真实 qr_login_both 新增 stop 形参对齐（4 处） | ✅ 已同步更新 |

## 行为变更说明（3 处）

1. **R2-09**：账本按账号分文件——修复跨账号配额口径污染，旧 `today_used.json` 一次性弃用（损失仅当日部分记账）。
2. **R2-03**：record_today_hours 守卫从「≤0 拒绝」改为「仅拒 None」——base=0 的首用账号可正常注册基线。
3. **R2-20**：三处分页在 recordCount 缺失时改为页满启发式续页——接口字段改名/缺失不再静默截断。

## 验证

- `~/venvs/tui/bin/python -m pytest tests -q`：全绿（264+ 用例，含新增接线/idle-timeout 用例与隔离修复）。
- `PATH=~/venvs/tui/bin:$PATH bash tests/tmux_e2e.sh`：30/30 通过（需 venv python，系统 python3 缺 textual 属环境问题）。
- 真实平台登录+读数链路验证通过（未触发学习上报）。
