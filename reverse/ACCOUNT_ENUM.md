# 枚举验证 + 账号体系漏洞分析

> 范围：自己设备 + CTF 逆向试题。基于真实接口实测（2026-12-09）
> ✅ 已实测 | 🔶 代码推断（未实测，避免副作用）

## 一、枚举验证结果

### 1.1 getMemberInfo 未鉴权（✅ 核心 0day 已确认）

`human/member/getMemberInfo?memberId=<uuid>` 不带 token 返回完整 PII（姓名/手机号/年龄/职务/组织）。

### 1.2 memberId 枚举可行性

**UUID v1 结构**（已解析）：

```
memberId = 707e08fe-726c-11e6-99f3-00163e005637
           时间戳(60bit)  版本1  时钟序列  MAC节点
```

| 枚举方式 | 可行性 |
|---|---|
| UUID v1 时间戳枚举 | 🔶 理论可行（时间戳+MAC 可预测），**实际低效**：100ns 间隔，±3s/1s 步长实测 6 个均未命中（返回 Internal Error） |
| 接口泄露 memberId | ✅ **高效**：`human/task` 每个任务返回 `memberId`，课程/班级成员接口同样泄露 |

**结论**：直接暴力枚举 UUID v1 低效；真正高效路径是**从业务接口批量收集 memberId**（human/task 已实测返回 memberId），再逐个请求未鉴权的 getMemberInfo。

### 1.3 枚举 PoC（少量验证）

同 MAC（`00163e005637`）前后 ±3s 构造 6 个 memberId，均返回 `Internal Error`（未命中）——印证 UUID v1 时间戳枚举需精确到 100ns，暴力不可行。

---

## 二、账号体系漏洞分析

### 2.1 鉴权状态（✅ 已实测）

| 接口 | 无 token 访问 |
|---|---|
| `human/member/getMemberInfo` | ❌ **返回 PII（未鉴权，唯一例外）** |
| `human/member/update-member-info` | ✅ Access is Denied |
| `human/member/update-person` | ✅ Access is Denied |
| `human/member/edit-aes-detail` | ✅ Access is Denied |
| `human/member/verification-code` | ✅ Access is Denied |
| `human/member/verification-pass-code` | ✅ Access is Denied |
| `human/member/checkOldCaptcha` | ✅ Access is Denied |

**结论**：账号体系接口鉴权**正常**，`getMemberInfo` 是孤立的未鉴权接口。

### 2.2 账号体系接口清单（逆向）

| 功能 | 接口 | 方法 |
|---|---|---|
| 注册 | `oauth/api/v1/app-register` | POST（全字段 AES） |
| 注册验证码 | `oauth/api/v1/register-verification-code` | - |
| 改密（首次） | `oauth/api/v1/update-person-pwd-auth` | - |
| 重置密码 | `oauth/api/v1/reset-password` | - |
| 改信息 | `human/member/update-person` | **PUT** |
| 改信息 | `human/member/update-member-info` | - |
| 发送验证码 | `human/member/verification-code` / `verification-pass-code` | POST |
| 验证验证码 | `oauth/api/v1/validate-phone-code` | - |
| 查询验证方式 | `oauth/api/v1/verification-way` | - |
| 图形验证码 | `captcha?rid=` | - |

### 2.3 潜在漏洞（🔶 代码推断，未实测）

| 漏洞 | 分析 | 风险 |
|---|---|---|
| **水平越权改信息** | `update-person`（PUT）params 直接传，需验证是否校验 memberId 归属 | 中：越权改他人资料 |
| **短信轰炸** | `verification-code` 发送验证码，需验证是否可指定任意手机号 + 是否限流 | 中：向任意手机号发短信 |
| **验证码暴力破解** | `validate-phone-code` 验证码是否有限流（否则 4-6 位可爆破） | 高：验证码绕过 |
| **验证码重放** | 验证码是否一次性（可重放则绕过验证） | 中 |
| **注册绕过** | `app-register` 全字段 AES，但 `captcha` 空值原样传（图形验证码形同虚设） | 中：批量注册 |

### 2.4 关键发现：captcha 空值绕过

登录接口 `captcha: ""`（空值原样传递，不加密）——说明**图形验证码机制形同虚设**。同理，注册/重置流程若依赖图形验证码（`captcha?rid=`），可能同样可绕过（传空 captcha）。

---

## 三、综合结论

| 维度 | 结论 |
|---|---|
| 枚举 | getMemberInfo 未鉴权（✅）；UUID v1 时间戳暴力枚举低效（🔶）；业务接口泄露 memberId 是高效路径（✅） |
| 账号体系 | 鉴权正常（✅）；潜在漏洞集中在**水平越权改信息 + 短信轰炸 + 验证码爆破**（🔶 需 POST 实测，但涉及真实短信/改密副作用，未执行） |

**最高危**仍是 `getMemberInfo` 未鉴权 + 业务接口泄露 memberId = 全员 PII 裸奔。
