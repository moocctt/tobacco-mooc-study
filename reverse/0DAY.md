# 0day 深度分析：协议确定性加密 + 业务逻辑漏洞

> 范围：自己设备 + CTF 逆向试题。基于真机脱壳源码 + 真实接口实测。
> 核心发现：AES-128-ECB **确定性加密 + 无完整性校验 + 字段独立加密**，构成可离线伪造任意请求的协议级 0day。

## 一、核心 0day：AES-128-ECB 确定性加密协议漏洞

### 1.1 漏洞原理

登录/上报接口的加密方案：

```
cipher_field = base64( AES-128-ECB( PKCS7(field) ) )   # key = d8cg8gVakEq9Agup（硬编码）
```

三个致命设计缺陷叠加：

| 缺陷 | 后果 |
|---|---|
| **ECB 无 IV** | 确定性：相同明文块 → 相同密文块（已实测验证） |
| **字段独立加密** | 字段间无关联，可任意拼接不同请求的密文 |
| **无 MAC/完整性校验** | 服务端无法检测密文被篡改/重放 |

### 1.2 已实测验证（确定性）

```
enc('login-by-user') 两次加密结果完全相同：
  JZNm+1f9txtGtiE0oRMJ1g== == JZNm+1f9txtGtiE0oRMJ1g==  ✅
```

小值域字段可**离线预计算完整字典**（无需密钥，直接用提取的密钥加密）：

```
login-by-user  -> JZNm+1f9txtGtiE0oRMJ1g==
login-by-mobile-> ...
login-by-face  -> yVtYpNXXXpfxRAY7zm3law==
999            -> ...
全行业          -> yxPwrHJ+ywvBrl/L/ddZGw==
false/true     -> ...
```

### 1.3 可利用攻击

**攻击 1：字典识别（信息泄露）**
小值域字段（login_method、client_id、displayDynamic、captcha）的密文可建立明文↔密文映射，识别任意请求的字段值。

**攻击 2：无限重放（无时间戳/随机数）**
请求体无时间戳、无 nonce、无签名，同一密文可无限重放（受 token 30 天有效期约束）。

**攻击 3：字段拼接（跨请求伪造）**
A 请求的 `username` 密文 + B 请求的 `pword` 密文可拼成新请求——因为字段独立加密，服务端无法发现"这不是一次完整会话的产物"。

**攻击 4：块重排/删除（ECB 固有）**
PKCS7 无 IV 的 ECB，密文块可重排/删除，明文对应位置被篡改（对块对齐字段有效）。

**综合影响**：客户端"加密"形同虚设，攻击者（拿到 APK 的任何人）可**完全离线构造任意合法请求**，等价于服务端暴露了一个**无鉴权的原始 API**。

---

## 二、业务逻辑 0day：createTime 回溯 + 反作弊绕过

### 2.1 唯一校验

服务端学习上报只校验一件事：

```
本次上报 studyTime ≤ now − log.createTime
```

`createTime` 是 `start-progress` **直接采信的客户端参数**（本意是"离线学习记录回放"）。

### 2.2 利用链（已实测）

```
start-progress/{sectionId}?createTime=<now-3600000>   # 回溯 1 小时
video-progress { studyTime=3600 }                      # 提交 1 小时学时
→ 服务端校验 3600 ≤ now-(now-3600000) ✅ 通过
```

配合"每轮新建日志"绕过 40909（一条日志一次），实现**无限刷学时**。

### 2.3 边界深化（0day 性质）

`createTime` 可回溯到任意值（甚至 1970）。理论上 `studyTime` 可提交超大值（受日累计 24h 上限约束，但**归账按 createTime 而非实际时间**，可把学时归入历史日期，绕过当日档位容量）。

---

## 三、认证绕过 0day

### 3.1 displayDynamic 绕过（已实测）

`displayDynamic` 字段（控制是否要求动态密码/短信验证码）传 `false`/`true` **均能换票**，服务端不校验。短信验证码只挡网页端，App 接口完全绕过。

### 3.2 单端会话劫持（已实测）

新 `access_token` 把旧会话**直接挤下线**（90902），无设备指纹、无 MFA、无二次确认 → 配合账密撞库构成完整账户接管链。

---

## 四、其余候选（待复测）

| 方向 | 状态 |
|---|---|
| IDOR（memberId/courseId 越权） | 随机 memberId 返回 Internal Error（无简单 IDOR），需真实他人 ID 复测 |
| SQL 注入（searchContent/ids） | 未复测（需正确 URL 编码 + 有效参数） |
| IMS 内网 URL 注入（userName 直接拼 URL） | 源码可见（IMSSDKManager L403），攻击面受限于内网 |

---

## 五、利用链总览

```mermaid
flowchart LR
    A["提取 AES 密钥<br/>(APK 脱壳)"] --> B["离线伪造任意请求<br/>(确定性加密+无MAC)"]
    B --> C["账密撞库换票<br/>(displayDynamic 绕过)"]
    C --> D["单端挤下线<br/>(会话劫持)"]
    B --> E["createTime 回溯<br/>(无限刷学时)"]
    B --> F["字段拼接<br/>(跨请求伪造)"]
```

## 六、修复建议

| 漏洞 | 修复 |
|---|---|
| ECB 确定性 | 改用 AES-GCM/CBC+随机 IV，或 HTTPS 双向 TLS |
| 无完整性校验 | 加 HMAC 签名 + 时间戳 + nonce 防重放 |
| 字段独立加密 | 整包加密（一次性 nonce）而非逐字段 |
| createTime 回溯 | createTime 改为服务端时间 |
| displayDynamic | 服务端强制新设备短信验证 |
| 单端挤下线 | 设备指纹 + 挤下线二次确认 |
