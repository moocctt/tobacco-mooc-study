# CNVD 漏洞候选清单（盘点）

> 目标：筛选 mooc.ctt.cn 上可提交 CNVD 的高危严重漏洞
> 依据：reverse/ 文档（SURFACE_0DAY / 0DAY / REDTEAM / ACCOUNT_ENUM）+ 真实环境实测

## 候选清单（按可提交优先级）

| # | 漏洞 | CWE | 级别 | CNVD 可提交性 | 实测状态 |
|---|---|---|---|---|---|
| 1 | getMemberInfo 未授权访问 + PII 泄露 | CWE-306 + CWE-200 | **严重** | ✅ 明确可提交 | ✅ 已实测 |
| 2 | AES-128-ECB 弱加密 + 密钥硬编码 | CWE-327 + CWE-798 | **高危** | ✅ 可提交 | ✅ 已实测 |
| 3 | displayDynamic 认证绕过 | CWE-287 | 中高危 | ✅ 可提交 | ✅ 已实测 |
| 4 | 单端会话挤下线（会话管理） | CWE-384 | 中 | △ 辅助提交 | ✅ 已实测 |
| 5 | createTime 回溯刷学时 | 业务逻辑 | 高（业务） | ❌ CNVD 不收（非安全漏洞） | ✅ 已实测 |

## 候选详情

### 候选 1：getMemberInfo 未授权访问 + PII 泄露（严重 · 主报告）

**漏洞**：`GET /api/v1/human/member/getMemberInfo?memberId=<uuid>` 未鉴权，任意 memberId 返回完整 PII。

**泄露字段**：fullName（姓名）、phoneNumber（手机号）、age（年龄）、dutyName/dutyPropertyName（职务/岗位属性）、organization（组织名称+ID）、jobNo（工号）、sex（性别）。

**实测**（无 Authorization 头）：
```
curl "https://mooc.ctt.cn/api/v1/human/member/getMemberInfo?memberId=<uuid>"
→ {"age":39,"fullName":"<姓名>","phoneNumber":"<手机号>","organization":{"name":"专卖办"},...}
```

**影响**：未授权访问 + memberId 可枚举（UUID v1 / 业务接口泄露）= 全组织成员 PII 裸奔，违反《数据安全法》《个人信息保护法》。

### 候选 2：AES-128-ECB 弱加密 + 密钥硬编码（高危）

**漏洞**：登录/上报接口用 `AES-128-ECB(PKCS7)` 每字段独立加密，密钥 `d8cg8gVakEq9Agup` 硬编码于 H5 前端，无 IV、无 MAC。

**实测**：`enc('login-by-user')` 两次结果相同（ECB 确定性），小值域字段可预计算字典。

**影响**：客户端加密形同虚设，攻击者可离线伪造任意请求，等价于无鉴权原始 API。

### 候选 3：displayDynamic 认证绕过（中高危）

**漏洞**：`displayDynamic`（控制是否要求动态口令/短信验证）传 false/true 均能换票，服务端不校验。

**影响**：绕过平台"动态口令二次验证"设计。

### 候选 4：单端会话挤下线（中 · 辅助）

**漏洞**：新 access_token 直接把旧会话挤下线（90902），无设备指纹、无二次确认。

**影响**：账户接管链的一环（配合撞库）。

## 结论

**主报告**：候选 1（getMemberInfo 未授权访问）——最明确、最严重、最易复现，作为 CNVD 主提交。

**辅助报告**：候选 2（弱加密+密钥硬编码）——技术深度高，CNVD 收录率高。

**合并提交**：候选 3+4 作为同一系统的认证/会话管理问题，并入主报告或单独中危报告。
