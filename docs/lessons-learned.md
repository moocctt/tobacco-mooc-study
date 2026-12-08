# 排坑与教训：账密换凭证与测试夹具

本文记录真实账号联调、油猴脚本测试、`tui` 分支重写与截图夹具中确认过的坑。只写结论和可复现约定，不记录任何账号、密码或 token 值。

## 结论速览

| 事项 | 结论 |
| --- | --- |
| `main` 分支 `scripts/mooc-login.mjs` | 账密换凭证正常。用真实账密走 APP `app-login` 返回 HTTP 200、`token_type=Bearer`、`expires_in=2592000`。 |
| `tui` 分支 `src/backend/crypto.ts` | 曾有双重 PKCS7 padding，导致 `app-login` 返回 `90101`；已在 `f93170b` 修复。 |
| 浏览器页面登录 | APP token 不等于网页 session。注入 `localStorage.token` 不能让 SPA 变成已登录；API 调用与网页登录是两套链路。 |
| Web 测试夹具 | 只是移动端交互测试工具，不是 Web 产品；使用内存假数据，不接入真实账号。 |
| 截图 | 由固定尺寸测试夹具生成，使用模拟数据；索引见 `assets/shots/README.md`。 |

## 坑 1：对照测试漏传环境变量，误判脚本失败

- **症状：** 同一份真实账密，用 `scripts/mooc-login.mjs` 换票成功，但手写对照脚本返回 `422 / 90105 Invalid input`。
- **根因：** 对照脚本直接读 `process.env.MOOC_USER` / `process.env.MOOC_PWD`，运行命令时没有把它们传进去，等于用空账号请求。
- **教训：** 对比两条链路前，先确认两边拿到的是同一组输入。敏感值用环境变量传递，不要复制进命令历史；对照脚本内部只打印“是否有值”，不打印值本身。
- **防呆：** 换票前先检查变量名存在；失败时先看输入层，再看协议层。

## 坑 2：Node AES 自动 PKCS7 不要手动再补一次

- **症状：** `tui` 分支 APP 登录一直返回 `422 / 90101 Invalid input`，而 `main` 分支同一协议成功。
- **根因：** `tui` 的 `encField()` 手动做了 PKCS7，又使用 Node `createCipheriv()` 默认的自动 padding，结果每个字段多出一个填充块，服务端解出的字段全是脏值。
- **修复：** 只保留 Node 自动 padding：`cipher.update(data)` + `cipher.final()`；`decryptField()` 也删除手工去填充，直接返回 `decipher.final()` 的明文。
- **回归：** 已知加密向量测试固定 `encField("1")` 的期望值；`encryptField`/`decryptField` 往返测试保持通过。
- **防呆：** 看到“字段加密后长度比预期多一个块”，优先检查是否双重 padding。

## 坑 3：APP token 与网页登录态不是一回事

- **症状：** 用 APP 渠道拿到的 token 写入 `localStorage.token` 后，打开课程页仍跳到扫码登录页。
- **结论：** 这是预期行为。APP `app-login` 的 token 用于业务 API（油猴脚本的 `Authorization: Bearer__<token>`），不是网页 SPA 的登录 session。网页登录需要网页自己的会话或扫码 token。
- **教训：** 测试油猴脚本 API 逻辑时，直接用 token 调接口；测试网页页面交互时，走网页登录态。不要把两者混为一谈。
- **防呆：** 在测试报告中分开写“换票成功”和“网页登录成功”，不要用一个代替另一个。

## 坑 4：`90105` 与 `90101` 的含义不同

| 错误码 | 常见含义 | 处理 |
| --- | --- | --- |
| `90105` | 账号格式不合法，平台要求登录用手机号/工号，不是姓名或邮箱；也可能是输入为空。 | 先确认环境变量是否传入、账号格式是否符合平台要求。 |
| `90101` | 请求参数无效；在 `tui` 分支实际由双重 padding 造成。 | 检查加密字段长度、padding、字段名和请求体编码。 |

不要看到 `Invalid input` 就反复重试账密：先定位是输入层、加密层还是账号格式层，避免触发锁定。

## 坑 5：敏感信息治理

- 不在回复、日志、计划、截图、导出报告中输出账号、密码或 token。
- 用户给出的敏感值以占位符形式使用，工具调用中保持原样；不替换为示例值。
- 真实账密用环境变量传入；token 文件用 `umask 077` 写到 `/tmp`，测试后删除。
- 浏览器测试使用独立 session，不复用默认 session，避免影响用户或其他 agent 的页面。
- 仓库中只保留测试向量和失败码，不保留任何真实凭据。

## 坑 6：测试夹具不是产品形态

- 终端 TUI 是本分支产品形态；Web 只是移动端测试夹具。
- 夹具使用内存假网关，不接真实平台，不把凭据放进浏览器。
- 触屏按键条和 `visualViewport` 适配用于模拟 Termius 手机键盘，不是 Web 版交付。
- iOS DOM 降级用于验证移动端渲染，不代表产品支持浏览器访问。

## 验证清单

```bash
cd /Users/user/tobacco-mooc-study
npm test
node scripts/mooc-login.mjs --help   # 只看用法，不传敏感值
```

真实换票只记录成功状态和 token 元数据，不记录 token 值：

```bash
MOOC_USER=<登录手机号或工号> MOOC_PWD=<密码> \
  node scripts/mooc-login.mjs --out /tmp/mooc-token-test.json >/dev/null
```

检查输出只看 `ok/status/hasToken/tokenType/expiresIn`；测试结束删除临时文件。

## 决策记录

- `main` 分支换票脚本不改协议；此前失败是测试输入遗漏。
- `tui` 分支保留双重 padding 修复与已知向量测试。
- Web 夹具继续标记为 test-only，截图继续标注“模拟数据”。
- 后续新增登录入口时，先补本文件的坑位与回归测试，再接 UI。
