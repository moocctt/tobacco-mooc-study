# 安全评估 · 原始证据归档

> 配套 [`security-assessment.md`](./security-assessment.md)。本文件保存可离线核对的请求/响应与命令输出，第三方无需复测即可验证结论。
> 所有请求均使用**评估者本人账号**的 token（下文以 `<MY_TOKEN>` 代替），只读，未触达他人数据。
> 采集时间：2026-11-05 · 出口：自有代理链（非目标方网络）

## 0. 环境与前置

```sh
# 代理（自有出口，仅用于稳定连通）
PX="--socks5-hostname <redacted-cred>@144.225.6.71:1080"
B=https://mooc.ctt.cn/api/v1
TOK=<MY_TOKEN>          # 本人账号，30 天 TTL
H="Authorization: Bearer__$TOK"
```

> 注意：报告正文中的接口路径省略了 `course-study/` 前缀；实际路径为 `$B/course-study/...`（见表中原始 URL）。

## 1. 加密与密钥

```sh
$ grep -ob "d8cg8gVakEq9Agup" reverse/www-extracted/js/app.54dfee185166f747f164.js reverse/oauth-main.js
reverse/www-extracted/js/app.54dfee185166f747f164.js:105139:d8cg8gVakEq9Agup
reverse/oauth-main.js:646359:d8cg8gVakEq9Agup
# 文件总长：app.js 1799326 字节；oauth-main.js 904583 字节
```

算法与模式计数（`app.js`）：

```sh
mode.ECB: 2    mode.CBC: 0    pad.Pkcs7: 2    refresh_token: 0
```

密钥可用性自检（证明 16 字节 → AES-128/ECB/PKCS7，可逆）：

```python
from base64 import b64decode, b64encode
from Crypto.Cipher import AES
from Crypto.Util.Padding import pad, unpad
key = b"d8cg8gVakEq9Agup"
ct = b64encode(AES.new(key, AES.MODE_ECB).encrypt(pad(b"1", 16))).decode()
assert unpad(AES.new(key, AES.MODE_ECB).decrypt(b64decode(ct)), 16) == b"1"
# → 自检通过（输出即 organizationId 的固定密文，可作为已知明文标记）
```

## 2. 鉴权与会话

| # | 请求 | HTTP | 响应体（截断） |
| --- | --- | --- | --- |
| 1 | `GET $B/course-study/course-front/info/1?source=1&type=1`，头 `Authorization: Bearer__invalid.token.value` | **401** | `{"extend":{},"errorCode":0,"message":"Access is Denied",...}` |
| 2 | 同请求，`expires_at=2026-12-05`（30 天有效期内）的旧会话 token | **401** | 同上 —— **token 未过期却失效**，服务端单活吊销 |
| 3 | 重新登录后的有效 token（`expires_at` 2026-12-05）→ 同请求 | **422** | `{"errorCode":40206,"message":"Invalid input."}` —— 鉴权层通过（不是 401）、业务层拒绝（`courseId=1` 不存在）；与第 1/2 条的 401 形成对照，证明 401 来自会话吊销而非 token 格式或过期 |

会话文件字段（本地）：

```
{enc, token_source, token_b64, saved_at: 2026-11-05T13:18:34, expires_at: 2026-12-05T13:18:34}
```

## 3. 越权访问面（T1–T6，全部只读）

| # | 请求 URL | HTTP | 响应体（截断） | 判读 |
| --- | --- | --- | --- | --- |
| T1 | `GET $B/course-study/course-front/info/999999999?source=1&type=1` | **422** | `{"errorCode":40206,"message":"Invalid input.","extend":{}}` | 不存在对象统一 422，不泄露存在性 |
| T2 | `GET $B/human/file/preview?id=00000000-0000-0000-0000-000000000000` | **200** | `null`（4 字节） | **静默 200**，与 T4 语义不一致 |
| T3 | `GET $B/course-study/course-study-progress/personCourse-list?page=1&pageSize=5&businessType=0&userId=999999999` | **200** | `recordCount=6, items=5`（与不带 `userId` 时完全一致） | 服务端忽略客户端 `userId`，按 token 过滤 |
| T4 | `GET $B/human/file/download?id=00000000-0000-0000-0000-000000000000` | **404** | 0 字节 | download 区分不存在 |
| T5 | `GET $B/course-study/course-front/course-info-progress?courseId=999999999` | **422** | `{"errorCode":900000,"message":"Invalid input."}` | 不泄露 |
| T6 | `GET $B/human/file/preview?id=<随机UUID>`（**不带** Authorization） | **401** | `{"errorCode":0,"message":"Access is Denied"}` | 鉴权强制 |

## 4. 注册与风控

接口定义（`app.js`，`key-config` 模块原文）：

```js
register: u+"/"+i+"app-register",
register_code: u+"/"+i+"register-verification-code",
appConfirmMember: u+"/"+i+"app-confirm-member",
verificationCode: u+"/"+i+"verification-code",
phoneVerificationCode: u+"/"+i+"validate-phone-code",
errorCount: u+"/"+i+"token/app-error-count",
```

提交动作原文（`register` 带 `encrypt:!0` → 全字段 AES）：

```js
registerAction:function(M,e){...(0,b.request)(t,{method:"post",params:(0,n.default)({},e,{encrypt:!0})})}
```

注册后去向（`module-sys.js`）：

```js
getWebConfByKeyAction("REGISTER_CONFIG&organizationId="+oid)
→ JSON.parse(e.body.value).audit_register
   ==1 → isSubmit=true（人工审核）   ==0 → 直接跳登录
```

`errorCount` 试探（本账号，只读）：

```
GET $B/token/app-error-count?username=<自己手机号>   → HTTP 404（Tomcat 默认 404 页）
GET $B/token/app-error-count?phoneNumber=<自己手机号> → HTTP 404
```

结论：接口字符串存在，但按定义路径不可达（可能路径变更或需其他 base），**未进一步追究**。

## 5. 客户端完整性

```sh
# 壳证据（jadx-out/sources/s/h/e/l/l/）
S.java:226   String.format("assets/ijm_lib/%s/libexec.so", str)
S.java:227   String.format("assets/ijm_lib/%s/libexecmain.so", str)
S.java:390   CRC32 crc32 = new CRC32();
S.java:554   new FileInputStream("/proc/self/maps")
S.java:814   Class.forName("com.ijm.dataencryption.DETool").getDeclaredMethod("loadDEso", String.class, String.class, String.class)
S.java:822   protected void attachBaseContext(Context context) throws Throwable
N.java:76    System.load(String.valueOf(S.p) + "/libexec.so");
N.java:88    System.loadLibrary("exec");
A.java:24    private String orignName = "android.support.v4.app.CoreComponentFactory";
A.java:29    public static native ClassLoader al(ClassLoader, ApplicationInfo, String, String);
A.java:91    Field declaredField = ...getDeclaredField("mBoundApplication");
```

商用壳特征扫描（全 0 命中说明**不是**这些壳；爱加密以 `ijm_lib` / `DETool` 特征命中）：

```sh
libjiagu:0  qihoo:0  secneo:0  bangcle:0  ijiami(类名):0   ← 这些字符串扫描无命中
# 但 ijiami 的实际特征在 assets/ijm_lib 与 com.ijm.dataencryption.DETool，已在上表定位
```

产物统计：

```sh
du -sh reverse/www-extracted            → 173M
ls reverse/www-extracted/js | wc -l     → 51
# app.js 1744378 字节 / 换行 0（单行）
# 单字母标识符 42203（严格正则）／43327（\b 口径）
# 业务代码 sourcemap：0（仅 static/pdf/viewer.js.map 为第三方）
# 插件 44 个 / clobbers 37 个
```

## 核对方式

```sh
cd reverse-analysis
md5sum docs/reverse/security-assessment.md
git log --oneline -3
grep -ob "d8cg8gVakEq9Agup" reverse/www-extracted/js/app.*.js
sed -n '804,830p' reverse/jadx-out/sources/s/h/e/l/l/S.java
```
