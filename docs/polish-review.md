# tui 分支打磨审查清单（TUI 终端客户端）

- 审查方式：两路并行代码审查（lane-1 = mooc_tui.py + mooc_client.py 框架/交互层；lane-2 = mooc_auto_study.py + mooc_ws.py + mooc_api_login.py + mooc_tasks.py 学习/通信层）。
- 基线：pytest 全量通过（exit=0）；修复后复跑同样全量通过，含一处随行为变更更新的测试契约（见 L-07）。
- 约束：行为保持性修复优先；仅 4 处缺陷必须改变行为，均已注明。

## 发现与修复对照（20 条）

| # | 级别 | 位置（修复前行号） | 触发场景 | 处理 |
|---|------|--------------------|----------|------|
| L-01 | 高 | mooc_tui.py action_today（原 :977-979） | `hours_self()` 是同步 HTTP，直接在 UI 主线程调用会把整个界面冻住直到网络返回 | ✅ 已修：照 set_hours 模式挪进 worker（group=hours），计算与落盘回挪 `_today_apply` 回调 |
| L-02 | 高 | mooc_auto_study.py 修复循环（原 :748-755） | 修复路径构造 fake_section 时未带 `budget`/`stats`，绕过配额闸门，可无限跑 | ✅ 已修：fake_section 带剩余预算（budget 已扣 used_sec）与统计，并把已提交秒汇回 used_sec |
| L-03 | 高 | mooc_auto_study.py 配额判定（原 :612-625） | `rem<=0` 且本轮 `submitted==0` 时被当作「已学完等聚合」进入空轮询循环 | ⚠️ 行为变更：改为显式失败返回「时长已耗尽且本轮无推进——请次日重跑或换下一节」。原行为在配额满时会空转整轮循环 |
| L-04 | 中 | mooc_auto_study.py run_hours（原 :1125 附近） | 批量跑共享复核预算，但未像 run_todo 一样清零 wait_sync，逐课空等最长 20 分钟 | ✅ 已修：进入循环前 `saved_wait, self.wait_sync = self.wait_sync, 0` |
| L-05 | 中 | mooc_auto_study.py Heartbeat（原 :345/:276） | 心跳线程构造时固化 access_token，重登后旧 token 已失效，每次重连仍拼旧 token | ✅ 已修：Heartbeat 增加 token_fn 参数，重连前取最新令牌 |
| L-06 | 中 | mooc_ws.py _recv_exact（原 :102-109） | recv_text 超时若发生在半帧处，残留字节留在 self.buf，后续帧解析整体错位 | ✅ 已修：超时清空 buf 并抛 WSClosed，交由上层重连 |
| L-07 | 中 | mooc_api_login.py（原 :342-343）+ mooc_client.py _save | token 落盘为直接覆写，进程并发读可读到半截 JSON，触发无谓强制重登 | ✅ 已修：两处均改为 tmp + os.replace 原子写 |
| L-08 | 中 | mooc_auto_study.py hours_self（原 :891） | 接口返回非账本结构（鉴权失效等）时按 `{}` 处理，hourSelf 落 0，误报「已达标」 | ⚠️ 行为变更：非账本响应显式抛 RuntimeError；对应测试断言由「返回空 dict」改为「抛 RuntimeError」（tests/test_coverage_study2.py test_hours_self_returns_body） |
| L-09 | 中 | mooc_auto_study.py run_hours finally（原 :1198-1204） | 收尾读数失败被吞掉后账本不更新；KeyboardInterrupt 穿透 finally | ✅ 已修：读数失败用循环内最后已知读数（last_known）兜底落账，且 KeyboardInterrupt 不穿透 |
| L-10 | 中 | mooc_auto_study.py render_ics（原 :234） | ICS 截止日按 UTC `date.fromtimestamp` 换算，与本机构北京时间账期相差最多 8 小时 | ✅ 已修：按 UTC+8 换算 date |
| L-11 | 中 | mooc_auto_study.py doc 上报（原 :600-604/:652-656） | doc 上报复用小节级 session_uuid 作 singleMark，同一 uuid 跨多轮上报，易被判重 | ✅ 已修：doc 上报不再传小节级 uuid，singleMark 由 _commit_doc_enc 内部按轮新生成 |
| L-12 | 中 | mooc_tui.py _ensure_bot（原 :775-779） | check-then-set 无锁，入口分散在多个 worker（:873/:947/:1095），并发时可能创建两个 StudyBot | ✅ 已修：加 threading.Lock 双重检查 |
| L-13 | 中 | mooc_tui.py say 桥接（原 :140-142） | `query_one` 在 call_from_thread 的参数求值阶段于 worker 线程执行，App 退出/组件树重建瞬间抛 NoMatches 在后台线程炸出 | ✅ 已修：查询+写入整体放进 UI 线程回调体并 try 包裹 |
| L-14 | 中 | mooc_tui.py logs worker（原 :959） | group="io" 但未设 exclusive=True，可与刷新 worker 并发打接口 | ✅ 已修：exclusive=True |
| L-15 | 低 | mooc_tui.py action_quit（原 :841-855） | 只取消 ops 组，QR 扫码 worker 在默认组，退出后仍轮询 | ✅ 已修：补 cancel_group(self, "default") |
| L-16 | 低 | mooc_tui.py QRScreen.paint（原 :290-295） | 窄终端分支先写「二维码超出终端尺寸」再写「APP 扫码」，显示被后者覆盖且 last_title 不一致 | ✅ 已修：删去覆盖行，保留提示文案 |
| L-17 | 低 | mooc_tui.py input 分发（原 :1025-1035） | `input_mode == "qr"` 全文件无赋值入口，死分支；且 `_qr_flow(kind)` 签名不符，复活即 TypeError | ✅ 已修：删除死分支 |
| L-18 | 低 | mooc_tui.py SectionScreen（原 :361-390） | 复制自 StudyTUI 的 on_button_pressed/_sync_toolbar/on_resize 引用主界面属性，isinstance 守卫恒 False，整体死代码 | ✅ 已修：三个死方法删除（行为保持） |
| L-19 | 低 | mooc_tui.py 添加账号第二步（原 :1140） | 空密码直接通过，会把空密码写进 env 配置导致后续登录必败 | ✅ 已修：空值返回不推进步骤 |
| L-20 | 低 | mooc_client.py fresh_token 等 | 除 L-07 的原子写外无其他可修缺陷；client 层错误分类（网络 vs 鉴权）已经清晰 | ✅ 确认无需改动 |

## 行为变更说明（4 处）

1. **L-03**：配额满且无推进时从「静默空转」改为「显式失败提示」，用户可感知并次日重跑。
2. **L-08**：hours_self 对非账本响应从「按 0 继续（可能误报达标并提前退出）」改为「显式报错」。
3. 其余 18 处均为行为保持性修复（并发安全、资源清理、死代码、文案/显示一致性）。

## 验证

- `~/venvs/tui/bin/python -m pytest tests -q`：exit=0（全量通过，含 1 处契约更新）。
- `python3 -m py_compile` 五个改动文件全部通过。
