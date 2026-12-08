# tobacco-mooc-study (tui)

> 终端里算清「今天该学什么」，一条命令把课上完。纯 TypeScript、纯 HTTP，不驱动浏览器、不调用 Python。

仓库按交付形态分分支：`main` 油猴脚本、`web` 网页版、`extension` 浏览器扩展、
`skill` AI 助手技能、`tui`（**本分支**）终端界面版。本分支运行时只有 `src/` 下的 TypeScript；
根目录 Python 文件保留作行为参考和回滚材料，启动路径不会调用它们。

## 运行要求

- Node.js **26+**（使用内置 TypeScript 类型擦除）
- npm 10+
- Termius / 普通 SSH 终端均可；手机窄屏自动进入精简布局

```bash
npm ci
cp .env.example .env          # 填本人账密
npm run dev                   # 或：node src/main.ts
npm run dev -- --mode=video   # audio / video / auto
npm run dev -- --dry-run      # 只走查询和界面，不提交学习进度
npm run dev -- --user=<账号>  # 切换 .env 中已配置的账号
```

`.env` 从**当前工作目录**读取。单账号用 `MOOC_USER` / `MOOC_PWD`；多账号用
`MOOC_LOGIN` / `MOOC_PASS` 两行一组追加。账密用于 APP 通道登录（token 约 30 天），
扫码是兜底。`MOOC_HASH_KEY` 可选，仅扫码通道提示「换取凭证失败」时需要。

token 缓存写在 `tokens/mooc_token.<账号>.json`，今日额度账本写在当前目录 `today_used.json`；
两者都已忽略，不进仓库。密码不会写入日志或界面。

## 键盘

主键盘直接操作，窄屏也能用：

| 键 | 作用 |
| --- | --- |
| `r` | 刷新任务与学时 |
| `s` | 学习当前选中课程 |
| `a` | 完成全部（需二次确认） |
| `h` | 补学时（输入 `auto` 或数字） |
| `/` | 筛选 |
| `m` | 打开数字菜单 |
| `q` | 退出 |

数字菜单：`1` dry-run、`2` 切换账号、`3` 排序、`4` 显隐完成、`5` 添加账号、
`6` 扫码登录、`7` 学习记录、`8` 今日额度、`0` 关闭。菜单关闭时 `1/2/3` 直接切筛选。

二维码页：`1` APP 码、`2` 微信码、`i` 反色、`o` 打印 PNG 路径、`Esc` 取消。
字符画直接在终端渲染；扫不动时按 `o` 取路径，用其它设备查看图片。

布局按终端尺寸自动选择：小于 60 列或 18 行是 phone；大于等于 100×28 是三栏 wide；
其余是 compact。三者共用同一份 `AppState`，没有独立状态源。

## 开发与验证

```bash
npm test              # node --test tests/*.test.ts
npm run test:coverage # line / branch / function 三项必须 100%
npm run build         # scriptc 原生构建（可选）
```

## 截图

- [完整截图索引](assets/shots/README.md)：34 张固定尺寸 TUI 场景截图，覆盖布局、菜单、账号、扫码、学习、错误与退出。
- 截图由测试夹具生成，使用模拟数据；运行 `npm run test:shots` 可重现。

## Web 测试夹具（非产品形态）

产品只在终端运行。浏览器夹具复用 `src/app/` 的状态机、动作、键位和视图模型；Web 代码只负责模拟渲染与输入：

```bash
npm run test:web:dev  # Vite http://127.0.0.1:4173（仅测试夹具）
npm run test:web:build # dist/web（仅测试夹具）
npm run test:e2e      # Playwright Pixel 7 + iPhone 13
```

> 终端 TUI 是唯一产品形态。`web/` 只是把同一份 `controller/viewModel` 放进浏览器，模拟 Termius 手机键盘和软键盘视口，供 Playwright 做移动端交互验证；它不是 Web 版交付物。

- 桌面/Android 模拟：xterm.js + FitAddon，按 `viewModel` 输出 ANSI。
- iOS 模拟：`?renderer=dom` 或 UA 检测，降级为 DOM span 渲染。
- 触屏按键条：主操作键与数字菜单键，触控目标 ≥44px；只用于模拟按键。
- `visualViewport.resize/scroll` 更新 `--app-height` 并重新 fit，用于验证软键盘不遮挡终端。
- Web 夹具使用内存数据；真实平台接入仍走终端 TUI 的 `StudyGateway` 契约，不把凭据放进浏览器。

测试分层：

- `tests/headless.test.ts`：固定终端尺寸 headless 渲染，布局用快照比对。
- 文本/ANSI 断言：验证菜单、筛选、dry-run 交互与颜色样式。
- `tests/selectors.test.ts` / `tests/viewModel.test.ts`：布局与视图模型纯函数单测。
- 布局变更时运行 `npm run test:snapshots` 更新基准，人工检查 diff 后再提交。

CI：`.github/workflows/tests.yml`，`tui` 分支跑 TypeScript 测试与覆盖率，`main` 分支跑 Python 参考实现测试。

领域语义、接口字段与风险说明见 [docs/features.md](docs/features.md)；TS 重写规格见
[docs/superpowers/specs/2026-12-08-ts-only-backend-design.md](docs/superpowers/specs/2026-12-08-ts-only-backend-design.md)。

## 边界

平台页脚明确「禁止刷课」，并配置防刷机制（`enableAuti`、`enableUnique` 多端检测、单日 24 小时上限）。
本工具复现学习日志上报接口（`start-progress` 的 `createTime` 回溯 + 逐轮上报），等于绕过时长校验——
**账号风险自负**：被判定刷课可能导致学时清零、成绩作废或账号处罚。仅用于本人账号。

考试、作业、调研需本人完成，程序只跳过。二维码必须由本人扫，程序只呈现、不代扫。

## 免责声明

本项目仅用于**本人账号**的学习进度管理，不得用于代刷、售卖或任何商业用途。
平台规则随时可能收紧，使用产生的一切后果由使用者自负。
