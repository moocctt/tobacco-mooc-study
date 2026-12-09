# tobacco-mooc-study (reverse-analysis)

# 逆向分析（reverse-analysis）

> **分析对象：烟草网络学院 Android 客户端**（本次真机逆向目标包 `com.zxy.mlds.businessmanagesecuri.main`，v5.3.7.11，爱加密 ijiami 加固）。
> 本分支是 [`main`](../../tree/main) 工具集的**逆向工作台**：脱壳方法、反编译产物、协议结论、漏洞分析。
> 工具代码在 main 分支（`mooc_login` / `mooc_ws` / `mooc_auto_study`），这里记录「这些代码是怎么逆出来的」。

<p align="center">
  <img src="./assets/readme/hero.svg" width="100%" alt="逆向解包分析：从安装包到协议全貌">
</p>

---

## 核心成果速览

| 成果 | 说明 |
|---|---|
| **脱壳** | ptrace 内存 dump 绕过爱加密反调试（不注入 frida），dump 4 个真实业务 dex（28.5MB） |
| **反编译** | jadx 反编译 8823 类，`com.zxy.studentapp` 172 个业务类 |
| **登录换票** | H5 `app-login`（AES-128-ECB 字段加密）+ Java IMS 国密证书登录（218.28.144.82:20080） |
| **Dex2C 机制** | 方法体 insns_size=0 抽空验证 + getOpCode opcode 重映射反汇编 |
| **漏洞** | getMemberInfo 未授权访问（PII 泄露，高危）、AES-ECB 确定性、createTime 回溯等 |

---

## 加固与脱壳

目标包使用**爱加密（ijiami）加固**：

| 保护 | 机制 | 绕过 |
|---|---|---|
| SMC 代码加密 | 代码段加密，运行时解密到匿名 RX 段 | ptrace dump 解密后代码 |
| VMP 指令抽取 | 方法体 insns_size=0，getOpCode opcode 重映射 | 静态验证机制，完整还原需 FART |
| 反调试 | 检测 frida 特征（ptrace/fork/strstr/kill），自杀 | **ptrace 内存 dump（不注入 frida）** |
| ELF 加固 | section header 破坏 | program header 解析 |

**脱壳方案**（`tobacco-re/ptrace_dump.go` / `dump_range.go`）：`ptrace(PTRACE_ATTACH)` 附加进程 → 读 `/proc/<pid>/maps` 定位候选 → 读 `/proc/<pid>/mem` 扫描 `dex\n` magic → 按 header `file_size` dump → 修正 checksum/signature → jadx 反编译。

<p align="center">
  <img src="./assets/readme/flow.svg" width="100%" alt="逆向分析四步流程：提取安装包、解包、定位模块、复现协议">
</p>

---

## 文档索引

| 路径 | 内容 |
|---|---|
| [REPORT.md](reverse/REPORT.md) | 完整逆向报告（脱壳 + 登录换票 + 接口 + Dex2C 机制） |
| [LOGIN_INJECT.md](reverse/LOGIN_INJECT.md) | 登录换票浏览器注入（save_cookie 存储 + 90902 单端冲突） |
| [FLOW.md](reverse/FLOW.md) | Mermaid 流程图（架构 / 登录 / 学习 / 接口 / IMS / 脱壳） |
| [REDTEAM.md](reverse/REDTEAM.md) | 红队攻击面分析 |
| [0DAY.md](reverse/0DAY.md) | 0day 深度分析（AES-ECB 确定性协议漏洞） |
| [SURFACE_0DAY.md](reverse/SURFACE_0DAY.md) | 三维度 0day（权限面 / 漏洞面 / 数据面） |
| [ACCOUNT_ENUM.md](reverse/ACCOUNT_ENUM.md) | 枚举验证 + 账号体系漏洞 |
| [AUDIT_STATUS.md](reverse/AUDIT_STATUS.md) | 漏洞类型审计状态 |
| [CNVD_REPORT.md](reverse/CNVD_REPORT.md) | CNVD 漏洞报告（getMemberInfo 未授权访问） |
| [CNVD_POC.md](reverse/CNVD_POC.md) | CNVD PoC（真实环境实测证据） |
| [INTERFACE_AUTH.md](reverse/INTERFACE_AUTH.md) | 接口业务逻辑与鉴权梳理 |
| [STUDY_LIMITS.md](reverse/STUDY_LIMITS.md) | 刷课限制与突破方法 |
| [FAST_IMPROVE.md](reverse/FAST_IMPROVE.md) | 快刷脚本改进分析 |
| [docs/reverse/analysis.md](docs/reverse/analysis.md) | H5 协议全貌（登录加密、学习上报、反作弊校验） |

### 关键代码速查

| 想找什么 | 文件 | 关键字 |
|---|---|---|
| 请求拦截器 / emulateJSON | `www-extracted/js/app.*.js` | `emulateJSON`、`interceptors` |
| AES 字段加密 | 同上 | `AES`、`ECB`、`d8cg8gVakEq9Agup` |
| 学习进度上报 | 同上 | `video-progress`、`doc-progress`、`start-progress` |
| 反作弊校验 | 同上 | `createTime`、`studyTime` |
| IMS 国密登录 | `jadx-out/.../IMSSDKManager.java` | `mHost`、`APP_ID`、`verifyPIN`、`SM2` |

---

## 脱敏说明

结论性文档已脱敏：真实账号、密码、token、手机号、姓名、memberId 均用占位符；AES 密钥是 App 前端硬编码值（非用户凭据），在协议结论中保留以说明加密机制。

---

## 阅读顺序

1. 看 [REPORT.md](reverse/REPORT.md) 了解脱壳与整体架构；
2. 按 [FLOW.md](reverse/FLOW.md) 的 Mermaid 图对照协议流程；
3. 看 [CNVD_REPORT.md](reverse/CNVD_REPORT.md) 了解可提交的漏洞；
4. 回 [`main` 分支](../../tree/main)看对应工具实现。
