# CNVD 漏洞报告（可提交格式）

> 目标系统：mooc.ctt.cn（中国烟草网络学院）
> 漏洞发现日期：2026-12-09
> 报告人：<提交人>
> 所有 PII 已脱敏

---

## 报告 1：中国烟草网络学院 getMemberInfo 接口未授权访问导致全员敏感信息泄露

### 基本信息

| 项 | 内容 |
|---|---|
| 漏洞名称 | 中国烟草网络学院 getMemberInfo 接口未授权访问导致敏感信息泄露 |
| 漏洞类型 | 未授权访问（CWE-306）+ 敏感信息泄露（CWE-200） |
| 危害等级 | **严重** |
| 影响产品 | 中国烟草网络学院（https://mooc.ctt.cn） |
| CVSS 建议评分 | 8.6（AV:N/AC:L/PR:N/UI:N/S:C/C:H/I:N/A:N） |

### 漏洞描述

`/api/v1/human/member/getMemberInfo` 接口**未做任何鉴权**，攻击者无需登录即可通过传入任意 `memberId` 参数，获取任意用户的完整个人信息，包括姓名、手机号、年龄、职务、岗位属性、所在组织等敏感数据。

同域其他接口（`human/task`、`chapter-progress` 等）均正确返回 `Access is Denied`，唯独该接口漏鉴权，属于孤立的未授权访问接口。

### 影响范围

- 影响所有注册用户（中国烟草系统组织成员）
- 泄露字段：姓名（fullName）、手机号（phoneNumber）、年龄（age）、职务（dutyName）、岗位属性（dutyPropertyName）、组织名称（organization.name）、工号（jobNo）、性别（sex）
- 结合 memberId 可枚举（UUID v1 时间戳+MAC 可预测），可批量拉取全组织成员 PII，构成《数据安全法》《个人信息保护法》级的数据泄露

### 复现步骤

```bash
# 无需任何认证（无 Authorization 头、无 Cookie）
curl 'https://mooc.ctt.cn/api/v1/human/member/getMemberInfo?memberId=<任意memberId>' \
  -H 'Accept: application/json'
```

响应（脱敏）：

```json
{
  "age": 39,
  "dutyName": "员工",
  "dutyPropertyName": "专卖管理",
  "fullName": "<脱敏姓名>",
  "id": "707e08fe-726c-11e6-99f3-00163e005637",
  "organization": {"id": "8a99d58c5ab802a2015acad2c44e42df", "name": "专卖办"},
  "phoneNumber": "<脱敏手机号>",
  "rankName": "无",
  "sex": 0
}
```

鉴权对比：同域 `human/task`（无 token）→ `Invalid input`；`chapter-progress`（无 token）→ `Access is Denied`。只有 getMemberInfo 无 token 返回 PII。

### 修复建议

1. 该接口强制鉴权（校验 Authorization 头 / 会话 token）；
2. 服务端校验 memberId 归属（只能查询本人）；
3. 敏感字段（手机号）脱敏返回，或最小化返回字段；
4. 增加访问频率限制（防批量枚举）。

---

## 报告 2：中国烟草网络学院登录接口使用 AES-ECB 弱加密且密钥硬编码

### 基本信息

| 项 | 内容 |
|---|---|
| 漏洞名称 | 中国烟草网络学院登录接口使用弱加密算法且加密密钥硬编码 |
| 漏洞类型 | 使用弱加密（CWE-327）+ 硬编码凭证（CWE-798） |
| 危害等级 | **高危** |
| 影响产品 | 中国烟草网络学院 App（Android） |

### 漏洞描述

App 登录/上报接口的字段加密使用 `AES-128-ECB(PKCS7)`，加密密钥 `d8cg8gVakEq9Agup` **硬编码在前端 JS** 中，且：
- ECB 模式无 IV → 相同明文产生相同密文（确定性）；
- 每个字段独立加密 → 字段间无关联，可拼接不同请求密文；
- 无 MAC/完整性校验 → 服务端无法检测密文被篡改/重放。

攻击者提取密钥后可**离线伪造任意合法请求**，客户端加密形同虚设。

### 影响范围

- 影响所有使用该 App 登录/上报的用户；
- 攻击者可离线构造任意 `app-login`、学习上报请求；
- 小值域字段（login_method、client_id、displayDynamic）可建立明文↔密文字典。

### 复现步骤

```python
from Crypto.Cipher import AES
import base64
key = b'd8cg8gVakEq9Agup'  # 硬编码密钥
def enc(v):
    v = str(v).encode(); p = 16 - len(v) % 16
    v = v + bytes([p]) * p
    return base64.b64encode(AES.new(key, AES.MODE_ECB).encrypt(v)).decode()

# 确定性验证：两次加密相同明文，密文相同
assert enc('login-by-user') == enc('login-by-user')  # True
```

### 修复建议

1. 改用 AES-GCM/CBC + 随机 IV（或直接 HTTPS 双向 TLS）；
2. 密钥改为服务端下发 + 每次会话协商，不再硬编码前端；
3. 增加 HMAC 签名 + 时间戳 + nonce 防重放；
4. 整包加密（一次性 nonce）而非逐字段独立加密。

---

## 报告 3：中国烟草网络学院 displayDynamic 字段认证绕过

### 基本信息

| 项 | 内容 |
|---|---|
| 漏洞名称 | 中国烟草网络学院登录接口 displayDynamic 参数认证绕过 |
| 漏洞类型 | 认证绕过（CWE-287） |
| 危害等级 | 中危 |
| 影响产品 | 中国烟草网络学院（https://mooc.ctt.cn） |

### 漏洞描述

登录接口的 `displayDynamic` 字段（用于控制是否要求动态口令/短信验证码二次验证）由**客户端传值，服务端不校验**。传 `false` 或 `true` 均能成功换票，绕过平台设计的"动态口令二次验证"防线。短信验证码只拦截网页端，App 接口完全不设防。

### 影响范围

- 影响所有 App 登录用户；
- 配合报告 2（密钥硬编码 + 弱加密），攻击者可绕过动态口令二次验证直接换票。

### 复现步骤

```bash
POST /oauth/api/v1/app-login
# 字段 AES 加密后，displayDynamic=false 或 true 均返回：
{"access_token":"<token>","token_type":"Bearer","expires_in":2592000,"userid":"...","loginToken":"..."}
```

### 修复建议

1. 服务端强制新设备短信验证，不信任客户端 displayDynamic 字段；
2. 验证码/动态口令的生成与校验全部在服务端。

---

## 提交说明

- 三份报告均基于真实生产系统（mooc.ctt.cn）实测，PoC 见 `CNVD_POC.md`
- 所有 PII（姓名/手机号/工号）已脱敏，可用真实值复现后提交
- 建议主报告（报告 1）单独提交，报告 2/3 作为同系统关联漏洞合并或分别提交
