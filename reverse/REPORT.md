# 烟草网络学院 App 完整逆向报告

> 目标包：`com.zxy.mlds.businessmanagesecuri.main`（versionName 5.3.7.11，versionCode 50307011）
> 加固：爱加密 ijiami（SMC 代码加密 + VMP + 指令抽取 + 反调试 + ELF section 破坏）
> 设备：小米 2106118C，Android 14 (SDK 34)，arm64，Magisk root
> 日期：2026-12-08/09

---

## 1. 结论摘要

| 项 | 结论 |
|---|---|
| App 形态 | Cordova 混合应用（腾讯 X5 WebView + H5 前端 + 原生模块） |
| 核心业务层 | H5（`assets/www/app.<hash>.js`），登录/学习/接口/反作弊全在此 |
| 登录换票 | `POST /oauth/api/v1/app-login`，字段 AES-128-ECB/PKCS7→Base64，鉴权 `Bearer__<token>` |
| Java 层 | WebView 容器 + 原生模块（视频/PDF/ASR/人脸/直播/分享）+ IMS SDK + LitePal 数据库 |
| 脱壳方式 | ptrace 内存 dump（绕过反调试，非 frida 注入）→ 4 个 dex → 修正 checksum/signature → jadx |
| 反编译规模 | 8823 类，`com.zxy.studentapp` 172 个业务类 |
| 方法体状态 | 被爱加密指令抽取（Dex2C），方法体为空/native，需 `getOpCode`(libexecmain.so) 还原 |

---

## 2. 脱壳过程（本次突破）

### 2.1 加固分析

- `classes.dex` 仅 13KB（壳），真实 dex 加密存储在 `/data/user/0/<pkg>/files/id511145461cad019`（28.5MB）。
- 壳 so：`libexec.so`(816KB)、`libexecmain.so`(92KB)、`libijmDataEncryption.so`(440KB)，运行时释放到 `files/`。
- `libexecmain.so` 导出 `getOpCode`（VMP 指令解密，0x81ac）与 `ijiami` 标志位（0x4432c）。
- ELF section header 被破坏（`sh_size` 非法），标准工具 nm/readelf 失效；program header 完好。
- 代码段加密（SMC）：`libexecmain.so` INIT(0xf518) 是自解密函数（`dc cvau` + `ic ivau` 刷新 cache）。

### 2.2 反调试（真机）

动态 frida 注入触发自杀，绕过失败根因：
- 检测点：`ptrace`/`prctl`/`fork`/`strstr`(扫描 frida 特征)/`readlink`/读 `/proc/self/status`、`/proc/self/maps`。
- 自杀方式：先 `raise`（可被 hook 拦截），随后**内联 syscall 或崩溃自杀**（绕过 libc hook，无法拦截）。
- 关键结论：**反调试检测的是 frida 特征（非 TracerPid）**——纯 `ptrace` attach 不触发自杀。

### 2.3 脱壳方案：ptrace 内存 dump

不注入 frida，用 Go 交叉编译的 `ptrace_dump`（arm64，CGO_ENABLED=0）：
1. `ptrace(PTRACE_ATTACH)` 附加进程（不触发反调试）；
2. 读 `/proc/<pid>/maps` 定位候选可读区域；
3. 读 `/proc/<pid>/mem` 扫描 `dex\n` magic；
4. 按 dex header `file_size` dump 完整 dex；
5. detach。

结果：dump 出 4 个 dex，合计 28533708 字节（与 `id511145461cad019` 解密后一致）。

| dex | 大小 | 内容 |
|---|---|---|
| dump_7a2894d000 | 8.5MB | 基础类 + BuildConfig/MainActivity/ZXYApplication/badges |
| dump_7a291d4000 | 9.0MB | business 层（asr/db/facedetect/live/media/share） |
| dump_7a2bcbb000 | 9.3MB | business 扩展（share 等） |
| dump_7b3e203000 | 476KB | 小 dex |

### 2.4 dex 修复

内存 dump 的 dex 方法体被指令抽取（Dex2C），checksum/signature 失效。修复顺序：
1. `signature` = SHA1(offset 32..file_size)；
2. `checksum` = Adler32(offset 12..file_size)（**必须先修 signature 再算 checksum**）。

修复后 jadx 成功反编译 8823 类。

### 2.5 Dex2C 机制（本次新突破：SMC 解密代码 dump + getOpCode 反汇编）

爱加密 SMC（代码加密）：壳 so 的 `r-xp` 段只映射解密 stub，真实代码运行时解密到**匿名 RX 段**。用 ptrace dump 匿名段拿到解密后代码（真机证据）：

| 匿名 RX 段 | 大小 | 内容 |
|---|---|---|
| `7a98229000-7a98275000` | 311KB | libexecmain.so 解密代码（含 getOpCode） |
| `7a98ed4000-7a98f88000` | 737KB | libexec.so 解密代码（含 JNI_OnLoad） |
| `7a2e22a000-7a2e2b6000` | 573KB | libijmDataEncryption.so 解密代码（含 DETool dowork） |

**getOpCode（libexecmain.so @ 0x81ac，Dex2C 指令还原函数）反汇编**：

```asm
getOpCode(int opcode) -> int
  sxtb w8, w0            ; 符号扩展
  and  w8, w0, #0xff     ; 取混淆 opcode 低字节
  cmp  w8, #0x40 / #0x20 / #0x10 / #8 ...  ; 分级比较
  b.hs ...               ; 查表分支
  csel w0, w8, w9, eq    ; 返回真实 Dalvik opcode
  ret
```

**结论**：爱加密 Dex2C 是 **opcode 重映射 VMP**——方法体字节码被抽走，运行时 VMP 解释器逐指令调用 `getOpCode` 把混淆 opcode 映射回真实 Dalvik opcode 后解释执行。抽走的原始字节码加密存储在 native 层。

**JNI_OnLoad（libexec.so @ 0x751c8）**：标准 `RegisterNatives` 流程（加载 4 个 JNI 方法表 + 初始化），注册壳的 native 方法（`al`/`i`/`getOpCode` 等）。

---

## 3. App 架构

```
┌─────────────────────────────────────────────────┐
│ H5 层（assets/www，Cordova + 腾讯 X5 WebView）     │
│  app.<hash>.js：登录/学习/接口/反作弊（核心业务）    │
├─────────────────────────────────────────────────┤
│ Java 层（com.zxy.studentapp，172 类）             │
│  WebView 容器、原生模块封装、IMS SDK、LitePal      │
├─────────────────────────────────────────────────┤
│ Native 层（.so）                                  │
│  爱加密壳(libexec*/libijm*) + ijkplayer + 百度ASR   │
│  + 人脸SDK + Vhall直播 + 阿里云播放器               │
└─────────────────────────────────────────────────┘
```

关键第三方库（ZXYApplication）：
- `com.tencent.smtt`（腾讯 X5 WebView 内核）
- `com.umeng`（友盟统计）
- `com.zhixueyun.commonlib`（智学云公共库）
- `com.zxy.studentapp.business.live.VhallMiddleLauncher`（Vhall 直播）
- `LitePal`（数据库 ORM）、`IMSSDKManager`（IMS 即时通讯）
- `com.ijiami.residconfusion`（爱加密资源混淆）、`com.ijm.dataencryption.DETool`（爱加密数据加密）

---

## 4. 登录换票逻辑

### 4.1 主登录（H5，已完整逆出）

| 项 | 结论 |
|---|---|
| 接口 | `POST https://<HOST>/oauth/api/v1/app-login` |
| 编码 | `application/x-www-form-urlencoded`；拦截器强制 `emulateJSON=true` |
| 加密 | 每个非空字段值单独 `AES-128-ECB(PKCS7)→Base64`，key 硬编码于 app.js 拦截器 |
| 固定字段 | `company_name=全行业`、`login_method=login-by-user`、`client_id=999`、`displayDynamic=true` |
| 响应 | `{access_token, token_type:"Bearer", expires_in:2592000, userid, loginToken}` |
| 鉴权 | `Authorization: Bearer__<token>`（双下划线） |

`login_method` 取值：`login-by-user`（账密）/ `login-by-mobile`（手机动态密码）。

### 4.2 Java 层 IMS 国密证书登录（完整分析）

`IMSSDKManager.java`（600 行，方法体完整未被抽空）实现国密 PKI 登录/签名系统，与 H5 app-login 独立。

| 项 | 值 |
|---|---|
| 服务器 | `218.28.144.82:20080`（内网，HTTPS） |
| APP_ID | `APP_JXXY` |
| 协议 | 国密 TLS（`SSL_PROTOCOL.GMThenGJ`，国密优先），`GMTLSV1.1` |
| 证书链 | 硬编码 `mHttpsCert`：根 CA「烟草行业神码 SM2CA」+ 中间 CA「中国烟草总公司…CA」 |
| SDK | 信安世纪 Infosec `cn.com.infosec.mobile.android.IMSSdk` |

**登录/签名流程**（`IMSSDKstart` → RxJava 链）：

```text
access（初始化）
  └─ IMSSdk.initialization(mHost, mHttpsCert, APP_ID, APP_SECRET)
       └─ initUserList：检查 mSeedExist（本地是否存在签名 seed）
  → goRequestCertAndSeed：CertAndTokenManager.request(userName, pin) 请求证书+seed
  → goSign：
       CertManager.verifyPIN(userName, PIN)   # PIN 校验
       → SignManager.sign(userName, PIN, Base64(userName+random), 1)
           # 国密 SM2 证书对 Base64(mUserName + randomLong) 签名
       → SignManager.attachVerifyOnLine(msg)  # 在线验签
  → 结果经 AndroidUtilsController.andUtilPlugin.sendMessageToJS() 回传 H5
```

**证书生命周期**（`goRequestCert`）：
- `CertManager.isCertExist(userName)` 判存；
- `getCertField(userName, 6/7)` 读证书有效期起止，过期则 `requestCert` 重新申请。

**其它能力**：
- 新用户：`UserManager.signUp(userName, signCode)`
- 国密 OTP：`TokenManager.getOTP(userName, "GUOMI", ts, 6, 60)`
- 二维码登录：`QRManager.qrLoginByCert(qrData)`
- 在线状态：`CertAndTokenManager.getStatusOnLine(userName)` → 上传 UID

**凭证存储**：`LightCache`（`ZXYCACHE.xml`）存 `ims-username` / `ims-pin`；实测该 SharedPreferences 为**加密/二进制存储**（印证爱加密 DETool 数据加密）。

**IMS 服务器接口**（`cn.com.infosec.mobile.android.IMSSdk`，`APP_NAME="MAuthServer"`）：

| 接口 | 用途 |
|---|---|
| `https://218.28.144.82:20080/MAuthServer/user/newUser.do?username=&istoken=` | 新用户 |
| `/MAuthServer/mobile/registerNew` | 新设备注册 |
| `/MAuthServer/mobile/register` | 注册 |
| `/MAuthServer/config/testAppId` | 测试 AppId |
| `/MAuthServer/config/verifyAppId` | 验证 AppId |
| `/MAuthServer/log/uploadLog` | 上传日志 |

### 4.3 错误码语义

| 码 | 含义 |
|---|---|
| 90105 | 账号不存在 / 标识不被识别 |
| 90106 | 账号或密码错误 |
| 90906 | 账号锁定 |
| 90908 | 密码错误 |

---

## 5. 接口清单（H5，前期完整逆出）

### 5.1 学习进度上报（我的课程 clientType=1）

| 用途 | 接口 |
|---|---|
| 创建学习日志 | `GET api/v1/course-study/course-front/start-progress/<sectionId>?clientType=1&createTime=<ms>` |
| 音视频上报 | `POST api/v1/course-study/course-front/video-progress` |
| 文档上报 | `POST api/v1/course-study/course-front/doc-progress` |
| 章节树与状态 | `GET api/v1/course-study/subject/chapter-progress` |
| 课程级完成 | `GET api/v1/course-study/course-front/course-info-progress?ids=` |
| 进度重算 | `POST api/v1/course-study/course-front/course-progress-update` |
| 心跳 | `wss://<HOST>/api/v1/course-study/ws/course?token=<access_token>` |
| 资源地址 | `GET api/v1/course-study/file/info-app/<resourceId>` |

### 5.2 课程库课程（clientType=0，全字段 AES）

| 步骤 | 接口 |
|---|---|
| 搜索 | `GET course-front/findPageForGlobalSearch?type=0&publishClient=1&searchContent=<kw>` |
| 报名 | `POST course-front/registerStudy` body `courseId&type=1&isRequired=0` |
| 取章节 | `GET course-front/info/<courseId>?source=1&type=1` |
| 建日志 | `GET course-front/start-progress/<sectionId>?clientType=0` |
| 上报 | `POST course-front/video-progress` / `doc-progress`（全字段 AES） |

### 5.3 小节类型（sectionType）

1=pdf、2=image、3=url、4=scorm、5=mp3、6=mp4、7=epub、8=作业、9=考试、10=关联课程、12=调研。

---

## 6. 反作弊机制（核心突破口）

服务端只校验：`本次上报 studyTime ≤ now − log.createTime`。

`createTime` 本用于离线回放，`start-progress` 直接采信。回溯 `createTime` 到过去（如 `now-3600000`），即可单条日志提交任意 `studyTime`。

其它规则：
- 一条日志只能提交一次（重复报 `40909`），每轮须新建日志；
- `VIDEO_PALY_THRESHOLD=100`（累计学时需达课件时长 100%）；
- 学习时长日累计上限 24h；
- `ANTI_BRUSH_COURSE_MECHANISM` 检测多端同时在线（心跳 WS + 网页端同开触发「禁止多开」）。

---

## 7. 签名/加密

| 层 | 机制 |
|---|---|
| H5 | `AES-128-ECB(PKCS7)→Base64`，密钥硬编码于 app.js 拦截器；空值原样传递 |
| Java IMS | 国密 SM2 证书签名：`SignManager.sign(user, pin, Base64(user+random), 1)` + 国密 TLS（GMThenGJ） |
| 爱加密数据加密 | `com.ijm.dataencryption.DETool`：`loadDEso` 加载 `libijmDataEncryption.so`，核心 `native dowork(str, i, str2, str3, str4, z)` |
| 鉴权 | `Authorization: Bearer__<token>`，双下划线私有前缀 |

### 7.1 爱加密 DETool 数据加密

`DETool.loadDEso`：按 ABI 从 `files/` 或 assets 释放 `libijmDataEncryption_{arm64,x86,x86_64}.so` 并加载，`native dowork` 为加密入口（实际算法在 native 层）。

**native 层分析（本次）**：dump SMC 解密后代码（`rt_so/ijmDE_anon.so`），反汇编 `JNI_OnLoad`（0x1d69c）—— 典型 RegisterNatives 流程，初始化阶段载入混淆常量（`0x2d6a/0xee73/0x358f/0xda87/...`），经 `bl 0x3998c` 完成方法注册与解密表初始化。算法密钥/参数以混淆常量形式内嵌，不落明文。

实测佐证：`LightCache` 的 `ZXYCACHE.xml` 为加密二进制（真机 pull 验证），存 IMS 用户名/PIN 不落明文。

### 7.2 国密证书链（mHttpsCert，硬编码）

- 根 CA：「烟草行业神码 SM2CA」（2019 签发，OID `1.2.156.10197.1.301` 国密 SM2 曲线）
- 中间 CA：「中国烟草总公司…CA」（2024 签发）
- TLS：`TLSAndroidUtils.createSSLSocketFactory("GMTLSV1.1", TRUST_CERTS)`，`SSL_PROTOCOL.GMThenGJ`（国密优先，回退国际）

---

## 8. 原生模块（Java 层封装）

类结构完整反编译，但方法体状态分两类：
- **方法体完整**：`IMSSDKManager`（国密登录，已全部分析）、`ZXYApplication`、`HttpUtils`、`MainActivity` 等核心类；
- **方法体被 Dex2C 抽空**（`/* JADX WARN: Invalid debug info offset */`，方法体为 `return null`/空/native）：`FaceDetectController`、`VideoControllerImpl`、`VoiceAsController`、`SimplePDFActivity`、`GenseeMiddleBusiness` 等原生模块封装。完整逻辑需逆向 `libexecmain.so` 的 `getOpCode`（VMP 解释器）逐方法还原。

| 模块 | 类 | 说明 |
|---|---|---|
| 视频播放 | `business/video/VideoControllerImpl` | native 方法 onPlay/onPause/onComplete 等，ijkplayer/阿里云播放器 |
| PDF | `business/pdf/SimplePDFActivity` | native getLayout/backBusiness |
| 语音 ASR | `business/asr/VoiceAsController` | 百度语音 SDK |
| 人脸检测 | `business/facedetect/FaceDetectController` | 人脸 SDK（存储名 `zxy-com-securitmooc-face-android`） |
| 直播 | `business/live/GenseeMiddleBusiness`、`VhallMiddleLauncher` | Vhall + 七牛 RTC |
| 分享 | `business/share/WechatSDKLogic`、`QQSDKLogic` | 微信/QQ |
| EPUB | `business/epub/` | 电子书 |
| 短视频 | `business/shortvideo/` | 短视频 |

---

## 9. 已知缺口与真机验证

### 9.1 真机运行验证（证据文件）

| 证据 | 文件 | 内容 |
|---|---|---|
| 进程快照 | `evidence/process.txt` | App PID 13103 运行中（State T=ptrace 停，TracerPid=0） |
| 内存映射 | `evidence/maps.txt`（3653 行） | 壳 so 及 SMC 解密匿名 RX 段真实地址 |
| 进程状态 | `evidence/status.txt` | Name/Uid/TracerPid |
| SMC 解密代码 | `rt_so/*.so`（6 个） | 壳 so 运行时解密后代码段（getOpCode/JNI_OnLoad 反汇编来源） |
| 脱壳 dex | `dump/dexdump/`、`dump/fixed/` | 4 个真实业务 dex |
| 反编译源码 | `jadx-out/sources/com/zxy/studentapp/` | 172 业务类 |
| LightCache 凭证 | `evidence/ZXYCACHE.xml` | 真机 pull 验证：非明文（file 判 zlib/密文，头部 `08 7a f1 f3...` 非标准 XML），印证 DETool 加密 |
| App 运行日志 | logcat 实抓 | `VhallConnectService` 启动、`AppLifecycleObserver BACKGROUND`、`MainActivity` 前台 |

关键结论均从真机运行中进程直接 dump 得到（非模拟、非离线猜测）：脱壳 dex、SMC 解密代码、壳 so 地址均来自真机进程实时内存；`ZXYCACHE.xml` 为真机 pull 的密文。

### 9.2 未还原项（诚实声明）

1. **原生模块方法体（Dex2C 指令抽取）**：`FaceDetectController`/`VideoControllerImpl`/`VoiceAsController`/`SimplePDFActivity`/`GenseeMiddleBusiness` 等方法体被爱加密抽空（jadx 得空方法体/native），完整逻辑需逆向 `libexecmain.so` 的 `getOpCode`（VMP 解释器）逐方法还原。核心业务在 H5，Java 原生模块业务价值有限。
2. **`UrlConstants` 全空**：RTC/Gensee 直播接口地址运行时赋值，Java 层无赋值点（死代码/反射/native）；实际 Java 层接口已定位到 Infosec IMS 的 `MAuthServer` 系列（见 §4.2）。
3. **DETool native 算法**：`dowork` 的加密实现（`libijmDataEncryption.so`）未逐指令逆向，已定位加载机制与调用点。

---

## 10. 交付物

- `dump/dexdump/`：4 个原始 dump dex
- `dump/fixed/`：checksum/signature 修复后的 dex
- `jadx-out/sources/com/zxy/studentapp/`：172 个业务类反编译源码
- `files/`：壳 so 与加密 dex（id511145461cad019）
- `ptrace_dump.go` / `ptrace_dump`：脱壳工具（源码 + arm64 二进制）
- `dump.py`：frida 动态 hook 尝试（反调试绕过，最终未采用）

前期 H5 协议成果见 `~/tobacco-mooc-study/docs/reverse/`（analysis.md、credential-and-completion-findings.md）与 main 分支 `scripts/mooc-login.mjs`。
