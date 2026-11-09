# tobacco-mooc-study (reverse-analysis)

# 逆向解包分析（reverse-analysis）

> **分析基准：烟草网络学院 Android 客户端 v5.3.7.11**（包名 `zxy_saas_mooc`，APK 见下）。
> 本分支是 [`main`](../../tree/main) 工具集的**逆向工作台**：分析方法、解包产物、协议结论。
> 工具代码不在这里——main 分支的 `mooc_api_login.py` / `mooc_ws.py` / `mooc_auto_study.py` 就是这些分析的可运行形态。
> 平台升级后，本文档与产物仅保证对 **5.3.7.11** 有效。

---

## 安装包

直接下载（平台官方 CDN）：

```text
https://mooc9cdnpro.zhixueyun.com/mooc/zxy_saas_mooc_5.3.7.11.apk
```

```bash
# 烟草网络学院 v5.3.7.11
curl -L -o app.apk "https://mooc9cdnpro.zhixueyun.com/mooc/zxy_saas_mooc_5.3.7.11.apk"
```

> 应用为 Cordova H5 混合架构，未加固——APK 本质是 zip，业务逻辑几乎全在 `assets/www/` 的前端 JS 里。

---

## 它是怎么逆出来的

<img src="assets/readme/flow.svg" alt="逆向四步：提取安装包 → 解包产物 → 定位关键模块 → 实测复现协议" width="100%">

关键技巧只有一个：**压缩单行 JS 不要美化**，直接按关键字拿偏移量、切片阅读：

```python
import re
s = open('module-study.*.js', encoding='utf-8', errors='ignore').read()
for m in re.finditer('video-progress', s):
    print(m.start())          # 先拿偏移
print(s[158000:164500])       # 再切片看上下文
```

---

## 文档与产物索引

| 路径 | 内容 |
|---|---|
| [docs/reverse/unpack.md](docs/reverse/unpack.md) | 解包步骤、产物结构、关键 JS 文件索引、定位速查表 |
| [docs/reverse/analysis.md](docs/reverse/analysis.md) | 协议全貌：登录加密、拦截器、学习上报、心跳 WS、反作弊校验 |
| `reverse/www-extracted/` | APK 解包出的前端源码（Cordova H5，约 173MB） |
| `reverse/jadx-out/` | Java 层反编译产物（业务价值低，壳与插件） |
| `reverse/oauth-main.js` | OAuth 登录页独立入口脚本（非 webpack，可直接阅读） |
| `reverse/diag.py` | 登录页 DOM 诊断脚本（Playwright） |

### 关键代码速查

| 想找什么 | 文件 | 关键字 |
|---|---|---|
| 请求拦截器 / emulateJSON | `www-extracted/js/app.*.js` | `emulateJSON`、`interceptors` |
| AES 字段加密 | 同上（module 165） | `AES`、`ECB`、`encrypt` |
| API URL 常量表 | 同上 | `urlRoot`（`api/v1/`） |
| 学习进度上报 | `www-extracted/js/module-study.*.js` | `video-progress`、`doc-progress`、`start-progress` |
| 心跳 WebSocket | 同上 | `ws/course`、`PING` |
| 小节类型枚举 | 同上 | `sectionTypes` |

---

## 脱敏说明

结论性文档（`docs/reverse/*.md`）已脱敏：

| 原文 | 脱敏后 |
|---|---|
| 真实平台域名 | `<HOST>` |
| AES 密钥（16 字节） | `<AES_KEY_16B>`（实际值在 main 分支代码内） |
| 课程 / 小节 / 用户 ID | `<uuid-n>` |
| 账号、密码、token | 不收录 |

**解包产物为应用原生资源，保留原样未改**——里面自然包含真实常量与路径，这正是它们作为逆向产物的价值。
分析时请自行注意不要把产物中的敏感值带进公开文档。

---

## 阅读顺序

1. 下载安装包 → 对照 `docs/reverse/unpack.md` 复现解包；
2. 按 `docs/reverse/analysis.md` 逐条在源码里验证协议细节；
3. 回 [`main` 分支](../../tree/main)看对应实现，直接跑起来。
