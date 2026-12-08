# 逆向分析增补：账密换票与课程结算（2026-12-08）

本文件把本轮真实排障与逆向分支已有结论合并，只记录协议、字段、错误语义和实现映射；不收录账号、密码、token 或真实用户标识。

## 1. APP `app-login` 协议再确认

| 项 | 结论 |
| --- | --- |
| 接口 | `POST https://<HOST>/oauth/api/v1/app-login` |
| 编码 | `application/x-www-form-urlencoded`；POST 拦截器强制 `emulateJSON=true` |
| 字段加密 | 每个非空字段单独 AES-128-ECB/PKCS7 → Base64；空 `captcha` 原样传空 |
| 密钥 | APP 前端 `app.<hash>.js` 硬编码 16 字节密钥；当前 `scripts/mooc-login.mjs` 的密钥长度、哈希、加解密回验、`encryptField("1")` 向量均一致 |
| 固定字段 | `company_name=全行业`、`login_method=login-by-user`、`client_id=999`、`displayDynamic=true` |
| 响应 | `{access_token, token_type:"Bearer", expires_in:2592000, userid, loginToken}` |
| 后续鉴权 | `Authorization: Bearer__<token>`，双下划线是平台私有前缀 |

APP 前端 `doLogin` 实际构造比换票脚本多一个 `loginPath` 字段，并由统一拦截器把所有字段加密；历史成功调用与当前脚本均使用九字段加固定设备值，因此可以确认这套简化字段能被平台接受。

## 2. `90105` 的根因语义

逆向错误码表明确：

- `90105`：账号不存在 / 账号标识不被平台识别。
- `90106`：账号或密码错误。
- `90906`：账号锁定。
- `90908`：密码错误。

当前账密与历史成功调用使用相同哈希；AES 密钥、字段构造、固定字段也已逐项比对一致。因此连续 `HTTP 422 / errorCode 90105` 不是加密错误、不是 padding 错误、不是脚本字段缺失，而是平台当前不识别传入的账号标识或账号状态发生变化。按约束停止继续重试，需要当前可用账号标识或已登录浏览器会话。

网页账密登录走 `/auth`，需要会话 key 与 App 验证码；APP `app-login` 不入网页 SPA session。APP token 注入 `localStorage.token` 只能让油猴脚本 API 调用带授权头，不能让网页显示已登录。

## 3. 课程未完成根因

平台把“小节完成”和“课程/专题完成”分开维护：

- `chapter-progress` 的 `finishStatus ∈ {2,4}` 只说明小节完成；
- 课程层完成态要只读查 `course-front/course-info-progress?ids=<courseId>`；
- `course-section-progress` 批量提交全部小节 `resourceIds` 是对齐前端页面的同步动作；
- `course-progress-update` 只重算进度，不能保证立即写完成态；
- 平台异步复核实测 2～18 分钟，客户端无法催促，只能轮询；
- 关联课程父小节可能先变 2 后被复核打回，需要重新 settle。

因此旧脚本只看小节 `finishStatus` 就报成功，会出现“播放完成但课程未完成”。修复方向：小节全部完成后批量同步、只读回读课程层、连续确认后才报完成；未确认时提示稍后刷新复核，不让用户重学。

## 4. 班级详情路由

`https://mooc.ctt.cn/#/train-new/class-detail/<businessId>` 是 `businessType=5` 的班级详情，不是普通课程详情。旧油猴脚本的 `currentBidFromHash` 不匹配这个路由，导致在班级页点开始会落入“全部任务”模式，而不是当前班级。

班级模式应：

1. 解析 `#/train-new/class-detail/<id>`；
2. 调 `GET training/student/class-course/activity-list` 展开班级在线课程；
3. 逐门课程执行课程层修复后的学习流程；
4. 调 `GET training/student/class-student/front/center-page` 读取 `graduateStatus`；
5. `graduateStatus ∈ {3,4}` 才算班级完成。

不要把 `classId` 直接当 `courseId` 调 `register/start-progress`，否则路径语义错误。

## 5. 与主分支实现的对应关系

| 逆向结论 | 主分支实现 |
| --- | --- |
| APP 账密换票协议 | `scripts/mooc-login.mjs` |
| `Bearer__` 双下划线授权头 | `createTokenHunter()` / `createApi()` |
| 课程层回读 | `course-finish.test.js` 固化的 `course-info-progress` 契约 |
| 班级详情展开与结业复核 | `class-finish.test.js` 固化的 `class-course/activity-list` + `class-student/front/center-page` 契约 |
| 异步汇总不可催 | `pending` 状态 + “稍后刷新复核”日志 |

## 6. MuMu / REA 状态与下一步

- MuMu adb 已连接：`127.0.0.1:26624`、`emulator-5554`。
- 两台模拟器均未安装目标 APP；本机未找到本地 APK。
- REA CLI 可用：`npx -y rea-agents@6.8.0`；MCP 侧也有 `rea` 工具族。
- 下一步：定位官方或可信 APK → `mumutool control <device> --action install_apk --path <apk>` 安装 → `adb shell pm path <package>` / `adb pull` → `inspect_android_package` 与 Java 层反编译补强。

本轮尚未完成 APK 安装与 REA 深度分析，记为待完成项。

## 7. 证据边界

- **Observed**：逆向分支源码、错误码表、APP 前端字段构造、AES 向量比对、主分支测试通过、MuMu adb 设备状态。
- **Inferred**：`90105` 指向账号标识问题而非协议问题；课程层异步汇总不可由客户端催促。
- **Unverified**：真实账号下指定课程从未完成变为已完成；APK 安装后的 Java 层 REA 深度分析。
