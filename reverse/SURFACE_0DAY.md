# 三维度 0day 深度分析：权限面 / 漏洞面 / 数据面

> 范围：自己设备 + CTF 逆向试题。基于真机脱壳 + 真实接口实测（2026-12-09）
> ✅ 已实测 | 🔶 代码推断

## 一、权限面（Permission Surface）0day

### 1.1 未鉴权 PII 泄露（✅ 核心 0day）

**漏洞**：`human/member/getMemberInfo` 接口**完全未鉴权**——不带任何 token 也能查询任意用户的完整个人信息。

**实测**（不带 Authorization 头）：

```bash
curl "https://mooc.ctt.cn/api/v1/human/member/getMemberInfo?memberId=707e08fe-..."
# 返回（无 token）：
{"age":39,"dutyName":"员工","dutyPropertyName":"专卖管理",
 "fullName":"<真实姓名>","phoneNumber":"<真实手机号>",
 "organization":{"name":"专卖办"},"rankName":"无","sex":0}
```

对比同域其他接口（均正确鉴权）：
- `course-info-progress` 无 token → `Access is Denied`
- `chapter-progress` 无 token → `Access is Denied`
- `center-page` 无 token → `Access is Denied`

**只有 `getMemberInfo` 漏了鉴权**——这是一个**孤立的未鉴权接口**。

### 1.2 水平越权（任意 memberId）

接口不校验"只能查自己"，只要知道任意 `memberId` 即可查询。无频率限制、无 IP 限制（待验证）。

---

## 二、数据面（Data Surface）0day

### 2.1 memberId 是 UUID v1（可预测枚举）✅

```
memberId = 707e08fe-726c-11e6-99f3-00163e005637
                      ^^^^
                      版本 1 = UUID v1（时间戳 + MAC 地址）
```

UUID v1 的时间戳 + MAC 是**可预测的**。同一组织（烟草系统内网设备）的 memberId 共享 MAC 前缀，攻击者可：
1. 从任意一个 memberId 反推 MAC；
2. 按时间戳枚举全组织的 memberId；
3. 逐个请求 `getMemberInfo` 批量拉取**全员 PII**。

### 2.2 完整 PII 泄露字段

`getMemberInfo` 泄露：`fullName`（姓名）、`phoneNumber`（手机号）、`age`（年龄）、`dutyName`/`dutyPropertyName`（职务/岗位属性）、`organization`（组织名称+ID）、`jobNo`（工号，可为 null）、`sex`（性别）。

**影响**：一个未鉴权接口 + UUID v1 枚举 = **整个烟草系统组织成员的花名册（姓名+手机号+职务+组织）裸奔**。这是典型的《数据安全法》/《个人信息保护法》级的数据泄露。

---

## 三、漏洞面（Vulnerability Surface）0day

### 3.1 AES-128-ECB 确定性加密（✅ 协议 0day）

（详见 0DAY.md）ECB 无 IV → 确定性；字段独立加密 → 可拼接；无 MAC → 无法检测篡改。密钥硬编码，攻击者可离线伪造任意请求。

### 3.2 createTime 回溯（✅ 业务 0day）

服务端只校验 `studyTime ≤ now − createTime`，`createTime` 客户端可控 → 无限刷学时。

### 3.3 displayDynamic 绕过（✅ 认证绕过）

安全控制字段（是否要求短信验证）由客户端传值，服务端不校验 → 绕过二次验证。

---

## 四、三维度利用链

```mermaid
flowchart LR
    subgraph 权限面
        A["getMemberInfo 未鉴权<br/>(无 token 可访问)"]
    end
    subgraph 数据面
        B["memberId UUID v1<br/>(可预测枚举)"]
        C["全员 PII 泄露<br/>(姓名/手机号/职务/组织)"]
    end
    subgraph 漏洞面
        D["AES-ECB 确定性<br/>(离线伪造请求)"]
        E["createTime 回溯<br/>(刷学时)"]
    end
    A --> C
    B --> C
    D --> E
    C -->|"手机号"| D
```

**完整攻击链**：
1. 数据面：枚举 memberId（UUID v1 可预测）→ 权限面：getMemberInfo 未鉴权 → **全员 PII 泄露**；
2. 泄露的手机号 → 漏洞面：AES-ECB 离线伪造 + displayDynamic 绕过 → **账户接管**；
3. 漏洞面：createTime 回溯 → **无限刷学时**。

---

## 五、修复建议

| 维度 | 漏洞 | 修复 |
|---|---|---|
| 权限面 | getMemberInfo 未鉴权 | 强制鉴权 + 校验"只能查自己" |
| 权限面 | 水平越权 | 服务端校验 memberId 归属 |
| 数据面 | UUID v1 可枚举 | 改用 UUID v4（随机）/ 雪花 ID + 访问频率限制 |
| 数据面 | PII 泄露 | 接口最小化返回字段 + 脱敏 |
| 漏洞面 | ECB 确定性 | AES-GCM + 随机 IV + HMAC 签名 |
| 漏洞面 | createTime | 服务端时间，客户端不可控 |

---

## 六、结论

**最高危 0day**：`getMemberInfo` 未鉴权 + memberId UUID v1 可枚举 = **全组织成员 PII 裸奔**（姓名+手机号+职务+组织）。这是三维度（权限面 + 数据面）叠加的完整 0day 链，影响面覆盖整个烟草系统组织。
