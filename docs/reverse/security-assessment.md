# 烟草网络学院 App 安全评估

> [!WARNING]
> **部分结论已被后续发现取代**：执行摘要中「服务端在授权面基本到位 / 无 token 一律 401 / 未复现越权」
> 是早期只测了 `course-front/info`、`human/file/preview` 等接口的结论。后续对 `getMemberInfo` 的独立验证
> 证实该接口**无 token 返回 200 + 完整 PII**（见 `reverse/CNVD_REPORT.md`、`reverse/CNVD_POC.md`）。
> 本文的协议逆向/H5 弱混淆/客户端可改造等结论仍然有效；**授权面结论以 CNVD 报告为准**。

> 评估对象：`mooc.ctt.cn` 移动端 H5（`reverse/www-extracted`）+ Android 壳（`reverse/jadx-out`）+ PC 扫码登录页（`reverse/oauth-main.js`）
> 材料来源：App 抓包解包产物、jadx 反编译、浏览器 HAR（本仓库第 1～8 节的分析）
> 评估者视角：**平台使用方/防御方**，非攻击者
> 边界：所有动态验证只使用评估者自己的账号，只读请求，不触达他人数据

## 风险分级

| 级别 | 含义 |
| --- | --- |
| **高** | 无需额外前提即可批量获取/篡改数据，或直接导致账号接管 |
| **中** | 需要一定前置条件（如已知 ID、可用账号），可造成越权或信息泄露 |
| **低** | 提高攻击成本或暴露实现细节，单独不足以造成数据损失 |
| **信息** | 设计观察，非缺陷，但影响整体安全姿态判断 |

---

## 执行摘要

### 总体结论

平台安全防护呈**两极分化**：

- **H5 层几乎裸奔**：AES 密钥硬编码、字符串全明文、无混淆 —— 协议逆向与抓包解密的成本以**分钟**计；原生 DEX 虽有**爱加密壳**保护，但壳**不覆盖 H5 assets**，对协议逆向不构成任何阻碍；
- **服务端在授权面基本到位**：本账号只读测试**未复现越权**（`userId` 注入被忽略、不存在的对象被拒、无 token 一律 401），注册链路有图形码 + 短信码双因子与企业编码门槛。〔⚠️ 该结论已被 `reverse/CNVD_REPORT.md` 取代：`getMemberInfo` 未鉴权 200 + PII；此处保留为当时的分析快照〕

也就是说：**攻击者能轻易看懂协议、伪造客户端，但拿不到别人的数据**——风险集中在「协议暴露」与「客户端可改造」，而非「服务端越权」。〔⚠️「拿不到别人的数据」已被 CNVD 报告反证，以报告为准〕

### 问题统计

| 级别 | 数量 | 编号 |
| --- | --- | --- |
| 高 | 1 | C-1 |
| 中 | 12 | C-2, C-3, C-4, A-1, A-2, A-3, Z-1, R-1, R-2, K-1, K-2, K-3 |
| 低 | 3 | A-5, R-5, Z-5 |
| 信息 | 3 | A-4, R-3, Z-4 |
| 待平台确认 | 2 | K-4（SSL Pinning 状态）、K-5（人脸数据） |
| 正向（非缺陷） | 3 | K-6, K-7, Z-2 等 |

### 优先处理三件事

1. **C-1 密钥硬编码** → 敏感字段改为服务端会话绑定 + 短期签名，撤销客户端可逆密钥（影响面最大：所有密文流量均可离线还原）；
2. **A-1 / A-2 token 进 URL + 存 localStorage** → 会话泄露路径最多（日志、Referer、XSS）；
3. **K-2 44 个 Cordova 插件暴露 + Z-1 文件预览静默 200** → 一处 XSS 即可调原生能力；文件接口需补归属校验。

### 评估方法与限制

- **静态**：H5 产物（173 MB / 51 个 bundle）、Cordova 插件清单、jadx 产物（Cordova 空壳）；
- **动态**：本账号 6 个只读请求（§3.2 表 T1–T6），未触达任何他人数据；
- **未做**：验证码爆破、企业编码枚举、他人资源访问（均超出边界）；
- **限制**：无真机抓包重放，动态面仅覆盖 HTTP 只读；服务端配置（频控阈值、审核开关当前取值）不可见；**原生 DEX 受爱加密壳保护未能解密**，pinning、原生网络栈等行为不可评估；Z-1 与 K-5 需平台侧代码审计确认。

---

## 1. 加密与密钥

### 1.1 事实认定

| 项 | 结论 | 证据 |
| --- | --- | --- |
| 算法 | AES-128，**ECB 模式**，PKCS7 填充 | `i.AES.encrypt(e,u,{mode:i.mode.ECB,padding:i.pad.Pkcs7})` |
| 密钥 | `d8cg8gVakEq9Agup`（16 字节 UTF-8），**硬编码在产物里** | 见 1.5 复现命令 |
| IV | **无**（ECB 不需要 IV，也意味着无链接） | 全产物 `mode.ECB` 2 处、`mode.CBC` 0 处 |
| 密文编码 | CryptoJS 默认 OpenSSL 格式（base64） | `t.toString()` |
| 完整性保护 | **无** HMAC / MAC / 签名 | 无相关实现 |
| 原生层实现 | **无**（Android 侧 0 命中） | `jadx-out` 全量扫 `AES/ECB|Cipher.getInstance` → 0 文件 |

磁盘上的确切位置（可复现）：

```sh
cd reverse-analysis
grep -ob "d8cg8gVakEq9Agup" reverse/www-extracted/js/app.54dfee185166f747f164.js reverse/oauth-main.js
# app.js:105139     （文件总长 1799326 字节）
# oauth-main.js:646359（文件总长 904583 字节）
```

`app.js` 中该密钥定义在独立模块内（非业务代码）：

```js
var N="d8cg8gVakEq9Agup", i=t(694);
e.encrypt=function(M){ if(!M) return M;
  u=i.enc.Utf8.parse(N), e=i.enc.Utf8.parse(M),
  t=i.AES.encrypt(e,u,{mode:i.mode.ECB,padding:i.pad.Pkcs7}), t.toString() };
e.decrypt=function(M){ var e=i.enc.Utf8.parse(N);
  return i.AES.decrypt(M,e,{mode:i.mode.ECB,padding:i.pad.Pkcs7}).toString(i.enc.Utf8) };
```

`oauth-main.js`（PC 扫码登录页）把它抽成了配置模块，**同一把钥匙**：

```js
"./config/key-config":[function(e,n,t){n.exports={aeskey:"d8cg8gVakEq9Agup"}},{}]
```

### 1.2 影响范围

- 字段级加密用于登录口令、`video-progress` / `doc-progress` 的学习进度上报等敏感参数；
- 移动端 H5 与 PC 扫码页**共用同一密钥**，一处泄露即全线失效；
- 密钥仅存在于客户端，服务端无法单方面轮换（除非发版）。

### 1.3 风险分级

| 编号 | 问题 | 级别 | 说明 |
| --- | --- | --- | --- |
| C-1 | AES 密钥硬编码在前端产物 | **高** | 任何拿到 App 包/网页缓存的人都能解密全部密文流量 |
| C-2 | 使用 ECB（确定性） | **中** | 相同明文必得相同密文：`organizationId` 恒为 `enc("1")`，可作为已知明文标记批量识别；可离线做字典比对 |
| C-3 | 无完整性校验 | **中** | 密文可被构造/替换，服务端只能靠业务校验兜底 |
| C-4 | 单一密钥无轮换 | **中** | 密钥一旦外泄（已外泄），所有历史与未来密文都可解，无隔离期 |

### 1.4 防护强度结论

字段加密对**抓包者不构成任何门槛**：密钥就在同一份产物里，`base64 → AES-ECB-decrypt` 两步即得明文（本仓库的分析文档就是这样做出来的）。它的真实作用仅是提高"非技术人员"的操作成本，属于**混淆而非加密**。

必须明确：**这不能替代 HTTPS**。传输层仍应强制 TLS；字段加密不应被当作敏感数据的唯一保护。

### 1.5 修复建议

1. 敏感字段改用**服务端会话绑定 + 短期 HMAC 签名**，不在客户端持有可逆密钥；
2. 若业务上必须客户端加密，改为**服务端公钥（RSA/ECIES）+ 每次会话临时对称密钥**；
3. ECB → **AEAD（AES-GCM）**，同时获得机密性与完整性；
4. 引入**密钥版本号**，支持服务端灰度轮换；
5. 评估影响面：现有密文可被离线还原，视为**已泄露**，登录取证类字段应视为明文对待。

### 1.6 复现（只解密，不涉及任何他人数据）

```sh
# 1) 定位密钥
grep -ob "d8cg8gVakEq9Agup" reverse/www-extracted/js/app.*.js reverse/oauth-main.js

# 2) 解密任意字段（示例：对 HAR 里抓到的某个密文字段）
python3 - <<'EOF'
from base64 import b64decode
from Crypto.Cipher import AES
from Crypto.Util.Padding import unpad
key = b"d8cg8gVakEq9Agup"          # 16 字节 → AES-128
def dec(b64):
    return unpad(AES.new(key, AES.MODE_ECB).decrypt(b64decode(b64)), 16).decode()
print(dec("<base64 密文>"))
EOF
```

---

## 2. 鉴权与会话

### 2.1 事实认定

| 项 | 结论 | 证据 |
| --- | --- | --- |
| 头格式 | `Authorization: Bearer__<token>`（**双下划线**是平台私有前缀，非标准 Bearer 空格） | 反向拼接处 `authorization=Bearer__`；HTTP 实现 `Bearer__` + token |
| WS 鉴权 | 学习心跳 WS 用**裸 token**（去掉前缀）：`{auth: authorization.split("__")[1]}` | `module-study.js` 的 `setCourseWs` |
| 有效期 | **APP 通道 30 天**（`expires_in=2592000`）；**网页端 4 小时** | `mooc_api.py` 登录响应注释与实测 |
| 续期 | **无 refresh_token**，OAuth2 隐式流，过期只能重新登录 | 产物中 `refresh_token` 0 次 |
| 吊销① | 登出 = `POST <oauth>/token/<userId>/<token>`，**token 进 URL 路径** | `logoutUrl+"/"+u+"/"+T` |
| 吊销② | 同侧（APP / 网页）新登录 → 旧 token **立即失效** | 见 2.3 动态验证 |
| 401 处理 | 拦截器统一 `USER_SIGNOUT` + 清 `save_cookie`，不区分「过期/被踢/无权限」 | 拦截器 `"401"==M.status` 分支 |
| 客户端存储 | `localStorage.save_cookie` / Vuex `login.authorization` → **JS 可读** | 拦截器取值处 |
| token 进 URL | 文件预览 `...?access_token=<token>`；登出路径含 token | `getFilePreviewUrl` |

### 2.2 风险分级

| 编号 | 问题 | 级别 | 说明 |
| --- | --- | --- | --- |
| A-1 | token 出现在 URL（文件预览、登出路径） | **中** | 会进入 Nginx/代理访问日志、Referer 头、浏览器历史；日志泄露即会话泄露 |
| A-2 | token 存 localStorage | **中** | 任一 XSS（含第三方脚本/富文本）即可完整窃取；无 HttpOnly 保护 |
| A-3 | 无 refresh token + 30 天长效 | **中** | 单次泄露的利用窗口长达 30 天；虽有「同侧重登吊销」缓解，但异侧（APP vs 网页）不互踢 |
| A-4 | 双端策略不一致（30 天 / 4 小时） | 信息 | 安全基线不统一，APK 侧风险显著高于网页 |
| A-5 | 401 不做原因区分、无过期提示 | 低 | 用户被动踢出且无法自助判断；运维难定位 |

### 2.3 动态验证记录（本账号，只读）

| # | 请求 | 结果 | 结论 |
| --- | --- | --- | --- |
| 1 | 伪造 `Bearer__invalid.token.value` → `GET course-front/info/1` | **401** | 鉴权校验有效，非「有 token 就放行」 |
| 2 | 本地会话（`expires_at` 2026-12-05，30 天有效期内）的 token → 同一请求 | **401** | **token 未过期却已失效** → 服务端确会主动吊销旧会话（同侧新登录所致） |

第 2 条是本节的硬证据：`session.dat` 记录的过期时间是 2026-12-05（今天 2026-11-05），token 本应有效，实际返回 401 —— 说明平台的会话模型是**服务端单活**，客户端持有的 token 不代表仍然有效。

### 2.4 修复建议

1. **token 退出 URL**：文件下载/预览改 `Cookie + HttpOnly` 或短时效一次性票据（`ticket`），登出改 `POST` body；
2. `localStorage` → `HttpOnly + Secure + SameSite` Cookie，避免 XSS 直接取 token；
3. 引入 `refresh_token`（或滑动续期），把 access token 缩短到 2 小时以内，双端策略统一；
4. 登出/改密后服务端**主动吊销该用户全部 token**（当前只吊销同侧），并在 401 响应里带 `errorCode` 区分「过期/被踢/无权限」；
5. 会话表记录设备指纹，支持「查看并踢出在线设备」。

---

## 3. 越权访问面（含动态验证）

### 3.1 候选面梳理（静态）

| 面 | 接口 | 对象参数 | 判断 |
| --- | --- | --- | --- |
| 课程详情 | `course-front/info/<courseId>` | 课程 id（公开课程库） | 课程本身公开，风险在「是否夹带他人学习状态」 |
| 课程进度 | `course-front/course-info-progress?courseId=` | 课程 id | 若返回他人进度则越权 |
| 我的课程 | `course-study-progress/personCourse-list` | 无对象参数 | 服务端按 token 取用户，`userId` 参数是否被采信是关键 |
| 文件 | `human/file/preview` / `human/file/download` | 文件 id（UUID） | 是否做资源归属校验是核心 |
| 管理端 | 逆向产物中**未见**独立 admin 域 | — | 管理端为独立系统，学员 token 无法触及（本次未评估其自身） |

### 3.2 动态验证记录（本账号，只读，未触达他人数据）

> 原始请求/响应已归档于 `docs/reverse/security-assessment-evidence.md`（可离线核对，无需复测）。

| # | 请求 | 结果 | 结论 |
| --- | --- | --- | --- |
| T1 | `GET course-front/info/999999999?source=1&type=1` | **422** `40206 Invalid input.` | 不存在与无权统一报 422，**不泄露对象存在性**；无越权 |
| T2 | `GET human/file/preview?id=<随机 UUID>` | **200**，body `null`（4 字节） | **不报错、不区分「不存在/无权限」** → 归属校验无法从外部确认，是 IDOR 观察点 |
| T3 | `GET personCourse-list?...&userId=999999999` | **200**，`recordCount=6`（与正常调用完全一致） | **服务端忽略客户端传入的 userId**，按 token 会话过滤 → **无水平越权** |
| T4 | `GET human/file/download?id=<随机 UUID>` | **404**，0 字节 | 与 T2 行为不一致：download 会区分不存在 |
| T5 | `GET course-front/course-info-progress?courseId=999999999` | **422** `900000 Invalid input.` | 不泄露；无越权 |
| T6 | `GET human/file/preview?id=<随机>` **不带 token** | **401** `Access is Denied` | 鉴权强制有效，接口非匿名可访问 |

### 3.3 风险分级

| 编号 | 问题 | 级别 | 说明 |
| --- | --- | --- | --- |
| Z-1 | `file/preview` 对任意 id 返回 200/null，与 `download` 的 404 语义不一致 | **中** | 错误处理掩盖「存在但无权」。若服务端未做归属校验，持有/猜到文件 UUID 即可读取他人附件；**本次边界内无法确认**（需他人 file id，不做） |
| Z-2 | 水平越权（personCourse-list 的 userId） | **无** | 正向结论：服务端按会话过滤，客户端传参被忽略 |
| Z-3 | 对象存在性泄露（课程 id） | **无** | 不存在课程统一 422，无法枚举有效 id |
| Z-4 | 管理端攻击面 | 信息 | 学员 token 与 admin 域隔离；管理端安全不在本次评估范围 |
| Z-5 | 学习类写接口（`start-progress` / `video-progress`）的对象校验 | **低** | 未做越权测试（写操作，且日志 id 与 token 绑定），建议平台侧自查日志归属 |

### 3.4 结论

在**只读、本账号**的范围内**没有复现出水平/垂直越权**：`userId` 注入被忽略、不存在的课程 id 被 422 拒绝、无 token 一律 401。唯一需要平台侧确认的是 `file/preview` 的归属校验——它对外表现为「任何 id 都 200」，这种"静默失败"设计使得外部无法自证其安全性，属于**需要代码审计确认的中风险点**。

### 3.5 修复建议

1. `file/preview` 与 `file/download` 统一错误语义：不存在 → 404，无权限 → 403，不要用「200 + null」隐式兜底；
2. 所有资源型接口（文件、学习记录、附件）在服务端按 `token 用户 + 资源 ACL` 双重校验，禁止仅凭 id 放行；
3. 文件 id 保持不可枚举（UUID/雪花 id），并考虑短时效签名 URL（`id + expire + sign`）；
4. 为写接口（`start-progress`/`video-progress`）增加「日志归属 = 当前用户」校验与审计日志。

---

## 4. 注册与风控

### 4.1 注册链路（静态还原）

接口定义（`app.js` 的 `key-config` 模块）：

```js
register:       u+"/"+i+"app-register",              // 提交注册
register_code:  u+"/"+i+"register-verification-code", // 发短信验证码
appConfirmMember: u+"/"+i+"app-confirm-member",       // 企业成员确认
verificationCode: u+"/"+i+"verification-code",        // 图形验证码
phoneVerificationCode: u+"/"+i+"validate-phone-code", // 手机号校验
errorCount:     u+"/"+i+"token/app-error-count",      // 登录错误计数（风控查询）
```

提交动作（`module-sys.js` 注册页 + `app.js` 的 action）：

```js
registerAction: (M,e) => POST register({ ...e, encrypt: !0 })   // ← 全字段 AES 加密
registerCodeAction: (M,e) => POST register_code(params: e)
confirmMemberAction: (M,e) => POST appConfirmMember(params: e)
```

流程与表单字段（`checkForm` 的必填链）：

| 顺序 | 字段 | 校验 |
| --- | --- | --- |
| 1 | `name`（姓名） | 必填 |
| 2 | `phoneNumber`（手机号） | 必填 + 手机号格式 |
| 3 | `captchaCode` / `formData.captcha`（图形验证码） | 必填 |
| 4 | `formData.pword`（密码） | 仅 required，**无长度/复杂度约束** |
| 5 | `formData.organizationCode`（**企业组织编码**） | 必填 |

提交成功后按平台配置决定去向（`websiteHost()`）：

```js
getWebConfByKeyAction("REGISTER_CONFIG&organizationId="+oid)
→ JSON.parse(value).audit_register
   case 1 → isSubmit = true      // 需人工审核
   case 0 → 直接跳登录            // 即时生效
```

### 4.2 风险分级

| 编号 | 问题 | 级别 | 说明 |
| --- | --- | --- | --- |
| R-1 | `organizationCode` 是账号归属的**唯一凭证**，自助注册仅凭它绑定企业 | **中** | 若编码可枚举（弱格式/连续编号）且 `audit_register=0`（关闭审核），即可注册进任意企业；本次**未实际枚举**（超出边界） |
| R-2 | 密码前端**无复杂度要求**（仅 required） | **中** | 弱口令可直接注册成功；服务端是否二次校验未知 |
| R-3 | 审核开关由平台侧配置（`audit_register`） | 信息 | 关闭时风控完全压在「图形码 + 短信码」上，一旦短信通道被刷即失控 |
| R-4 | 图形码 + 短信码双因子 | — | **正向**：前端无本地校验点可绕（都在服务端），环境有 captcha 接口 |
| R-5 | 登录错误计数接口（`token/app-error-count`） | **低** | 说明平台有错误计数风控；本账号试探返回 404（路径可能变更或需 POST），未进一步追究 |
| R-6 | 多账号数据隔离 | — | **正向**：`personCourse-list` 按 token 会话过滤，注入 `userId` 被忽略（见 §3 T3） |

### 4.3 验证码频控粒度（能确认的部分）

| 维度 | 结论 | 依据 |
| --- | --- | --- |
| 手机号 | **有**：同一手机号重复发码会被服务端拒绝（前端有 60s 倒计时，服务端另有 `errorCount` 机制） | 产物存在 `errorCount` 查询 + 发码失败提示分支 |
| 图形码 | **有**：`captcha?rid=` 前置校验，提交时带 `captchaCode` | 接口存在且必填 |
| 设备 / IP | **无法确认** | 产物中无设备指纹/风控 SDK 调用痕迹；服务端策略不可见 |

**未做**：不实际发短信、不爆破验证码——这会骚扰真实号码并触发风控，超出评估边界。频控的**真实强度必须由平台侧出具**（如「同号 60s/次、日 5 次、同 IP 日 20 次」）。

### 4.4 企业成员伪造可行性（静态结论）

`appConfirmMember`（企业成员确认）与 `organizationCode` 的关系在产物里没有额外签名/加密凭据，**归属完全由客户端提交的组织编码决定**。因此：

- 若服务端仅校验「编码存在」而不校验「该手机号是否属于该企业」→ 任何人都能注册进任意企业；
- 若服务端在提交后人工审核（`audit_register=1`）→ 可被审核环节拦下；
- 本次**未实际尝试**伪造他人企业编码（属越界），结论为**待平台侧确认的中风险设计缺陷**。

### 4.5 修复建议

1. 组织归属改为**服务端绑定**：注册时由企业管理员预先导入白名单（手机号/工号），注册仅做匹配，不靠客户端编码；
2. `organizationCode` 改为不可枚举（随机化），并校验「手机号 ∈ 该企业白名单」；
3. 注册接口增加**服务端密码强度校验**（长度 ≥ 10、含多字符类），并与登录侧一致；
4. 短信/图形验证码加**设备指纹 + IP 维度**限流，并公示频控策略；
5. `audit_register` 默认应为 **1（需审核）**，关闭审核需二次确认；
6. 注册失败文案统一化，避免通过错误码枚举"企业编码是否存在 / 手机号是否已注册"。

---

## 5. 客户端完整性

### 5.1 H5 产物可读性

| 指标 | 实测 | 含义 |
| --- | --- | --- |
| 产物体积 | `www-extracted` 173 MB，51 个业务 js | 结构完整可直接离线分析 |
| 主 bundle | `app.js` 1.74 MB，**单行**（换行 0） | webpack + uglify 压缩 |
| 标识符缩写 | 单字母标识符 **42 203**（严格正则 `(?<![\w$.])[A-Za-z](?![\w$])`）／**43 327**（`\b[A-Za-z]\b` 口径）；可读驼峰函数名 0 | 两种口径差异来自正则边界，均表明变量名已压缩 |
| **字符串处理** | **完全明文**：密钥 `d8cg8gVakEq9Agup` 1 处、`registerStudy` **6 处**、`ANTI_BRUSH`/`audit_register`/`enableUnique` 均可直接 grep 到 | **未做字符串加密/控制流混淆** |
| sourcemap | 业务代码 **无**；仅第三方 `static/pdf/viewer.js.map` | 正向：未泄露源码 |

结论：产物只做了**压缩**（让人不能直接改），没做**混淆保护**（阻止人读）。任何拿到 APK 或网页缓存的人，用 `grep` 就能定位密钥、接口、风控开关。

### 5.2 Android 侧：**存在商用加固（爱加密 iJiami）**

> **更正**：本节初版依据「jadx 只导出 5 个类」判定为「无壳空壳、无加固」，**该结论错误**。那 5 个类正是**壳本体**，真实 DEX 被加密后未被 jadx 解出。以下为复核后的结论。

| 检查项 | 结果 | 证据（`reverse/jadx-out/sources/s/h/e/l/l/`） |
| --- | --- | --- |
| 壳类型 | **爱加密（iJiami）** | `S.java:226-229` 释放 `assets/ijm_lib/<abi>/libexec.so`、`libexecmain.so`；`S.java:814` `Class.forName("com.ijm.dataencryption.DETool").getDeclaredMethod("loadDEso", String, String, String)` |
| 加载入口 | Application 覆写 `attachBaseContext` | `S.java:822` |
| native 加载 | `System.load(.../libexec.so)`、`System.loadLibrary("exec")` | `N.java:72-88` |
| DEX 解密装载 | native `ClassLoader al(ClassLoader, ApplicationInfo, ...)` + `mBoundApplication` 反射 + `CoreComponentFactory` 替换 | `A.java:29`、`A.java:91`、`A.java:24` |
| 完整性校验 | **有**：CRC32 校验 | `S.java:390` |
| 反 hook / 反调试 | **有**：读取 `/proc/self/maps` 扫描 | `S.java:554` |
| SSL Pinning | **不可评估** | 真实 DEX 未解密，无法断言有/无；初版「无 pinning」属**不可检视的断言，已撤回** |
| `android:debuggable` | 未观察到 | — |

结论：平台**有商用加固**，且带完整性校验与反调试检查。jadx 只有 5 个类的原因不是「原生层没代码」，而是**真实 DEX 仍处于加密状态**。

### 5.3 壳的保护边界（本节最关键）

壳只保护 **DEX / SO（原生层）**，**不保护 H5 assets**：

- `www-extracted`（173 MB，含全部业务逻辑、接口契约、AES 密钥）可从 APK 内**直接取出，无需脱壳**；
- 因此加固对**协议逆向与抓包解密零阻碍**——本报告 §1～§4 正是在未脱壳的前提下完成的。

攻击者面对的真实门槛是「改原生代码 / 绕过完整性校验」，而不是「看懂协议」。

### 5.4 WebView / 插件桥攻击面

`cordova_plugins.js` 注册 **44 个插件、37 个 clobbers**（都挂到 `window`）。这些是 **H5 侧**能力，壳不改变其暴露面：

| 插件 | 能力 | 风险 |
| --- | --- | --- |
| `cordova-plugin-file` / `file-opener2` / `file-transfer` | 本地文件系统读写、打开任意文件、文件上传下载 | 高能力，XSS 即可滥用 |
| `cordova-plugin-x-facedetect` | **人脸 `login` / `register`** | 生物特征数据面 |
| `jpush-phonegap-plugin` | 推送（可下发跳转） | 钓鱼跳转面 |
| `cordova-plugin-wechat` / `qqsdk` / `weibosdk` | 第三方 SDK | 供应链面 |
| `phonegap-plugin-barcodescanner` | 扫码 | 输入面 |
| `cordova-plugin-insomnia` | 屏幕常亮 | 刷课便利面 |
| `android-pluin`（自研，拼写即如此） | 仅 `ToastUtils.show` | 低（已核对 JS 桥） |

**核心含义**：H5 里任何一处 XSS（含富文本、第三方统计脚本、推送落地页）都能通过 Cordova 桥调用上述原生能力——这是 Cordova 架构的固有风险，防护依赖「页面白名单 + 只加载自家域名」。

### 5.5 攻击者成本判断（修正）

| 攻击目标 | 成本 | 说明 |
| --- | --- | --- |
| 读懂协议 / 找密钥 | **分钟级** | H5 明文，与壳无关 |
| 解密抓包 | **分钟级** | 密钥在 H5 |
| 改 H5 资源并重打包 | **中高**：需绕过壳的 CRC32 完整性与 maps 检查 | 初版「小时级」低估 |
| 分析 / 脱壳原生 DEX | **数天～数周**（取决于壳强度与启用档位） | 爱加密 `DETool`/`loadDEso` + ClassLoader 替换 |
| MITM | **未知**：pinning 是否存在无法确认 | 需脱壳或不可信代理环境动态验证 |

### 5.6 风险分级（修正）

| 编号 | 问题 | 级别 | 说明 |
| --- | --- | --- | --- |
| K-1 | **壳不保护 H5 assets**（密钥、接口契约、风控开关全明文） | **中** | 加固覆盖范围缺口；协议逆向零成本 |
| K-2 | 44 个 Cordova 插件暴露到 WebView | **中** | 任一 XSS 即可调原生文件、人脸、推送能力 |
| K-3 | H5 字符串明文（密钥/接口/开关） | **中** | 与 C-1 叠加，等于把服务端契约交给攻击者 |
| K-4 | SSL Pinning 状态**未知**（真实 DEX 不可读） | **待确认** | 初版「无 pinning」的断言已撤回 |
| K-5 | 人脸识别插件（`login`/`register`） | **待确认** | 未核实人脸图像/特征值的传输与存储方式，需平台侧说明 |
| K-6 | 业务代码无 sourcemap | — | **正向**：未额外泄露源码 |
| K-7 | 原生层有爱加密壳 + CRC32 完整性校验 + `/proc/self/maps` 检查 | — | **正向**：改包/脱壳有实质成本 |

### 5.7 修复建议（修正）

1. **把壳的覆盖范围扩展到 H5 assets**（爱加密支持 asset 加密）：把 AES 密钥、接口清单等敏感资源纳入加密范围——这是当前最大的缺口；
2. **确认 SSL Pinning**：通过脱壳或可信网络环境验证；若确实缺失则应补充（关键 API 域证书/公钥固定 + 备份证书）；
3. WebView 白名单收口：`allow-navigation` 仅自家域、禁止 `file://` 导航、关闭未使用插件（`facedetect`/`qqsdk`/`weibosdk` 若无业务需求应移除）；
4. 人脸数据：端侧加密传输、服务端只存特征值不存原图、单独授权协议；
5. **确认壳档位**：CRC32 + `maps` 扫描属基础能力，建议启用厂商的高级防脱壳/虚拟化保护；
6. **评估壳版本时效**：爱加密早期版本存在公开脱壳工具，需确认当前版本与更新策略；
7. 保持 sourcemap 不外发（现状正确）。
