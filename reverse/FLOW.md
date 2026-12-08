# 烟草网络学院 App — 逆向流程图（Mermaid）

> 基于真机脱壳 + H5 前端逆向 + 真实接口验证（2026-12-09）

## 1. 整体架构（三层）

```mermaid
flowchart TB
    subgraph H5["H5 层（Cordova + 腾讯 X5 WebView）· 核心业务"]
        LOGIN["登录 app-login<br/>AES-128-ECB 字段加密"]
        STUDY["学习上报<br/>start-progress / video-progress / doc-progress"]
        ANTI["反作弊<br/>studyTime ≤ now - createTime"]
        WS["心跳 WS<br/>wss://.../ws/course"]
    end
    subgraph JAVA["Java 层（com.zxy.studentapp · 172 类）"]
        WEBVIEW["WebView 容器<br/>MainActivity"]
        IMS["IMS 国密证书登录<br/>IMSSDKManager"]
        NATIVE_MOD["原生模块<br/>人脸/语音/直播/分享/推送"]
    end
    subgraph NATIVE["Native 层（.so）"]
        SHELL["爱加密壳<br/>libexec/libexecmain（VMP+Dex2C）"]
        SDK["ijkplayer / 百度ASR / FaceSDK / Vhall / 极光"]
    end
    H5 --> WEBVIEW
    IMS -->|"218.28.144.82:20080<br/>MAuthServer"| IMS
    WEBVIEW --> NATIVE_MOD
    NATIVE_MOD --> SDK
    SHELL -.->|"解密加载真实 dex"| H5
```

## 2. 登录换票 + 浏览器注入流程

```mermaid
sequenceDiagram
    participant U as 用户/脚本
    participant API as mooc.ctt.cn<br/>app-login 接口
    participant LS as 浏览器 localStorage
    participant APP as App 前端 Vuex

    U->>API: POST /oauth/api/v1/app-login<br/>(账号/密码/company_name/... 每字段 AES-128-ECB→Base64)
    API-->>U: {access_token, token_type:"Bearer",<br/>expires_in:2592000, userid, loginToken}
    U->>LS: localStorage.setItem('save_cookie',<br/>'authorization=Bearer__<access_token>')
    U->>LS: localStorage.setItem('user_logout_state', 'false')
    LS-->>APP: 页面加载读取 save_cookie
    APP->>APP: J() = save_cookie.split("=")[1]<br/>= "Bearer__<token>" (authorization)
    APP->>APP: V() = authorization 非空 → isLogin = true
    APP-->>U: 登录态生效 → #/home 首页
    Note over U,API: 短信验证码是「网页端二次验证」，app-login 接口不需要
    Note over U,LS: 单端登录：新 token 挤掉旧会话（真机 App），90902 冲突后自动恢复
```

## 3. 学习进度上报 + 反作弊

```mermaid
sequenceDiagram
    participant C as 客户端
    participant API as 学习接口
    participant SRV as 服务端校验

    C->>API: GET start-progress/{sectionId}?clientType=1&createTime=<回溯时间戳>
    API-->>C: {id: logId, remainingTime}
    C->>API: POST video-progress<br/>(logId, studyTime, lessonLocation,<br/>resourceTotalTime, encrypt=false)
    SRV->>SRV: 校验：studyTime ≤ now − log.createTime
    alt studyTime ≤ 允许时长
        API-->>C: 成功（进度累加）
    else 超过
        API-->>C: 40909 / 拒绝
    end
    C->>API: WSS ws/course?token=<access_token><br/>每 10s PING/PONG 心跳
    Note over SRV: 唯一突破口：createTime 回溯<br/>→ 单条日志提交任意 studyTime
    Note over SRV: 一条日志只能提交一次（40909），<br/>每轮须新建日志
```

## 4. 两套课程体系

```mermaid
flowchart TB
    START["登录后"] --> WHICH{"课程来源"}
    WHICH -->|"我的课程/任务"| MINE["clientType=1"]
    WHICH -->|"课程库（全局搜索）"| LIB["clientType=0"]
    MINE --> M1["报名 course-front/register"]
    MINE --> M2["章节 subject/chapter-progress"]
    MINE --> M3["上报 encrypt=false 明文"]
    LIB --> L1["搜索 findPageForGlobalSearch?type=0&publishClient=1"]
    LIB --> L2["报名 registerStudy (type=1,isRequired=0)"]
    LIB --> L3["章节 course-front/info/{id}?source=1"]
    LIB --> L4["上报 全字段 AES（无 encrypt 字段）"]
    M3 --> DONE["完成态 finishStatus∈{2,4}"]
    L4 --> DONE
```

## 5. 全部接口清单

```mermaid
flowchart LR
    subgraph AUTH["认证/登录"]
        A1["POST oauth/api/v1/app-login<br/>账密换票"]
        A2["POST oauth/api/v1/app-dynamic-password<br/>动态密码登录"]
        A3["POST oauth/api/v1/auto-login-pword<br/>自动登录"]
    end
    subgraph STUDY["学习上报"]
        S1["GET course-front/start-progress/{sectionId}"]
        S2["POST course-front/video-progress<br/>音视频"]
        S3["POST course-front/doc-progress<br/>文档"]
        S4["GET subject/chapter-progress<br/>章节状态"]
        S5["GET course-front/course-info-progress?ids=<br/>课程完成态"]
        S6["POST course-front/course-progress-update<br/>进度重算"]
        S7["WSS course-study/ws/course<br/>心跳"]
    end
    subgraph CURLIB["课程库"]
        C1["GET course-front/findPageForGlobalSearch"]
        C2["POST course-front/registerStudy"]
        C3["GET course-front/info/{courseId}"]
    end
    subgraph IMS["IMS 国密（218.28.144.82:20080）"]
        I1["MAuthServer/user/newUser.do"]
        I2["MAuthServer/mobile/registerNew"]
        I3["MAuthServer/config/verifyAppId"]
    end
    subgraph USER["用户/资源"]
        U1["GET human/task<br/>学习任务"]
        U2["GET human/member/getMemberInfo<br/>个人中心"]
        U3["GET course-study/file/info-app/{resourceId}<br/>课件地址"]
    end
```

## 6. IMS 国密证书登录（Java 层）

```mermaid
sequenceDiagram
    participant Z as ZXYApplication
    participant I as IMSSDKManager
    participant S as 信安世纪 Infosec SDK
    participant SRV as 218.28.144.82:20080

    Z->>I: IMSSDKstart(userName, pin)<br/>(LightCache 读 ims-username/ims-pin)
    I->>S: initialization(mHost, SM2证书链, APP_ID=APP_JXXY, APP_SECRET)
    I->>S: CertAndTokenManager.request(userName, pin)<br/>请求证书+seed
    I->>S: CertManager.verifyPIN(userName, PIN)<br/>PIN 校验
    I->>S: SignManager.sign(userName, PIN,<br/>Base64(userName+random), 1)<br/>国密 SM2 签名
    I->>S: SignManager.attachVerifyOnLine(msg)<br/>在线验签
    I->>SRV: TLS (GMThenGJ 国密优先)
    SRV-->>I: 验签通过 → 登录态
    I-->>Z: sendMessageToJS 回传 H5
```

## 7. 脱壳（爱加密绕过）流程

```mermaid
flowchart TB
    APK["APK（爱加密加固）"] --> ID["files/id511145461cad019<br/>加密真实 dex 28.5MB"]
    ID -->|"libexecmain.so 解密"| DEX["4 个真实 dex<br/>8.5+9.0+9.3MB+476KB"]
    DEX --> FIX["修正 checksum/signature"]
    FIX --> JADX["jadx 反编译 8823 类<br/>com.zxy.studentapp 172 业务类"]
    PT["ptrace 内存 dump<br/>（不注入 frida，绕反调试）"] --> DEX
    SMC["SMC 解密匿名 RX 段"] --> OP["getOpCode 反汇编<br/>（Dex2C opcode 重映射 VMP）"]
    Note1["方法体 insns_size=0<br/>（被 VMP 指令抽取）"] --> JADX
```

## 8. 业务逻辑关键结论

```mermaid
flowchart LR
    subgraph 反作弊["反作弊（唯一突破口）"]
        X1["服务端只校验：<br/>studyTime ≤ now − createTime"]
        X2["createTime 可回溯到过去"]
        X3["单条日志提交任意时长"]
    end
    subgraph 限制["限制规则"]
        R1["一条日志一次（40909）"]
        R2["VIDEO_PALY_THRESHOLD=100%"]
        R3["日累计上限 24h"]
        R4["多端同开禁止（ANTI_BRUSH）"]
    end
    subgraph 结算["学时口径"]
        C1["工作档位 3/5/8/12h"]
        C2["课程库计入网络自学"]
        C3["年度自评看集中培训 90h"]
    end
```
