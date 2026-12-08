# APP token 与页面登录态边界

油猴脚本不内置账密登录，也不调用 `app-login`。脚本只借用页面已有登录态：从 `localStorage.token` 或页面自身请求里捕获令牌，拼成平台专用的 `Bearer__<token>` 授权头后调用业务 API。

## 适用范围

- **适用：** 油猴脚本调用平台业务 API 时复用当前浏览器页面的登录态。
- **不适用：** 让网页 SPA 变成“已登录”。APP token 与网页 session 不是一回事；APP token 只能让 API 调用带上合法授权头，不能替代扫码或网页登录。

## 脚本读取的 token

`createTokenHunter().tokenFromStorage()` 读取 `localStorage.token` 的 `{access_token, token_type}`，生成双下划线形式的授权头（`Bearer__` 后接 token），不是普通 `Bearer `。`createApi()` 统一使用该头，调用方不要自己拼。

令牌来源有两条：

1. `localStorage.token`：平台页面写入的 JSON；
2. 页面请求：挂钩 `XMLHttpRequest.prototype.setRequestHeader` 与 `window.fetch`，从页面自己发出的请求里捕获 `Bearer` 头。页面请求里捕获的令牌比 localStorage 新，不会被旧值降级。

占位令牌（`null`/`placeholder`/`Bearer` 这类）在采集层就被拒收；启动时还会拿已有令牌实际拉一次学习任务接口验证，能拉到才算可用登录态。

## 外部换票脚本

`scripts/mooc-login.mjs` 是独立的测试工具，不是油猴脚本功能。它用 APP `app-login` 协议把本人账号密码换成 `access_token`，用于本地联调；产生的 token 可注入站点 `localStorage.token` 供脚本复用。

协议要点：

```text
POST https://mooc.ctt.cn/oauth/api/v1/app-login
Content-Type: application/x-www-form-urlencoded
```

九个表单字段（`username`/`pword`/`company_name`/`login_method`/`client_id`/`displayDynamic`/`terminal`/`system`/`captcha`），每个非空值单独 AES-128-ECB/PKCS7 → Base64；`captcha` 保持空字符串。Node 的 `createCipheriv('aes-128-ecb', KEY, null)` 已自动 PKCS7，不要再手工补位。

响应必须含 `access_token`；成功响应另有 `token_type`、`expires_in`。`90105` 多为账号格式或输入为空，`90101` 多为参数加密错误（尤其双重 padding）。

## 防呆清单

- 不在回复、日志、计划、报告、截图或仓库中输出账号、密码、token。
- `90105` 不要反复重试；先确认账号是平台登录用的手机号或工号。
- `90101` 检查字段长度：每个加密值应比明文多一个块；多两块就是双重 padding。
- token 文件用 `umask 077`，只写 `/tmp`，测试后删除。
- APP token 注入后“API 可用”与“网页已登录”必须分开报告。
- 浏览器测试使用独立 session；不要用默认 session 影响用户或其他 agent 的页面。

## 回归测试

`tests/login-inject.test.js` 固定外部换票脚本契约：九字段、`captcha` 为空、AES 密钥与算法、不手工补 PKCS7、已知向量、`app-login` POST、注入片段写入 `localStorage.token` 并刷新页面。

`tests/course-finish.test.js` 固定课程层结算契约：小节完成后必须批量同步 `course-section-progress`，只读回读 `course-info-progress`，课程层未确认前不报完成，平台异步汇总期间提示稍后复核而不是让用户重新学习。

`tests/class-finish.test.js` 固定班级详情契约：`train-new/class-detail/<id>` 必须识别为班级模式，展开 `class-course/activity-list` 中的在线课程，全部课程完成后只读回读 `class-student/front/center-page` 的结业状态；未结业不报完成。

## 决策记录

- 油猴脚本只借用页面登录态，不内置账密登录；网页 SPA 登录不在范围内。
- APP token 只用于 API 授权，不等价于网页 session。
- 扩展分支的 SSO fragment 方案仅作参考，不迁移到油猴脚本。
- `0.0.29` 移除面板账密登录，并补齐课程层批量同步、完成态回读与异步复核。
- `0.0.30` 增加班级详情页识别、班级课程展开与结业状态复核。
