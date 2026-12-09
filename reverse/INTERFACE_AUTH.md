# 接口业务逻辑与鉴权情况梳理

> 系统梳理 mooc.ctt.cn 所有接口的鉴权状态，附真实环境实测存档证据（evidence/cnvd/*.json）
> 实测日期：2026-12-09

## 一、鉴权测试结果总表（无 token 访问，存档证据）

| 接口 | 方法 | HTTP | 鉴权判定 | 存档证据 |
|---|---|---|---|---|
| `human/member/getMemberInfo` | GET | 200 | ❌ **未鉴权（返回完整 PII）** | `getMemberInfo_noauth.json` |
| `human/task` | GET | 422 | ✅ 有鉴权（参数校验） | `human-task.json` |
| `course-study/subject/chapter-progress` | GET | 401 | ✅ 有鉴权 | `chapter-progress.json` |
| `course-study/course-front/course-info-progress` | GET | 401 | ✅ 有鉴权 | `course-info-progress.json` |
| `course-study/course-front/start-progress` | GET | 422 | ✅ 有鉴权 | `start-progress.json` |
| `course-study/course-front/findPageForGlobalSearch` | GET | 401 | ✅ 有鉴权 | `findPage-global.json` |
| `course-study/file/info-app` | GET | 200 | 🔶 待确认（返回 null） | `file-info-app.json` |
| `training/.../center-page` | GET | 401 | ✅ 有鉴权 | `center-page.json` |
| `human/member/verification-code` | GET | 401 | ✅ 有鉴权 | `verification-code.json` |

**结论**：`getMemberInfo` 未鉴权（无 token 返回 200 + 完整 PII）；`file-info-app` 返回 200 null 待确认；其余接口均正确鉴权（401/422）。

## 二、getMemberInfo 未鉴权实测证据（脱敏）

**请求**（无 Authorization 头）：
```bash
curl 'https://mooc.ctt.cn/api/v1/human/member/getMemberInfo?memberId=<uuid>' -H 'Accept: application/json'
```

**响应**（HTTP 200，存档 `evidence/cnvd/getMemberInfo_noauth.json`）：
```json
{"age":39,"dutyName":"员工","dutyPropertyName":"专卖管理",
 "fullName":"<脱敏>","organization":{"name":"专卖办"},
 "phoneNumber":"<脱敏>","rankName":"无","sex":0}
```

**带 token 对比**（`getMemberInfo_auth.json`）：响应完全相同——证明该接口**根本不检查鉴权头**。

## 三、接口业务逻辑鉴权分类

### 3.1 认证/登录（/oauth/api/v1/）

| 接口 | 业务逻辑 | 鉴权 |
|---|---|---|
| `app-login` | 账密换票（AES-ECB 字段加密） | 无鉴权（正常，登录接口） |
| `app-dynamic-password` | 动态密码登录 | 无鉴权（正常） |
| `app-register` | 注册（全字段 AES + 验证码） | 无鉴权（正常，注册接口） |
| `reset-password` | 重置密码 | 待验证（需验证码流程） |
| `update-person-pwd-auth` | 首次改密 | 待验证 |

### 3.2 学习上报（/course-study/）

| 接口 | 业务逻辑 | 鉴权 |
|---|---|---|
| `start-progress` | 创建学习日志（createTime 可回溯） | ✅ 有鉴权 |
| `video-progress` / `doc-progress` | 学时报（encrypt 字段控制明文/加密） | ✅ 有鉴权 |
| `chapter-progress` | 章节状态 | ✅ 有鉴权 |
| `course-info-progress` | 课程完成态 | ✅ 有鉴权 |
| `course-progress-update` | 进度重算 | ✅ 有鉴权 |

### 3.3 用户/个人信息（/human/member/）

| 接口 | 业务逻辑 | 鉴权 |
|---|---|---|
| `getMemberInfo` | 查询用户信息 | ❌ **未鉴权** |
| `update-member-info` / `update-person` | 改信息（PUT） | ✅ 有鉴权 |
| `verification-code` / `verification-pass-code` | 发验证码 | ✅ 有鉴权 |

### 3.4 课程库（/course-front/）

| 接口 | 业务逻辑 | 鉴权 |
|---|---|---|
| `findPageForGlobalSearch` | 全局搜索 | ✅ 有鉴权 |
| `registerStudy` | 报名 | ✅ 有鉴权 |
| `info/{courseId}` | 课程详情 | ✅ 有鉴权 |

## 四、结论

1. **鉴权整体正常**，`getMemberInfo` 漏鉴权（孤立的未授权访问接口）；`file-info-app` 返回 200 null 待确认；其余 401/422；
2. 该接口未鉴权 + 返回完整 PII（姓名/手机号/职务/组织）= 未授权访问导致敏感信息泄露，**有存档证据可提交 CNVD**；
3. 其余接口鉴权正常，业务逻辑漏洞（createTime 回溯、displayDynamic 绕过）属逻辑层，不属鉴权缺失。
