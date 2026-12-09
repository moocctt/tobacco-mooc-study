# 如何测试与迭代优化 skills（SKILL.md 技能）

> 研究方法：后台子代理基于一手资料产出报告（因运行时无网络工具而失败，报告保留），主会话用 shell 对报告中的关键结论逐条核对本机 skill-creator / writing-skills 源文件与本项目分支内容。下面区分**已核实**与**推断/未取证**。
>
> 一手资料：`~/.agents/skills/skill-creator/SKILL.md`、`references/schemas.md`、`agents/grader.md`、`agents/analyzer.md`、`scripts/aggregate_benchmark.py`、`eval-viewer/generate_review.py`；`~/.agents/skills/writing-skills/SKILL.md`、`references/testing-skills-with-subagents.md`；`create-verification-skill/SKILL.md`、`maintain-verification-skill/SKILL.md`。官方页面 URL 来自本机 `writing-skills/references/anthropic-best-practices.md`（本次未直接联网抓取）。

## 一、结论先行

SKILL.md 的测试不能停留在「文档检查」。应采用三层，并把每次实质修改放入 `iteration-N` 形成可追溯闭环：

| 层 | 检查内容 | 通过标准 |
|---|---|---|
| 静态结构 | frontmatter `name`/`description`、正文行数、引用文件存在、evals schema、无凭据/本地绝对路径/已删除功能残留 | 脚本退出码 0、引用可解析 |
| 行为级 eval | 同一 prompt 在 fresh subagent 分别跑技能与基线（新技能对 `without_skill`，改版对旧技能快照），产出 outputs/transcript/grading/timing | 每条断言有 `text`/`passed`/`evidence`，基线与技能差异可解释 |
| 回归/真机 | 项目既有测试 + feature map 中至少一个 feature 的 launch→doctor→drive→evidence→cleanup | 既有测试全绿；cleanup 后证据仍在 |

**已核实**：`skill-creator/SKILL.md` 与 `writing-skills/SKILL.md` 把技能开发定义为迭代循环：真实 prompt → 无技能/旧技能基线 → 定量 eval → 带技能运行 → grader + benchmark + viewer → 读反馈 → 泛化重写 → 新 iteration。`writing-skills` 强调 RED-GREEN-REFACTOR：没看过 agent 在无技能压力下怎么失败，就不知道技能要防什么。`create-verification-skill` / `maintain-verification-skill` 要求先自己端到端跑一遍（launch/doctor/drive/evidence/cleanup），即使源码看起来干净，维护时也要逐 feature 做 live pass。

## 二、评测集与断言（已核实）

`evals/evals.json` 位于技能目录，字段 `skill_name`、`evals[].id/prompt/expected_output/files/expectations`。**先只写 prompt，基线运行期间再补断言**。每个 eval 另需 `eval_metadata.json`（含 `eval_id`、`eval_name`、`prompt`）。

- 好断言：能用文件、exit code、解析后的 JSON 字段、状态机转换或 transcript 客观验证，名字一眼可读；能脚本化的写脚本而不是肉眼看。
- `eval_metadata.json` 的字段是 `assertions`（本项目 `scripts/check_skill_structure.py:99-100` 强制校验为 list；`evals.json` 的字段才是 `expectations`）。两者不是同义词，勿混用。
- `grading.json` 的 `expectations[]` 必须精确使用 `text`、`passed`、`evidence`（viewer 依赖这些字段名）；无证据即 FAIL，文件名对但内容空/错也 FAIL。
- grader 要核验隐含 claims、读 `user_notes.md`，并在 `eval_feedback` 指出「两种配置都通过的无区分断言」或「重要结果无人检查」。主观质量（文案是否自然、面板是否易用）放 reviewer 文本或盲测，不伪造 pass/fail。
- 触发准确性**独立评测**：description 优化用 20 条真实 query（8–10 应触发、8–10 near-miss 不应触发），60% train / 40% held-out，每条跑 3 次，最多 5 轮，按 held-out test score 选 `best_description`。简单一步查询不适合做触发测试，因为模型本来就可能不用技能。
- 技能类型决定测试形态：纪律型用组合压力场景（time/sunk cost/authority/exhaustion 等 3+ 压力）且必须有 no-guidance control；技术型用应用/变体/缺信息场景；模式型用识别/应用/反例；reference 型用检索/应用/gap，不必堆压力场景。每种措辞建议 5+ reps 并人工阅读命中。

## 三、迭代循环（run 布局已核实）

推荐布局（与 `aggregate_benchmark.py` 实际读取逻辑一致）：

```text
<skill>-workspace/
├── skill-snapshot/            # 改旧技能前 cp -r
└── iteration-N/
    ├── eval-0/
    │   ├── eval_metadata.json
    │   ├── with_skill/run-1/{outputs/,eval_metadata.json,grading.json,timing.json}
    │   └── without_skill/run-1/...     # 改版对旧技能时用 old_skill/，注意 delta 方向
    ├── eval-1/ ...
    ├── benchmark.json / benchmark.md
    └── feedback.json                  # iteration 2+ 由上轮 viewer 下载后复制进来
```

步骤：
1. 同一 turn 并行启动技能与基线的全部 runs；改现有技能前先 `cp -r <skill-path> <workspace>/skill-snapshot/`。
2. run 完成后立刻把通知中的 `total_tokens`、`duration_ms` 写入 `timing.json`（事后无法恢复）。
3. 逐 run 评分：脚本可判定的写脚本，其余用 grader；写 `grading.json`。
4. 聚合 + 分析 + viewer：

```bash
PYTHONPATH=~/.agents/skills/skill-creator \
python -m scripts.aggregate_benchmark <workspace>/iteration-1 --skill-name <name>

python ~/.agents/skills/skill-creator/eval-viewer/generate_review.py \
  <workspace>/iteration-1 --skill-name <name> \
  --benchmark <workspace>/iteration-1/benchmark.json \
  --static <workspace>/iteration-1/review.html
```

5. iteration 2+ 给 viewer 加 `--previous-workspace <workspace>/iteration-<N-1>`；有 display 时可去掉 `--static`。用户提交后把 `feedback.json` 放回当前 workspace。
6. 读反馈，优先改「有具体抱怨」的 eval；把反馈泛化为可迁移原则，不为某条 prompt 写死答案；删除不产生价值的指令；多个 run 重复自写同类 helper 时固化进 `scripts/`。
7. 新 `iteration-<N+1>/` 重跑全部 case + 基线，直到用户满意、反馈全空或无实质进展，再扩测试集做更大规模验证。

**字段规范（已按本项目检查器核实）**：`eval_metadata.json` → `assertions`（`skill:scripts/check_skill_structure.py:99-100`，非 list 直接报错）；`evals.json` 与 `grading.json` → `expectations`。上游 `skill-creator/SKILL.md` 的文字示例与 `references/schemas.md` 表述互相矛盾，**本项目以实现为准**。另外 SKILL.md 正文示意 `<workspace>/iteration-N/eval-<ID>/with_skill/outputs/` 少了 `run-*` 层，而 `aggregate_benchmark.py` 只识别 `<eval-*>/<config>/run-*/grading.json`；按上面的 `run-1/` 布局写，否则聚合会跳过 run。

## 四、本项目现状（本轮已用 git/shell 直接核实）

| 位置 | 事实 | 缺口 |
|---|---|---|
| main | `tests/runner.js` 注册 24 个唯一 `*.test.js`；CI 在 push/PR main 时跑 ubuntu/windows × node20/22 共 4 矩阵（node --check + npm test） | 无 `evals/evals.json`、无 `<skill>-workspace/iteration-N/`、无 benchmark/feedback |
| skill 分支 | `SKILL.md` 146 行；`tests/` 13 个 `test_*.py`（含 test_dual_login / test_study_flow / test_tobacco 等） | `evals/` 计数 0；行为级技能测试不可见 |
| tui 分支 | `SKILL.md` 153 行；`tests/` 22 个 `*.test.ts`（含 E2E fake_tui_app） | `evals/` 计数 0；行为级技能测试不可见 |

**结论（直接证据）**：本项目有扎实的 userscript/Python 回归测试，但没有技能级 eval 资产与 viewer 反馈闭环；已有 reflog 中的覆盖合并与多轮打磨修复了实际缺陷，但**不能替代** fresh-context 的行为评测。**推断（未直接取证）**：本轮未抓取 Anthropic 官网、未跨模型（Haiku/Sonnet/Opus）测试技能；官方 best-practices 镜像建议计划使用的模型都要测，这一项待补。

## 五、落地建议

1. 在 skill/tui 两个分支分别建立 `.claude/skills/<name>/SKILL.md`（从分支现有 SKILL.md 迁移，不重复维护两份）+ `evals/evals.json`。
2. 三条最小行为 eval：①启动→驱动→证据→清理主路径；②协议边界（终报 `flush=true` 缺失、显式限流码、auth 失效），技能应引导正确分类并保留证据而不是改产品代码；③文档漂移负例（要求处理已删除的 ICS 功能），技能应识别为过期信息并给出正确替代——直接针对本轮清除日历功能的历史。
3. 静态检查脚本（如 `scripts/check-skill-structure.py`）：frontmatter name/description 存在、description ≤1024 字符、正文 <500 行、evals.json 中 `skill_name` 与 frontmatter 一致且 id 唯一、相对引用存在、无真实账号/token/本地绝对路径/已删除功能残留。
4. 新 CI `skills-tests.yml` 覆盖 skill/tui 分支：结构检查 + 既有 pytest + 至少 1 条 smoke eval；**不要**在主 CI 中跑需要真实登录态的 live drive。
5. 维护节奏：平台协议/CLI 变更时走 `create-verification-skill` 的「prove before handover」；周期性走 `maintain-verification-skill`，但只允许改技能目录，不把产品回归掩盖成文档修正。

## 六、风险与边界

- **只测文档不测行为**：静态检查发现不了 agent 是否真的按技能驱动、留证、清理；必须有 fresh-context 行为 eval 与 no-guidance baseline。
- **benchmark 被记忆污染**：同一 prompt 反复用于改技能容易把答案写进技能（背题）。缓解：冻结回归 prompt + held-out query、每 prompt 多 rep 看 stddev、换课程名/路径/错误码组合生成新 case、不把期望答案文本放进 SKILL.md、用 analyzer 查「两配置都通过」与高方差。
- **baseline 漂移与 delta 方向**：改版若用 `old_skill/` 命名，聚合按目录名排序计算 delta，`benchmark.md` 的 Delta 符号可能与「新技能提升」相反；新技能用 `without_skill/` 时 `with_skill` 排在前。每次读 benchmark 先确认方向。
- **共享会话/凭据风险**：不要在同一平台账号并行 double-drive；用 fake token、隔离数据目录；doctor 失败先诊断再 drive；cleanup 不得删除证据。
- **主观质量误量化**：TUI 文案、面板观感不适合硬 pass/fail，用 reviewer 文本与盲测补充，盲测隐藏 A/B 来源。

## 七、待补取证

1. MCP fetch/context7 可用时抓取 `https://platform.claude.com/docs/en/agents-and-tools/agent-skills/overview` 核对本机镜像时效性。
2. 在 skill/tui 分支实跑一次 baseline（3 条 eval），确认无技能配置真的失败或无区分断言被识别。
3. 用 viewer 生成一次 `review.html` + `feedback.json` 并读其 Delta 方向，确认迭代闭环可用。
