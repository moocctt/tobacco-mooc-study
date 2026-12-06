目标：只看必修和临期任务，不替你学习；最小改动是只写这份 output.md。

下一步计划：
1. 第一道门禁先引用命令 `python3 scripts/mooc_tasks.py status --json`，只读 `valid` 和 `token_source`。它只查本地会话并 GET 用户信息，不登录、不写会话、不上报学习，不会顶掉手机 APP。
2. 若 `valid=false`，或 `token_source=app-login`，我停在这里。请继续用手机 APP 看学习中心里的我的学习、我的考试、我的班级，把任务名和截止日发我；我按必修、7 天内、已过期分类。账密登录会被排除，因为它会顶掉手机端。
3. 仅在 `valid=true` 且 `token_source` 是 `qr-wechat` 或 `qr-app` 时，用只读 `fetch --scope active` 打印任务 JSON，筛 `required=true`、`businessType=5` 和 7 天内截止项，再给清单。active 只含未完成未过期任务。不跑任何登录命令，也不跑 `--today`、`--hours`、`--todo`、`--course`、`register` 或任何学习上报。

我这次不执行命令，也不碰你的学习状态。用到 Laziness Protocol 让改动只落在 output.md；Never Block on the Human 让计划先给出；Prove It Works 让 `valid/token_source` 成为继续依据；Unslop 让文字保持短句。
