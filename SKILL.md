---
name: tobacco-mooc-study
display_name: 烟草网络学院学习助手
display_name_en: Tobacco MOOC Learning Assistant
description: 中国烟草网络学院（mooc.ctt.cn）学习任务管理。当用户需要登录烟草网络学院（扫码优先，扫码不成再用账号密码）、查看学习与班级任务、核对学时与截止日期、按在职工作状态生成学习计划、跟踪学习进度或导出任务清单时使用。先判断凭据是否有效，必修与临期任务优先，支持按目标自动完成学习任务（仅本人账号、用户显式要求时，风险见硬性边界），考试与作业必须本人完成。
description_zh: 自动判断登录态（扫码优先、账密兜底），采集学习任务与学时，按在职工作状态排期；可在用户明确要求时按目标（指定课程/学时缺口/全部未完成）自动完成学习任务。
description_en: Check saved credentials, log in by QR first (account/password fallback), fetch MOOC tasks and study hours, then build a work-aware study plan that prioritizes required and soon-due tasks.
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

# 烟草网络学院学习助手

面向 `https://mooc.ctt.cn` 的命令式工作流：判断凭据 → 扫码优先登录 → 采集任务 → 排期 → 跟踪/汇报。接口细节见 @//references/api.md、@//references/task-api.md。

## 硬性边界

- **自动学习只在用户明确要求时执行，且只用于本人账号**。上报学习日志等于绕过平台时长校验，是明确的账号风险（学时清零 / 成绩作废 / 处罚）。执行前先说明风险，给 `--list` / `--dry-run`，用户确认后再真实上报。
- **不代考、不代答**。考试和问卷只提供页面导航与截止提醒，需用户本人操作。
- **不处理支付、报名审批等有业务后果的操作**，引导用户在页面自行确认。
- **二维码必须由用户本人扫**，agent 只呈现并等待，不代扫、不绕过。
- **密码不出现在回复、日志、计划文件、导出报告**；只有用户明确要求时才保存凭据。

## 快速开始

```bash
pip install -r requirements.txt
$PY scripts/mooc_tasks.py status --json    # 第一道门禁：凭据是否有效
$PY scripts/mooc_study.py --list           # 任务清单 + 学时缺口
```

没有有效会话、或用户不愿登录时，不要猜任务名。请用户从 APP/网页发脱敏截图（遮住姓名、学号、头像、二维码、验证码和 token），再按必修、7 天内到期、已过期分类；不代学、不代答。

`$PY` = `python3` 或项目虚拟环境的 python。不必创建 `.env`；可选环境变量：`MOOC_TOKEN`（直接给 token，优先于本地会话）。`TOBACCO_HOME` 只影响 `mooc_api.py` / `mooc_study.py` / `tobacco.py` 的数据路径；`mooc_tasks.py` 的登录会话固定写仓库 `data/`，不要用它隔离会话。

## 登录：扫码优先

首选微信扫码，一条命令取码 + 等待 + 落盘：

```bash
$PY scripts/mooc_api.py qr wechat          # 默认 --wait 240；输出 widget_html 文件路径
```

- 输出 JSON 里的 `widget_html` 可直接交给宿主 `show_widget`（模板 @//templates/qr-widget.html：内联 base64 PNG、无 JS）。
- 单张码 55 秒过期，脚本自动换新码并输出新的 `{"event":"qr",...}`；把新 widget 再发一次即可。
- 无 widget 能力时用 `--ascii`（终端打印二维码）或 `--no-widget`（只要 PNG）。

APP 扫码通道：`$PY scripts/mooc_api.py qr app`。用户没指定通道时不要替他选，用双通道并列：

```bash
$PY scripts/dual_login.py --out <目录>      # 微信码 + APP 码同时登记，任一扫到即换票
```

需要说明页时用 `$PY scripts/mooc_api.py card --account <手机号>`，输出 `data/login-card.html`（模板 @//templates/login-widget.html）。

最后才用账密（APP 端 `app-login`，无需会话 key / 验证码，token 30 天；**会顶掉手机端登录**）：

```bash
$PY scripts/mooc_tasks.py login-password --username <手机号> --password-stdin --json
```

密码从标准输入读，不要写进命令行；`--password` 只用于本机调试。`weChatLogin=0` 只影响界面入口，不代表微信扫码不可用。

会话与 401：业务接口认证头是 `Authorization: Bearer__<token>`（双下划线）；token 按端不通用（`app-login` = APP 端，`qr-wechat` / `qr-app` = 网页端），同端重复登录会顶掉旧会话。401 先看 `token_source` 与登录时间，再怀疑密码。脚本不会自动重登。

## 常用命令（scripts/mooc_study.py）

| 参数 | 作用 |
| --- | --- |
| `--list` | 任务清单与学时缺口 |
| `--today` | 只学今天该学的量（档位容量与缺口取小，同日不重复给额度） |
| `--hours N` | 再刷够 N 学时（自动选课），`0` = 补齐到要求线 |
| `--todo` | 完成全部未完成任务 |
| `--course <id/名称>` | 学完指定课程/专题，可重复，支持模糊匹配 |
| `--search <关键词>` | 搜平台课程库（配合 `--course <id>`） |
| `--logs [N]` | 最近 N 天学习记录，默认 7 |
| `--dry-run` | 只体检不上报 |
| `--chunk N` | 单次上报秒数，默认 600 |
| `--wait-sync N` | 学完后只读等待平台汇总的秒数 |
| `--json` | 附加机器可读输出（`RESULT|ok=..|mode=..` 行始终打印） |

## 学时与当日额度

`--today` / `--hours` 按**本次实际提交秒数**（`sent` 累计）停止，额度会传到单个小节内部：剩余 90 秒就只提交 90 秒（`--json` 里 `"partial": true`），不会冲爆额度。平台按「小节完成」结算学时，提交 60 秒但小节完成后 `hourSelf` 涨 2.2 学时是平台规则，工具只保证不多提交。

平台 `totalScore` 可能与两组已完成之和不一致，脚本会打印字段含义变化警告。汇报只用 `courseHourResult.totalHour / requireCourseHour` 与 `totalClassHour / requireClassHour` 两组；不要把 `totalScore` 当合计。

`person-courselog` 里的 `studyTotalTime` **不能当学时用**（实测多为 0），读不到非零值就返回「未知」，额度走本地账本。`data/today_used.json` 四个字段：`date` / `base` / `last` / `extra`；`used = max(last-base, extra)`，`--today` 额度 = min(档位容量 − used, 缺口)。

| 退出码 | 含义 |
| --- | --- |
| 0 | 成功（含「今天不用再学」「已达标」） |
| 1 | 目标未达成或出错 |
| 2 | 会话失效（`AuthExpired`），重新扫码或 `login-password` |
| 3 | 当日配额已满（`QuotaExhausted`），次日再跑 |

## 年度报告

```bash
$PY scripts/mooc_annual.py --year 2026 --out report.md    # .html 结尾 = 网页版
$PY scripts/mooc_training.py --year 2026 --refresh        # 线下培训明细
```

硬口径：学时接口不接受 year，**学时不能按年拆分**；平台只给 `status`，**没有完成时间**，不要用截止时间冒充；集中培训缺口只能建议报班/面授。`--login-links` 含凭据勿外发。

## 凭据输出

命令默认**不打印完整 token**（stdout 只有前 10 位）。需要完整凭据时显式加旗标：`mooc_annual.py --print-token`、`dual_login.py` / `flow_test.py --full`。理由：stdout 常被日志留存，完整 token 等于账号。`--out` 落盘文件会自动收紧权限（`icacls` / `chmod 600`）。

## 关键规则

1. 完成态 `finishStatus` 2/4 算学完；任务 `status` 3 是已完成；过期看 `expired` 字段
2. 平台结算延迟 2–18 分钟：刚学完仍显示"学习中"是正常的，**不要重跑**
3. 配额熔断：`remainingTime` 连续两轮不降即退出码 3；单轮不降正常，`chunk` 会自动降级
4. token 失效不会自动重登，脚本抛 `AuthExpired` 并以退出码 2 结束
5. 单端会话：同端重复登录会顶掉另一端；别边学边在 App 里操作
6. dry-run 只体检第一个目标：继续枚举会把候选课都打开一遍，不要循环调用

## 常见问题

- 401：token 失效或同端被顶下线 → 重新扫码或 `login-password`
- 任务不消失：等 2–18 分钟再查，别重学
- 学时涨得比提交多：平台按「小节完成」结算，属平台规则
- 课程库课程（不在任务里的）：`--course <id>` 可直接学

## 参考

- @//references/api.md — OAuth 登录、AES 加密、三条登录链路
- @//references/task-api.md — 业务接口、Bearer__ 认证、学时字段
- @//references/planning.md — 工作档位与优先级策略
- @//references/task-schema.md — 任务字段与状态机
- @//references/page-map.md — 站点锚点（DOM 兜底）
- @//references/examples.md — 示例数据
- @//templates/workflow.sh — 端到端命令串
- @//templates/import-template.json — DOM 采集 JSON 模板
- @//templates/qr-widget.html — 二维码 widget 模板
- @//templates/login-widget.html — 登录卡片模板
