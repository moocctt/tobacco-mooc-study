# 账密换票与浏览器注入

本文固化 `main` 分支油猴脚本已验证的“账密换凭证 → 浏览器可用 token”链路，以及 `extension` 分支里可参考的实现。只写协议、字段和防呆，不记录账号、密码、token 值。

## 适用范围

- **适用：** 油猴脚本调用平台业务 API 时，用 APP 渠道账密换到 `access_token`，再按页面已有登录态的格式注入。
- **不适用：** 让网页 SPA 变成“已登录”。APP token 与网页 session 是两套东西；注入 `localStorage.token` 只能让 API 调用带上合法授权头，不能替代扫码登录网页。

## 已验证结论

| 链路 | 结论 |
| --- | --- |
| `main/scripts/mooc-login.mjs` | 真实账密走 APP `app-login` 成功：HTTP 200、`token_type=Bearer`、`expires_in=2592000`。 |
| 油猴脚本 API | `tokenFromStorage()` 读取 `localStorage.token` 的 `{access_token, token_type}`，生成双下划线形式的授权头。 |
| 网页 SPA | 写入 APP token 后仍跳登录页；网页登录需网页自己的会话或扫码 token。 |
| `extension` 分支 | 另有 SSO URL 注入与内容脚本捕获登录态方案，适合扩展但不能照搬到油猴脚本。 |

## 换票协议

`scripts/mooc-login.mjs` 是 canonical 实现：

```text
POST https://mooc.ctt.cn/oauth/api/v1/app-login
Content-Type: application/x-www-form-urlencoded
```

九个表单字段，每个值**单独** AES-128-ECB/PKCS7 → Base64，空 `captcha` 原样传空：

| 字段 | 明文 |
| --- | --- |
| `username` | 登录手机号或工号 |
| `pword` | 密码 |
| `company_name` | `全行业` |
| `login_method` | `login-by-user` |
| `client_id` | `999` |
| `displayDynamic` | `true` |
| `terminal` | `Google Inc.` |
| `system` | `Linux armv8l` |
| `captcha` | 空字符串 |

响应必须含 `access_token`；成功响应另有 `token_type`、`expires_in`。`90105` 多为账号格式/输入为空，`90101` 多为参数加密错误（尤其双重 padding）。

## Node 与浏览器的 AES 差异

- Node `createCipheriv('aes-128-ecb', KEY, null)` 默认自动 PKCS7；`cipher.update(data)` + `cipher.final()` 即可，**不要**再手工补位。
- 浏览器 WebCrypto 不支持 AES-ECB；`extension` 分支用纯 JS AES（`extension/lib/crypto.js` 的 `encField`）实现同样协议，可移植到油猴脚本。
- `tui` 分支曾因手工 padding + Node 自动 padding 双重补位返回 `90101`，已在 `f93170b` 修复；向量测试固定 `encField("1")` 的期望值。

## 油猴脚本内置账密登录（0.0.28+）

`tobacco-mooc-fast.user.js` 与 `tobacco-mooc-unattended.user.js` 面板底部提供账号、密码与「账密登录」按钮，两个脚本使用同一份 `createAppLogin()` 实现：

- 九字段逐项 AES-128-ECB/PKCS7/Base64，`captcha` 空字符串；
- 成功后把 `{access_token, token_type, expires_in, login_time, token_source:"app-login"}` 写入 `localStorage.token`，并调用 `hunter.setToken("Bearer__<token>", "manual")`；
- 密码只在 `login()` 的局部变量里，提交后立刻清空输入框，不写 `localStorage`/`GM_setValue`；账号、密码、token 均不写入日志/面板记录；
- `90105/90101/90908/90906/422` 映射为中文提示，连续失败 3 次进入 10 分钟冷却；遇到 `90105`/`90106` 或锁定提示停止重试；
- 登录期间面板按钮禁用，成功或失败后调用 `panel.ui()` 同步显示。

油猴脚本持有的是 APP API token，不是网页 SPA session；网页仍可能显示未登录，这不是令牌注入失败。

## 注入到油猴脚本

油猴脚本只认 `localStorage.token` 中的 JSON：

```json
{
  "access_token": "TOKEN_VALUE",
  "token_type": "Bearer",
  "expires_in": 2592000
}
```

`createTokenHunter().tokenFromStorage()` 会把它变成双下划线形式的授权头（`Bearer__` 后接 token），不是普通 `Bearer `。API 层 `createApi()` 已统一使用该头，调用方不要自己拼。

标准操作：

```bash
cd /Users/user/tobacco-mooc-study
MOOC_USER=<登录手机号或工号> MOOC_PWD=<密码> \
  node scripts/mooc-login.mjs --out /tmp/mooc-token.json >/dev/null
```

随后用浏览器自动化把 token 写入站点 `localStorage.token`。推荐独立 session；不要用默认 session，避免影响用户或其他 agent 的页面。

```text
localStorage.setItem('token', JSON.stringify(<上一步输出的 token JSON>))
```

验证只记录元数据：`hasToken / tokenType / expiresIn`，不要记录 token 值。测试结束删除 `/tmp/mooc-token.json`。

## `extension` 分支参考

`extension` 分支不是油猴脚本，但有三个可借鉴点：

1. **协议实现：** `extension/lib/platform.js` 的 `login()` 使用同一套九字段 AES 加密；`terminal/system` 由 `fingerprintFor(accountKey)` 生成，比油猴脚本的固定值更贴近 APP。
2. **凭据保管：** `extension/lib/vault.js` 用 `chrome.storage.local` 保存 token/可选密码；油猴脚本不应保存密码，只在内存中完成换票。
3. **网页登录态：** `extension/lib/links.js` 的 `ssoCourseUrl()` / `platformSsoUrl()` 把 token 放进 URL fragment：`#access_token=...&token_type=Bearer&state=...`；内容脚本再读取 `localStorage.token` 并上报 `TOKEN_CAPTURE`。这是扩展的网页登录方案，不是油猴脚本 API 注入方案。

## 防呆清单

- 换票失败先看输入层：`MOOC_USER` / `MOOC_PWD` 是否真的传入；不要复制敏感值到命令历史。
- `90105` 不要反复重试；先确认账号是平台登录用的手机号/工号。
- `90101` 检查字段长度：每个加密值应比明文多一个块；出现多两块就是双重 padding。
- token 文件用 `umask 077`，只写 `/tmp`，测试后删除。
- 回复、日志、计划、报告、截图都不输出账号、密码或 token。
- 浏览器测试使用独立 session；APP token 注入后“API 可用”与“网页已登录”必须分开报告。
- `scripts/mooc-login.mjs --inject` 会调用默认 agent-browser session；生产测试应改为显式 session 注入。

## 回归测试

`tests/login-inject.test.js` 固定换票脚本契约：

- 九字段齐全且 `captcha` 为空；
- AES 密钥与算法一致；
- Node 不手工补 PKCS7；
- 已知加密向量；
- 请求打在 `app-login` 且为 POST；
- 注入片段写入 `localStorage.token` 并刷新页面。

`tests/userscript-login.test.js` 针对两个油猴脚本运行同一套动态契约：

- 纯 JS AES 与 Node AES 向量一致，含多字节字段；
- 九字段逐项加密且 `captcha` 为空；
- fake fetch 成功后写 `localStorage.token`，内存 hunter 收到 `Bearer__<token>`；
- 日志与本地存储不含密码；
- `90105/90101/90908/90906/422` 中文提示；
- 连续 3 次失败进入 10 分钟冷却；
- 面板账号/密码/登录按钮与密码即时清空；无 `innerHTML`/`outerHTML`。

## 决策记录

- `main` 分支换票脚本不改协议；此前失败是测试输入遗漏。
- 油猴脚本只注入 API token，不实现网页 SPA 登录。
- 扩展分支的 SSO fragment 方案仅作参考，不迁移到油猴脚本。
- `0.0.28` 起在两脚本内置 APP 账密登录：面板 DOM 由 API 构建，密码不持久化，三次失败冷却，不绕过验证码本身。
- 回归测试先固定协议与注入契约，再接 UI；两个脚本共享同一份登录模块。
