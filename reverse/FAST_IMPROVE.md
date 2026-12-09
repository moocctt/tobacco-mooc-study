# 快刷脚本改进分析（刷课角度）

> 基于逆向成果（反作弊/学时口径/课程体系/结算机制）对照现有油猴脚本（fast + unattended）
> 结论：两个脚本对「我的课程」链路已完善，但对「课程库/班级」链路存在关键缺失

> [!NOTE]
> **状态更新（2026-12）**：改进点 1 已在 main 分支 commit `d632063` 落地（课程库全字段 AES-128-ECB），
> web `e617800` / tui `2e22651`+`c992a4d` / extension `cd5b994` / skill 分支同步补课程库协议。
> 下表的「现状」列保留当时的分析快照，不代表当前代码状态；请以各分支最新提交为准。

## 改进点总览

| # | 改进点 | 严重度 | 现状（分析时快照） | 当前状态 |
|---|---|---|---|---|
| 1 | 课程库全字段 AES 加密缺失 | 🔴 高（功能失效） | 脚本无 AES 函数，明文 422 失败 | ✅ 已修复（main `d632063`，全分支收敛） |
| 2 | 课程层完成态复核不足 | 🟡 中（误报完成） | 只看小节 finishStatus | ✅ 已实现 waitCourseFinish 轮询 courseFinish |
| 3 | 学时口径档位未严格约束 | 🟡 中（精度） | 生活化档位，未按工作档位 | ⚠️ 未改（产品层权衡） |
| 4 | 单端冲突 90902 处理 | 🟡 中（稳定性） | 需确认 | ✅ 已实现 createTokenHunter + AUTH_CODES 处理 |
| 5 | 班级 graduateStatus 判定 | 🟡 中 | 展开课程，判定需确认 | ✅ 已实现 classFinish + waitClassFinish 查 [3,4] |

---

## 改进点 1：课程库全字段 AES 加密（🔴 关键）

**逆向依据**（analysis.md 实测）：

| 课程体系 | clientType | 上报方式 |
|---|---|---|
| 我的课程 | 1 | `encrypt=false` 明文 |
| 课程库 | 0 | **全字段 AES**（无 encrypt 字段，明文 422 拒绝） |

**现状（分析时快照，已过时）**：`fast.user.js` / `unattended.user.js` 均**无 AES 加密函数**（grep `createCipheriv/AES/CryptoJS` 计数 0），所有上报统一 `encrypt: "false"` 明文。课程库课程（`registerStudy` 报名、`library=true` 路径）会因明文上报被 422 拒绝。

**当前状态（2026-12）**：main 分支 commit `d632063` 已在两个油猴脚本内联纯 JS AES-128-ECB，
`library=true` 路径走 `buildReportData()` 全字段加密、无 `encrypt` 字段；对应测试 `tests/aes.test.js` 20 项全绿。
其他分支（web/tui/extension/skill）已按各自技术栈实现同一协议，详见各分支提交。本节下方的实现代码仅为当时的建议草案。

**改进**：新增 AES-128-ECB 加密（复用 `mooc_inject.py` 的密钥 `d8cg8gVakEq9Agup`），课程库课程上报时：

```js
// 课程库 video-progress：每个字段值单独 AES-128-ECB(PKCS7)->Base64，无 encrypt 字段
const enc = (v) => {
  const key = "d8cg8gVakEq9Agup";
  // AES-128-ECB PKCS7 + Base64（WebCrypto 或 CryptoJS）
  ...
};
data = { logId: enc(logId), studyTime: enc(step), lessonLocation: enc(...), resourceTotalTime: enc(...) };
// 注意：课程库「无 encrypt 字段」，不要传 encrypt=false
```

字段清单（analysis.md §7.1）：`logId`/`lessonLocation`/`studyTime`/`resourceTotalTime`/`organizationId`/`singleMark`/`entrance`。

---

## 改进点 2：课程层完成态复核（🟡）

**逆向依据**：平台把「小节完成」和「课程/专题完成」分开维护：
- `chapter-progress` 的 `finishStatus ∈ {2,4}` 只说明小节完成；
- 课程层完成态要只读查 `course-front/course-info-progress?ids=<courseId>`；
- 平台异步复核 **2~18 分钟**，客户端无法催，只能轮询。

**现状**：`settleNested` tries=4 重试，但只看小节状态，未轮询课程层完成态。

**改进**：小节全部完成后，轮询 `course-info-progress` 直到课程层完成态确认，未确认时提示「稍后刷新复核」，而非报成功（避免误报 + 重复消耗额度）。

---

## 改进点 3：学时口径档位（🟡）

**逆向依据**：
- 工作档位容量：3/5/8/12 h；
- 日累计上限 24h（连续 3 次 QuotaExhausted 熔断）；
- 年度自评看「集中培训 90h」，只有培训班计入，网络自学不替代。

**现状**：有「生活化档位」（阈值→文案）+ 24h 提醒，但未按工作档位（3/5/8/12h）规划当日刷课总量。

**改进**：按工作档位容量 − 当日已学 = 本次可补，超 24h 熔断；区分「培训班（计入集中培训）」与「网络自学」，优先刷培训班。

---

## 改进点 4：单端冲突 90902（🟡）

**逆向依据**：
- 90901/90902 = 单端登录冲突（新 token 挤掉旧会话）；
- `ANTI_BRUSH_COURSE_MECHANISM` 检测多端同时学习（心跳 WS 与网页端同开触发「禁止多开」）。

**现状**：脚本通过 token hunter 捕获令牌，但需确认对 90902 的优雅处理（是提示重登还是静默重试）。

**改进**：捕获 90902 时明确提示「账号已在另一设备登录」，避免脚本在挤下线状态下空转刷课失败；刷课时避免与网页端同时在线（心跳 WS 独占单端会话）。

---

## 改进点 5：班级 graduateStatus 判定（🟡）

**逆向依据**：班级（businessType=5）完成态要读 `training/student/class-student/front/center-page` 的 `graduateStatus`，`graduateStatus ∈ {3,4}` 才算班级完成；不要把 classId 直接当 courseId 调 register/start-progress。

**现状**：脚本已展开班级在线课程（`businessType=5` → activity-list），但需确认是否校验 graduateStatus。

**改进**：班级刷完后读 `center-page` 的 graduateStatus，∈{3,4} 才算完成，否则提示复核。

---

## 结论

核心链路（我的课程 clientType=1 明文）已完善（createTime 回溯 + flush 终报 + 核验 + 冲突重试 + 日配额）。

改进点 1（课程库 AES）曾导致「课程库」整条链路刷课失败，是当时最高优先级的功能性 bug，**现已修复**（main `d632063` 及全分支同步）；其余为可靠性/精度改进。
