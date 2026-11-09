# 协议分析笔记（脱敏版）

全部结论经真实接口实测验证。域名以 `<HOST>` 指代，AES 密钥以 `<AES_KEY_16B>` 指代
（实际值仅存在于主分支 `mooc_api_login.py`）。

## 1. 登录协议

| 项 | 结论 |
|---|---|
| 接口 | `POST https://<HOST>/oauth/api/v1/app-login` |
| 编码 | **必须** `application/x-www-form-urlencoded`（拦截器对 POST 强制 `emulateJSON=true`，JSON 会 422 / errorCode 900000） |
| 加密 | body 中**每个字段值**单独 `AES-128-ECB(PKCS7) → Base64`，key = `<AES_KEY_16B>`，硬编码于 `app.js` 拦截器（module 165） |
| 空值 | 空字符串原样传递（前端 encrypt 对 falsy 直接返回） |
| 请求头 | `X-Requested-With: XMLHttpRequest`、`Accept: application/json;charset=UTF-8`；登录时无需 Authorization |
| 响应 | `{access_token, token_type:"Bearer", expires_in:2592000(30天), userid, loginToken}` |
| 后续鉴权 | `Authorization: Bearer__<token>` —— **双下划线**，单空格会 401 |

`login_method` 取值：`login-by-user`（账密）/ `login-by-mobile`（手机动态密码）。
`client_id=999`。

## 2. 学习进度上报

| 用途 | 接口 | 说明 |
|---|---|---|
| 创建学习日志 | `GET api/v1/course-study/course-front/start-progress/<sectionId>?clientType=1&createTime=<ms>` | 返回 `id`(logId)、`remainingTime` |
| 音视频上报 | `POST api/v1/course-study/course-front/video-progress` | 见下方参数 |
| 文档上报 | `POST api/v1/course-study/course-front/doc-progress` | 仅 `encrypt=false` + `logId` |
| 章节树与状态 | `GET api/v1/course-study/subject/chapter-progress` | `finishStatus`: 0 未学 / 1 学习中 / 2 完成（前端显示「复习」） |
| 课程级完成 | `GET api/v1/course-study/course-front/course-info-progress?ids=` | 批量查课程状态 |
| 进度重算 | `POST api/v1/course-study/course-front/course-progress-update` | body: `encrypt=false` + `courseId` |
| 心跳通道 | `wss://<HOST>/api/v1/course-study/ws/course?token=<access_token>` | 每 10s `PING` → `PONG`，占用单端会话 |

`video-progress` 表单参数：

```text
encrypt=false          # 必须存在且为字符串 "false"; 缺字段 422, 传 true 返回 null
logId=<uuid>           # start-progress 返回的日志 id
studyTime=<秒>         # 本轮学习秒数
lessonLocation=<秒>    # 播放位置
resourceTotalTime=<秒> # 课件总时长
flush=false
```

## 3. 反作弊校验（核心机制）

服务端只校验一件事：

```text
本次上报的 studyTime ≤ now − log.createTime
```

`createTime`（毫秒时间戳）本是**离线学习记录回放**用的参数，`start-progress` 直接采信。
把它回溯到过去（如 `now - 3600000`），即可在一条日志里提交任意时长的 `studyTime`。
这是整条链路唯一的突破口。

其它规则（均实测）：

- **一条日志只能提交一次**，重复提交报 `40909`，所以每轮上报都要新建日志；
- 平台规则：`VIDEO_PALY_THRESHOLD=100`（累计学时需达课件时长 100%）、
  `VIDEO_PROCESS_THRESHOLD=0`（播放进度不参与判定）；
- 学习时长按日累计上限 24 小时（`maximumCumulativeLearningDuration`）；
- 防刷课机制 `ANTI_BRUSH_COURSE_MECHANISM`：`enableUnique=1` 检测多端同时学习
  （心跳 WS 与网页端同时在线会触发「禁止多开」）；
- `encrypt` 字段实测三种形态：`"false"`（明文表单，推荐）、字段值整体 AES 加密（`encrypt=enc(true)`，
  见主分支 `mooc_api_login.py` 的 `enc()`）、不传（422）。

## 4. 小节类型枚举（sectionType）

| 值 | 类型 | 上报方式 |
|---|---|---|
| 1 | pdf 课件 | `doc-progress` |
| 2 | image | `doc-progress` |
| 3 | url 链接 | `doc-progress` |
| 4 | scorm | 需真实提交，跳过 |
| 5 | mp3 | `video-progress` |
| 6 | mp4 | `video-progress` |
| 7 | epub | `doc-progress` |
| 8 | 作业 | 需真实作答，跳过 |
| 9 | 考试 | 需真实作答，跳过 |
| 10 | **关联课程**（嵌套） | 见第 5 节 |
| 12 | 调研 | 需真实提交，跳过 |

音视频资源的 mp3/mp4 地址：`GET api/v1/course-study/file/info-app/<resourceId>`。

## 5. 关联课程（sectionType=10）机制

类型 10 的小节 `resourceId` 即子课程 `courseId`，完成路径：

1. 递归刷完子课程的所有小节；
2. 调 `POST api/v1/course-study/course-front/course-section-progress`
   （body: `courseId=<父专题>` + `resourceIds=<子课程id>`）为父小节**建立进度行**——
   行不存在时父小节永远不会被判定；
3. 对父小节 `start-progress` + `doc-progress` 心跳，第一次置 1（学习中）；
4. 平台侧还有一个**异步复核**环节（触发条件未完全定位），复核通过后父小节变 2（完成/「复习」）。

## 6. 与主分支实现的对应关系

| 本文档结论 | 主分支实现 |
|---|---|
| 登录 + AES 字段加密 | `mooc_api_login.py` |
| 鉴权头、token 续期 | `mooc_client.py` |
| 心跳 WS（零依赖 RFC 6455） | `mooc_ws.py` |
| createTime 回溯 + 逐轮上报 + 类型分发 + 嵌套递归 | `mooc_auto_study.py` |

## 7. 课程库课程（非任务课程）学习链

平台有两套课程体系：「我的课程/我的任务」与**课程库**。课程库课程不出现在 `human/task`、
`personCourse-list` 里，也没有「我的课程」入口，只能靠全局搜索发现，且学习链完全不同。
以下为逆向 `app.js` + 浏览器 HAR 双向验证的结论（2026-11）。

| 步骤 | 接口 / 参数 | 备注 |
| --- | --- | --- |
| 搜索 | `GET course-front/findPageForGlobalSearch?type=0&publishClient=1&searchContent=<kw>&page=&pageSize=` | `type=0` 课程、`type=2` 专题；**`publishClient=1` 必填**，缺则 422 `900000`；命中数按 `recordCount` 翻页取全 |
| 报名 | `POST course-front/registerStudy` body `courseId&type=1&isRequired=0` | 返回学习记录；对这类课程 `course-front/register` 返回 422/`40206`，据此回退 |
| 取章节 | `GET course-front/info/<courseId>?source=1&type=1` | `courseChapters[].courseChapterSections[]`：`id`=sectionId、`attachmentId`=资源 id、`fileType`→类型（mp4/mp3/pdf/image/url/epub） |
| 建日志 | `GET course-front/start-progress/<sectionId>?clientType=0` | 课程库课程用 **`clientType=0`**（我的课程用 1）；仍支持 `createTime` 回溯 |
| 上报(视频) | `POST course-front/video-progress`，**全字段 AES** | 实测明文 `encrypt=false` 被 422 拒绝 |
| 上报(文档) | `POST course-front/doc-progress`，**同一套 AES** | 逆向 `commitDocProgress` 证实与 video 共用 `D.request` 拦截器 |
| 父小节 | `POST course-front/course-section-progress` body `courseId&resourceIds` | 明文，与我的课程一致 |

### 7.1 加密字段（video-progress，HAR 解密）

| 字段 | 明文值 | 说明 |
| --- | --- | --- |
| `logId` | `start-progress` 返回的 id | AES |
| `lessonLocation` / `studyTime` / `resourceTotalTime` | 数字 | AES |
| `organizationId` | `1` | AES |
| `singleMark` | UUID | AES；前端取 `state.uuid`（课程学习会话标识），**可复用**，非每次随机 |
| `entrance` | 数字 | `commitDocProgress` 里仅在 `state.entrance` 有值时附加；不带也能通过 |
| `encrypt` | — | **加密版没有该字段**（有则是明文模式） |

逆向原文（压缩产物）：
`commitDocProgress:function(M,e){ … i.entrance&&(e.entrance=Number(i.entrance),e.singleMark=i.uuid),
(0,D.request)(u,{method:"post",params:e},…) }` —— `D.request` 即统一加解密拦截器。

### 7.2 与「我的课程」路径的差异

| 项 | 我的课程 | 课程库课程 |
| --- | --- | --- |
| 报名 | `course-front/register` | `course-front/registerStudy`（`type=1,isRequired=0`） |
| 章节树 | `subject/chapter-progress` | `course-front/info/<id>` |
| `clientType` | 1 | **0** |
| 上报 | `encrypt=false` 明文 | **全字段 AES**（无 `encrypt` 字段） |
| 完成态 | `finishStatus ∈ {2,4}` | 同（响应结构与 video 同构） |

### 7.3 已知缺口

- `course-info-section` 只返回小节**数量**，没有逐节完成态查询接口，重复学习会重新消耗额度（实测
  已学完的课程重跑会先被平台秒判完成，仍建议按 `courseHour` 自行记账）。
- 课程库课程经 `registerStudy` 报名后**不进入「我的课程」列表**。

## 8. 学时口径

- 工作档位容量（3/5/8/12 h）− 当日已学 = 本次可补；超 24h 熔断（连续 3 次 `QuotaExhausted`）。
- 课程库课程**计入网络自学**，但结算延迟 2～18 分钟（客户端无法催，只能只读轮询）。
- 年度自评看「集中培训 90h」，只有培训班计入；网络自学再高也不替代。
