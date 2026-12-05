# skill 分支打磨审查清单（2026-12-05）

> 两路并行只读审查（API/任务/登录 + 学习/业务/年度报告）汇总，共 20 条发现。
> 状态标注：✅已修 ｜ 📋建议后续。基线：pytest 79 passed（打磨前与打磨后均全绿）。

## scripts/dual_login.py + scripts/mooc_api.py（双码登录与协议层）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| D1 | 高 | dual_login APP 通道跨会话轮询：uuid 与 cookie 会话绑定（项目实测盘口），借 mw 会话轮询 ma 的 uuid 永远查不到状态 → APP 通道静默失效 | ✅已修（双实例轮询：微信用 mw、APP 用 ma，各自在自己会话上探测/换票） |
| D2 | 中 | 900001（登录过于频繁/限流）被归为瞬时错误 + 换票 3 连发 → 重试放大触发频率限制恶性循环 | ✅已修（移出 TRANSIENT_ERRORS；exchange_wechat 对 900001/90907 直接 break 不重试） |
| D3 | 低 | 单通道取码失败时丢弃另一通道已成功且已登记的二维码，空烧一轮配额 | ✅已修（单通道失败展示成功一侧并照常轮询） |
| D4 | 低 | exchange_wechat 对 90907（连续失败后频率限制）仍重试 3 次 | ✅已修（与 D2 同批：限流码 break 不重试） |

## scripts/mooc_tasks.py + scripts/tobacco.py（任务库与导入）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| T1 | 中 | build_payload `except Exception` 吞 AuthExpired，破坏 401 fail-fast 契约（退出码 2 通道） | ✅已修（AuthExpired 前置重抛） |
| T2 | 中 | 任务去重键退化为 title 单字段（class_name 恒空）：同名不同 businessId 的任务互相合并覆盖 | ✅已修（normalize 输出稳定 id=`bt{bt}:{bid}`，tobacco 优先采用；再导入幂等） |
| T3 | 中 | scope=active 对班级失去时间过滤：已结束班级仍被导入排期（列表接口 endTime 恒 null） | ✅已修（详情回填后按 end 二次过滤，meta 记 dropped_class_ended） |
| T4 | 低 | fetch_tasks recordCount 为 null/字符串时 TypeError | ✅已修（int() 归一 + 防御回退 len(items)） |
| T5 | 低 | 会话文件并发写共享固定 .tmp 名，可互相截断固化半截 JSON | ✅已修（tmp 名掺 pid） |
| T6 | 低 | _safe_out 按文件名全局拦截，数据目录之外的合法导出被误伤 | ✅已修（黑名单限定在数据目录内） |
| T7 | 低 | login_password 异常分类注释与 _get 实际行为不符（401 走 AuthExpired 非 SystemExit） | ✅已修（except AuthExpired 分支 + 注释对齐） |

## scripts/mooc_study.py + scripts/tobacco.py + scripts/mooc_annual.py（学习与业务层）

| # | 级别 | 发现 | 状态 |
| :-- | :-- | :-- | :-- |
| S1 | 中 | 逐课循环里 net_hours 未捕获异常：提交学时后整个进程带栈崩溃，无 RESULT 行无收尾记账 | ✅已修（与入口/收尾同口径的 try/except，失败按 None 继续） |
| S2 | 中 | QuotaExhausted 熔断时被中断课程已提交秒数不落本地账本：同日重跑额度偏松 | ✅已修（run_course 熔断时回填 report.submitted_sec；调用方补记本地账本；report=None 时守卫） |
| S3 | 中 | platform_today_hours 的 courselog 只取第一页（200 条/天）：今日已学低估 → today 额度偏松 | ✅已修（按页翻满 200 终止，recordCount 缺失也能终止） |
| S4 | 中 | _today_capacity 的 except Exception 接不住 load_profile 的 SystemExit：profile 损坏时 --today 完全不可用 | ✅已修（except SystemExit 兜底默认档） |
| S5 | 中 | plan --json --out：含 access_token 的 login_url 写盘不收权限（与文本路径不一致） | ✅已修（写盘后无条件 _restrict_permissions） |
| S6 | 中 | 年度报告 collect 静默吞班级列表整体失败：数据缺失被呈现成数据结论 | ✅已修（list_failed 标记贯穿 tsum，逐班详情失败原有 detail_failed） |
| S7 | 低 | plan 计划起点用本地 date.today()，非 UTC+8 机器排期窗口偏一天 | ✅已修（改 cn_today()） |
| S8 | 低 | HTML 年报 note-box 硬编码「不足一期常规班次」与 derive() 分支计算矛盾 | 📋建议后续（需确认模板作用域内 per_class 可用性后按分支文案生成） |
| S9 | 低 | 三处分页终止把缺失 recordCount 当 0：接口不回时静默只取第一页 | ✅已修（满页继续翻，recordCount 存在时仍按它终止） |
| S10 | 低 | --chunk 无下界：0/负数每轮提交 0 秒空转 600 轮 | ✅已修（chunk 下界 30） |

## 核对过、无问题的重点项

- AES 边界（PKCS7 块长 16、中文单位名、int client_id、空串原样返回）与调用方前置非空校验 ✓
- 分页终止（rows 空 break、page 单调递增）必然终止 ✓
- 换票成功判据以 body 含 access_token 为唯一标准（修复了 200-but-errorCode 假成功）✓
- token 脱敏三处口径一致（前 10 位），--full 为唯一明文出口 ✓
- mooc_training.py 缓存按会话指纹隔离、失败不写缓存、翻页有上限 ✓
