# 逆向解包分析（脱敏版）

> 本分支只承载**逆向分析方法论与协议结论**，全部敏感信息已脱敏：
>
> | 原文 | 脱敏后 |
> |---|---|
> | 真实平台域名 | `<HOST>` |
> | AES 密钥（16 字节） | `<AES_KEY_16B>`（实际值仅存在于主分支 `mooc_api_login.py`） |
> | 课程 / 小节 / 用户 ID | `<uuid-1>`、`<uuid-2>` … |
> | 任何账号、密码、token | 一律不收录 |

主分支只保留可运行的工具代码；本分支补充「这些代码是怎么逆出来的」。

## 文档索引

| 文件 | 内容 |
|---|---|
| [unpack.md](unpack.md) | APK 解包步骤、产物结构、关键 JS 文件索引 |
| [analysis.md](analysis.md) | 协议全貌：登录、拦截器、学习上报、心跳 WS、反作弊校验 |
| [credential-and-completion-findings.md](credential-and-completion-findings.md) | 账密换票 `90105` 根因、课程层结算与班级详情路由修复、MuMu/REA 状态 |
| [../reverse/LOGIN_RETEST_20261212.md](../reverse/LOGIN_RETEST_20261212.md) | 登录换票复测记录：锁号事故复盘、`90105` 临时状态定论、save_cookie 注入页面级未生效待解 |

## 阅读顺序

1. 先看 `unpack.md` 复现解包，拿到前端源码；
2. 再按 `analysis.md` 逐条对照源码验证协议细节；
3. 看 `credential-and-completion-findings.md` 对照真实排障与油猴脚本修复；
4. 最后回主分支看对应实现（`mooc_api_login.py` / `mooc_ws.py` / `mooc_auto_study.py`）。
