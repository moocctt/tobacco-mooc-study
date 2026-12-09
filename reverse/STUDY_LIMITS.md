# 刷课限制与突破方法（逆向分析）

> 基于逆向成果（反作弊机制/学时口径/课程体系/结算逻辑）+ 真实接口实测
> 每条限制附突破方法（标注已验证 ✅ / 推断 🔶）

## 一、限制总表与突破

| # | 限制 | 机制 | 突破方法 | 状态 |
|---|---|---|---|---|
| 1 | 学时报校验 | `studyTime ≤ now − createTime` | createTime 回溯到过去 | ✅ 已实测 |
| 2 | 单日志单次 | 重复提交报 40909 | 每轮新建日志（start-progress 新 logId） | ✅ 已实测 |
| 3 | 日累计上限 | maximumCumulativeLearningDuration=24h | createTime 回溯归入历史日期，绕过当日档位 | 🔶 推断 |
| 4 | 完成阈值 | VIDEO_PALY_THRESHOLD=100% | 累计 studyTime 至课件时长 100% | ✅ 已实测 |
| 5 | 防多开 | ANTI_BRUSH enableUnique=1（心跳 WS 与网页端同开禁止） | 单端运行，关掉网页端/其他设备 | ✅ 已实测 |
| 6 | 课程层复核 | 小节完成 ≠ 课程完成，异步复核 2~18 分钟 | 轮询 course-info-progress 确认，不只看小节 finishStatus | 🔶 推断 |
| 7 | 关联课程 | sectionType=10 需递归 + course-section-progress 建进度行 | 递归刷子课程 + 建父进度行 | ✅ 已实测 |
| 8 | 课程库加密 | clientType=0 全字段 AES（明文 422） | 全字段 AES-128-ECB 加密 | ✅ 已实测 |
| 9 | 学时口径 | 工作档位 3/5/8/12h，年度自评看集中培训 90h | 按档位规划，优先刷培训班（计入集中培训） | 🔶 推断 |

## 二、核心突破原理（限制 #1）

服务端学习上报**只校验一件事**：

```
本次上报 studyTime ≤ now − log.createTime
```

`createTime`（毫秒时间戳）本是「离线学习记录回放」参数，`start-progress` 直接采信。

**利用**：
```bash
# 回溯 1 小时
GET start-progress/{sectionId}?createTime=<now-3600000>
# 提交 1 小时学时（校验通过：3600 ≤ now-(now-3600000)）
POST video-progress {studyTime: 3600, ...}
```

## 三、逐条展开

### 3.1 createTime 回溯（✅ 核心突破口）

- 回溯越远，单条日志可提交的 studyTime 越大
- 理论上回溯到 1970，可提交任意大 studyTime（受 24h 日上限约束）
- 归账按 createTime（而非实际时间），可把学时归入历史日期，绕过当日档位容量

### 3.2 单日志单次（✅）

- 一条日志只能提交一次（40909）
- 突破：每轮 `start-progress` 新建日志（新 logId），循环提交

### 3.3 日累计 24h 上限（🔶）

- `maximumCumulativeLearningDuration=24h`
- 突破：createTime 回溯把学时归入历史日期，理论上绕过"当日"累计限制
- 风险：连续 3 次 QuotaExhausted 熔断

### 3.4 完成阈值 100%（✅）

- `VIDEO_PALY_THRESHOLD=100`（累计学时需达课件时长 100%）
- `VIDEO_PROCESS_THRESHOLD=0`（播放进度不参与判定，无需真实播放到 100%）
- 突破：只需累计 studyTime 达到课件总时长，无需真实播放

### 3.5 防多开（✅）

- `ANTI_BRUSH_COURSE_MECHANISM`：enableUnique=1 检测多端同时学习
- 心跳 WS（wss://.../ws/course）与网页端同时在线 → 「禁止多开」
- 突破：刷课时单端运行（只开 App 或只开脚本），关闭网页端/其他设备会话

### 3.6 课程层复核（🔶）

- 小节 `finishStatus ∈ {2,4}` 只说明小节完成
- 课程层完成态要查 `course-info-progress?ids=<courseId>`
- 异步复核 2~18 分钟，客户端无法催
- 突破：小节全部完成后轮询课程层，连续确认后才报完成（避免误报 + 重复消耗额度）

### 3.7 关联课程嵌套（✅）

- sectionType=10 的小节 `resourceId` = 子课程 courseId
- 需递归刷完子课程所有小节，再 `course-section-progress`（courseId+resourceIds）建父进度行
- 突破：递归 + 建行（父小节不建行永远不会被判定完成）

### 3.8 课程库全字段 AES（✅）

- 课程库课程（clientType=0）上报需全字段 AES，明文 422 拒绝
- 突破：`logId/lessonLocation/studyTime/resourceTotalTime/organizationId/singleMark` 每字段 AES-128-ECB 加密（密钥 d8cg8gVakEq9Agup）

### 3.9 学时口径（🔶）

- 工作档位容量：3/5/8/12h；年度自评看「集中培训 90h」（只有培训班计入，网络自学不替代）
- 突破：按档位规划当日总量（档位容量 − 当日已学 = 本次可补）；优先刷培训班（计入集中培训 90h）

## 四、完整刷课链路（含所有限制绕过）

```mermaid
flowchart TB
    A["选课程/小节"] --> B["start-progress<br/>createTime 回溯"]
    B --> C["循环上报 video/doc-progress<br/>每轮新建日志"]
    C --> D{"累计达 100%?"}
    D -->|否| C
    D -->|是| E["flush=true 终报<br/>翻 finishStatus"]
    E --> F{"sectionType=10 关联?"}
    F -->|是| G["递归刷子课程<br/>+ course-section-progress"]
    F -->|否| H["轮询 course-info-progress<br/>课程层复核 2-18min"]
    G --> H
    H --> I["课程/班级完成"]
```

## 五、结论

刷课的**唯一硬限制是「studyTime ≤ now − createTime」**，而 `createTime` 客户端可控，因此这条限制形同虚设——这是整个刷课链路的根本突破口。其余限制（单日志单次、日上限、100% 阈值、课程层复核）都能通过「每轮新建日志 + createTime 回溯 + 轮询确认」组合绕过。

真正的软限制是**合规/检测风险**：
- 单端登录（防多开）会挤掉正常会话
- 异步复核延迟无法催（只能轮询等待）
- 学时归账按 createTime，异常回溯可能被人工审计发现
