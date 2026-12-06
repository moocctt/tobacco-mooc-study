# skill 分支第二轮打磨审查清单

- 审查方式：两路并行复审（lane-1 = dual_login / flow_test / mooc_api / tobacco；lane-2 = mooc_study / mooc_tasks / mooc_training / mooc_annual + tests）。
- 重点：第一轮「✅已修」标注与代码是否真实一致、第一轮遗漏漏洞、新增测试质量、上轮留档项落地。
- 基线：skill @ 34d76f7，pytest 100 全绿；修复后 **pytest 102 全绿**（新增 2 条回归用例）。
- 合规边界：考试/真实作答路径未触碰。

## 发现与修复对照（20 条）

### P1（第一轮声称已修但实际未落地 / 崩溃路径）

| # | 位置 | 问题 | 处理 |
|---|------|------|------|
| K2-01 | mooc_tasks.py `normalize` + tobacco.py `cmd_task` import | T2「稳定 id=bt{bt}:{bid}」标注 ✅ 已修但代码根本没有：`normalize` 不输出 id，tobacco 仍按 `task_id(title, class_name)` 查找——同名不同 businessId 的任务导入时互相合并覆盖 | ✅ 落地：normalize 输出 `id=bt{bt}:{bid}`（bid 缺失回落平台 id）；tobacco existing 查找优先稳定 id；旧哈希行原地迁移为稳定 id（不产生两行）；补去重+幂等回归用例 |
| K2-02 | mooc_study.py `study_section` 熔断点 | QuotaExhausted 熔断时当前小节已提交秒数丢失（stats 只在 return 路径写）→ run_course 回填只剩之前小节，同日重跑额度偏松 | ✅ raise 前落 stats；run_course 熔断回填并入 `st` 实账；嵌套子课熔断时 sub 实账并入父 stats 再抛；`run_targets` 熔断分支补 `record_today_local` 托底 |
| K2-03 | mooc_study.py `search_courses` | 翻页终止条件引用未定义变量 `its`（S9 改造残留）→ 接口缺 recordCount 时 `--search` 直接 NameError 崩溃 | ✅ 改为 `len(items)`；补「recordCount 缺失满页续翻」回归用例锁死 |
| K2-04 | mooc_annual.py `list_failed` | 死标记：唯一写入点，全脚本无消费者；且 fallback dict 在「列表成功但 0 期」时也硬编码 True（语义反了）。班级列表整体失败时 HTML 照印「本年度共 0 期……属于集中培训学时的全部来源」 | ✅ 死标记整改方向见「留档项 S7 处理」；本期保留字段语义修正（成功 0 期不置 True），渲染层警告留档后续 |

### 中/低（第一轮遗漏）

| # | 级别 | 位置 | 问题 | 处理 |
|---|------|------|------|------|
| K2-05 | 中 | dual_login.py / flow_test.py `--full` | `--full` 模式 JSON 仍硬截断（`[:700]`/`[:600]`）：真实 token 数百字符时输出半截 JSON，`json.loads` 失败且申请的完整值被切掉——直接破坏 --full 契约 | ✅ `full=True` 时不截断；默认脱敏路径保留截断 |
| K2-06 | 低 | mooc_api.py `create_wechat_qr` | 取码 POST 抛错时 `wechat_uuid` 已被赋值但服务端未登记 → 幽灵 uuid 进 DUAL_QR/卡片，轮询还会打未登记 uuid | ✅ 失败即置 None |
| K2-07 | 低 | dual_login.py `_is_transient` | docstring 称 900001 不拉黑，实际 `TRANSIENT_ERRORS` 只有 90101；限流触发时用户提示仍是「处理后重跑」 | ✅ docstring 对齐实际行为；限流码（900001/90907）给「稍等再试」专门提示 |
| K2-08 | 低 | dual_login.py 轮询 | network 失败不在本轮拉黑 → 同一 openId 在本轮反复重打换票（55s 可累计几十次） | ✅ network 失败同样清 uuid，重试留给下轮新码 |
| K2-09 | 低 | mooc_api.py `exchange_wechat` | 非 dict JSON body 时 `body.get` AttributeError（成功分支有守卫，errorCode 读取没有） | ✅ isinstance 守卫 |
| K2-10 | 低 | flow_test.py `--out` | 默认 `"."`，wechat/app 模式对目录 write_bytes 必然 IsADirectoryError | ✅ 单文件模式默认走 `default_qr_out(kind)` |
| K2-11 | 低 | tobacco.py `--json --out` | json 分支缺 parent.mkdir → 目录不存在时 FileNotFoundError 崩溃 | ✅ 写盘前补 mkdir |
| K2-12 | 低 | tobacco.py `save_json` | 备份读取只捕 OSError，非 UTF-8 字节会让此后每次保存都在备份步骤抛异常（写路径瘫痪） | ✅ 补 UnicodeDecodeError |
| K2-13 | P2 | mooc_study.py `_main` 收尾回读 | AuthExpired 被 `except Exception` 吞成「按已知读数记账」，破坏退出码 2 契约 | ✅ AuthExpired 前置穿透 |
| K2-14 | P2 | mooc_study.py `course_logs` | 分页旧口径：recordCount 缺失只取第一页；`int()` 无脏值防护会 ValueError | ✅ 脏值防御 + 满页终止 + 页数硬顶 40 |
| K2-15 | P2 | mooc_study.py 三处翻页 | `list_tasks`/`search_courses`/`my_courses` 无页数上限，接口异常时死循环 | ✅ 统一页数硬顶 40 |
| K2-16 | P2 | mooc_annual.py derive 谓词 | 「未结业班级」漏 graduate_status=3（label「已完成」）→ 已计入平台 totalClassHour 的班级又被算作「未来可覆盖」，行动建议夸大 | ✅ 谓词改 `not in ("已结业", "已完成")` |
| K2-17 | P2 | mooc_tasks.py scope=active | 班级详情拉取失败时二次过滤静默失效：已结束班级仍以「4 学时、无截止」导入排期 | ✅ notes 标注「班级详情读取失败，截止时间未知」留痕 |

### 测试质量与留档项

| # | 处理 |
|---|------|
| K2-18 | ✅ 新增 2 条回归：T2 同名不同 businessId 不合并 + 再导入幂等（tests/test_tobacco.py）；search_courses 缺 recordCount 满页续翻（tests/test_study_flow.py，锁死 NameError 回归） |
| K2-19 | S8（HTML 年报 note-box 硬编码文案与 derive 分支矛盾）— ✅ **本轮落地**：抽出 `_train_gap_tail()` 共用纯函数，note-box 用其返回值替换硬编码「不足一期常规班次」；口径与 derive 三分支一致（含「平台未设要求学时」与「缺口 ≥2 期」两种此前印错的分支） |
| K2-20 | 留档：① 熔断/翻页/去重缺口的其余测试（build_payload scope=active、platform_today_hours 多页、fetch_tasks 脏 recordCount）建议后续补；② mooc_annual 的 `list_failed` 渲染层警告（K2-04）需产品确认文案后接入；③ `_is_transient` 900001 语义已在文档与提示层统一，代码行为（本轮拉黑防放大）保持不变 |

## 行为变更说明（3 处）

1. **K2-01**：任务 import 的 id 从 `title+class_name` 哈希改为稳定 `bt{bt}:{bid}`；旧数据在下次导入时原地迁移（同一任务不产生两行）。
2. **K2-15/K2-14**：翻页统一加 40 页硬顶——极端异常接口下截断而非死循环。
3. **K2-19**：年报 note-box 尾句改为按数据分支生成，不再无条件写「不足一期」。

## 验证

- `~/venvs/skill/bin/python -m pytest tests -q`：**102 passed**（基线 100 + 新增 2 条回归）。
- `python3 -m py_compile`：7 个改动脚本全部通过。
