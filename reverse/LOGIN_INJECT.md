# 登录换票 + 浏览器注入（逆向分析）

> 目标：优雅实现烟草网络学院（mooc.ctt.cn）登录换票，注入浏览器登录态
> 结论：2026-12-09 真机 + 真实接口验证通过

## 1. 核心结论

**换票失败的真实原因不是短信验证码，而是登录态存储 key 用错了。**

| 问题 | 真相 |
|---|---|
| 「第一次登录需要短信验证码」 | 短信验证码是**网页端二次验证**，`app-login` 接口根本不需要 |
| 「换票失败」 | 早期脚本把 token 存进 `localStorage.token`，但 App 读的是 `localStorage.save_cookie` |
| `displayDynamic` 字段 | 传 `false`/`true` **都能换票**（返回 access_token），不影响 |

## 2. 换票接口（app-login）

```
POST https://mooc.ctt.cn/oauth/api/v1/app-login
Content-Type: application/x-www-form-urlencoded
```

每个字段值单独 `AES-128-ECB(PKCS7) → Base64`，密钥 `d8cg8gVakEq9Agup`（硬编码于 app.js 拦截器）：

| 字段 | 值 |
|---|---|
| username / pword | 账号 / 密码（加密） |
| company_name | `全行业` |
| login_method | `login-by-user` |
| client_id | `999` |
| displayDynamic | `false`（或 true，均有效） |
| terminal / system | `Google Inc.` / `Linux armv8l` |
| captcha | 空 |

响应：`{access_token, token_type:"Bearer", expires_in:2592000, userid, loginToken}`

## 3. 登录态存储（关键）

App 前端（`app.<hash>.js`）登录态判断：

```js
J = function(){ var M = localStorage.getItem("save_cookie"); return M ? M.split("=")[1] : ""; }
H = function(){ return J(); }                                  // authorization
V = function(){ var M = H(); return !!(M && M.length > 0); }    // isLogin
q = { isLogin: V() || !1, authorization: H(), ... }             // Vuex state
```

**正确注入**（浏览器）：

```js
localStorage.setItem('save_cookie', 'authorization=Bearer__<access_token>');
localStorage.setItem('user_logout_state', 'false');
location.href = 'https://mooc.ctt.cn/#/home';
```

⚠️ 不是 `localStorage.token`（早期 mooc-login.mjs 的错误）。

## 4. 单端登录冲突（90902）

| 错误码 | 含义 |
|---|---|
| 90901 | 账号已在另一台设备或浏览器登陆 |
| 90902 | 账号已在另一台设备登陆（单端） |

平台是单端登录：新 token 会把旧会话（真机 App）挤下线。换票后首次调用可能返回 90902，**再次调用即恢复正常**（旧会话已被挤掉）。

## 5. 验证接口

| 用途 | 接口 | 结果 |
|---|---|---|
| 学习任务 | `GET api/v1/human/task?clientType=1&page=1&pageSize=1` | `recordCount=74` |
| 个人中心 | `GET api/v1/human/member/getMemberInfo?memberId=<userid>` | fullName / organization / dutyName |

## 6. 用法

```bash
# 仅换票 + 打印 token
python3 mooc_inject.py <账号> <密码>

# 换票 + 注入浏览器（agent-browser）
python3 mooc_inject.py <账号> <密码> --inject

# 换票 + 验证学习任务/个人中心
python3 mooc_inject.py <账号> <密码> --verify

# 全部：换票 + 落盘 + 注入 + 验证
python3 mooc_inject.py <账号> <密码> --out /tmp/token.json --inject --verify
```

依赖：`requests` + `pycryptodome`（`pip install requests pycryptodome`），注入需 `agent-browser`。
