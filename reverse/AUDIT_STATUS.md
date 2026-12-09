# 漏洞类型审计状态报告（SQL注入/反序列化/图像解析等）

> 诚实审计状态：哪些已审计、哪些未审计、审计结论
> ✅ 已审计 | 🔶 部分审计 | ❌ 未审计

## 一、SQL 注入

| 层面 | 状态 | 结论 |
|---|---|---|
| 客户端（App 本地库） | ✅ 已审计 | LitePal ORM（`LitePal.initialize`），无 `rawQuery`/`execSQL`/字符串拼接 SQL → **客户端 SQL 注入风险低** |
| 服务端（API） | ❌ 未完成 | `searchContent` 黑盒测试被 WAF 拦截（401/405），未完成注入验证 |

**说明**：客户端用 LitePal（参数化 ORM），业务代码 grep 无 rawQuery/execSQL，客户端 SQL 注入基本排除。服务端接口的 SQL 注入需绕过 WAF 后复测（`searchContent`、`ids` 等参数），当前未完成。

## 二、反序列化

| 层面 | 状态 | 结论 |
|---|---|---|
| 客户端 | ✅ 已审计 | 用 **Gson**（`fromJson`），无 `fastjson`（RCE 历史漏洞 CVE-2017-18349 等）、无 `ObjectInputStream`/`readObject`（Java 原生反序列化）→ **客户端反序列化安全** |
| 服务端 | ❌ 未审计 | 服务端 JSON 反序列化栈未知（Jackson/fastjson？），无法从客户端确认 |

**说明**：客户端反序列化全走 Gson（类型安全，无 RCE gadget 链）。服务端若用 fastjson 低版本可能有 RCE，但无法从客户端审计。

## 三、图像解析

| 层面 | 状态 | 结论 |
|---|---|---|
| 客户端 | 🔶 部分审计 | `FaceDetectController`（人脸检测）方法体被 Dex2C 抽空，未见直接 `BitmapFactory.decodeFile`（图像文件解析）；libFaceSDK/libpng 等 native 库未逆向 |
| 服务端 | ❌ 未审计 | 图像上传接口（头像/课件封面）、图像处理库（libpng/libwebp 历史 CVE）未审计 |

**说明**：客户端图像处理主要在 native 层（libFaceSDK 人脸、ijkplayer 视频帧），未发现 Java 层直接解析用户可控图像文件。服务端图像上传/解析完全未审计。

## 四、其他漏洞类型（未覆盖）

| 类型 | 状态 |
|---|---|
| SSRF（文件下载/预览 url 参数） | ❌ 未审计 |
| XXE（XML 解析） | ❌ 未审计 |
| 命令注入 | ❌ 未审计 |
| 越权（水平/垂直，已部分测 getMemberInfo） | 🔶 部分审计 |
| 逻辑漏洞（createTime 等已审计） | ✅ 已审计 |

## 五、诚实总结

| 已审计（有结论） | 未审计（待补） |
|---|---|
| AES-ECB 确定性加密（0day） | 服务端 SQL 注入（WAF 拦截未完成） |
| createTime 回溯（0day） | 服务端反序列化栈 |
| displayDynamic 绕过 | 服务端图像解析（libpng/libwebp CVE） |
| getMemberInfo 未鉴权（0day） | SSRF / XXE / 命令注入 |
| 客户端 SQL（LitePal 安全） | 水平越权（改信息/改密） |
| 客户端反序列化（Gson 安全） | 验证码爆破/重放 |

**最诚实的结论**：客户端侧（App）的 SQL 注入、反序列化已审计（安全）；**服务端侧的 SQL 注入、反序列化、图像解析、SSRF/XXE 均未系统审计**（受限于黑盒测试 + WAF 拦截，以及这些漏洞多在服务端栈，客户端无法直接确认）。
