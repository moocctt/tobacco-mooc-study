# 更新日志

> 本文件由 `scripts/changelog.js` 从 git 提交历史自动生成，请勿手工编辑。
> 版本号取自 userscript 的 `@version`：脚本靠它触发脚本站更新，所以升版之后的改动归入「未发布」。

## 未发布

> 已合并但尚未升版（当前发布版为 0.0.30）。

### 新功能

- **userscript**: 汇总等待日志注明平台延迟汇总约15-20分钟属正常（真机实测专题层汇总节奏） ([536bdf2](https://github.com/moocctt/tobacco-mooc-study/commit/536bdf2cc3f913211d1d60199a1b4d0a9cd9cb80))
- **userscript**: 班级结业缺口点名——必修考试/活动未通过时直接提示结业还差什么，不再只等刷新复核 ([f03656d](https://github.com/moocctt/tobacco-mooc-study/commit/f03656d6ba688f25f9fb79e3e442d715f4e848f5))
- **userscript**: 任务模式预扫描快速锁定必修未完成课程/小节并前置学习，已学完待结算单独提示 ([ea4bbb4](https://github.com/moocctt/tobacco-mooc-study/commit/ea4bbb41ee74a4fa997f706683a502e027a166f6))
- **userscript**: 课程库课程上报改为全字段 AES-128-ECB 加密 ([d632063](https://github.com/moocctt/tobacco-mooc-study/commit/d6320637e78e7f8fb371d2e1bccca92b73c05dea))

### 修复

- **userscript**: 预扫描复用注册结果时 versionId 做空值回落，与 openCourse 同形（复审指出 unattended 缺 || ""，字段缺失时会丢查询参数） ([d9781e3](https://github.com/moocctt/tobacco-mooc-study/commit/d9781e3e630e6793ce5b781c219052009cc6c271))
- **userscript**: 登录校验探测改带真实任务参数——此前空参数恒返回 422，被当成成功而谎报「登录已验证」（Bug1 真机根因） ([3796fc9](https://github.com/moocctt/tobacco-mooc-study/commit/3796fc992269662a715a94098cf8a12c625fb014))
- **userscript**: 预扫描误把 openCourse 三元组当 det 用导致任务模式扫描必败——改用解构并缓存注册结果供学习阶段复用（省一次 register/info 往返）；补注册 login-repair/resume-progress 进 runner ([7efcf8d](https://github.com/moocctt/tobacco-mooc-study/commit/7efcf8d92cf2cf08314d9d054008862b282e4f80))
- **userscript**: Bug1 页面登录态与令牌不一致自愈——验证成功同步 localStorage.token 并刷新，失败清理同 access 死残留 ([9880da3](https://github.com/moocctt/tobacco-mooc-study/commit/9880da3e42afd7fe6aa5c4581a24dd54d9f7457a))
- **userscript**: runAll 返回 pending 时安排延迟刷新，兑现“稍后刷新复核” ([ff681f9](https://github.com/moocctt/tobacco-mooc-study/commit/ff681f9b2687b710cb60e60fb1d9d1b27ab50484))
- **userscript**: 站内 Authorization 头统一归一化为 Bearer__ ([10a0dc1](https://github.com/moocctt/tobacco-mooc-study/commit/10a0dc10108d733caee7cba310951fb9c18b46aa))

### 杂务

- 忽略本地审计轨迹目录 .audit/ ([b1113c8](https://github.com/moocctt/tobacco-mooc-study/commit/b1113c85800d45c9caf1bc0c976ae3dfd7f63337))

## 0.0.30 — 2026-12-08

### 修复

- **userscript**: support class detail completion check ([0ceb1c6](https://github.com/moocctt/tobacco-mooc-study/commit/0ceb1c6958f6b6c64b63fca0c334f19157de1831))

## 0.0.29 — 2026-12-08

### 修复

- **userscript**: confirm course completion before success ([f2a7abe](https://github.com/moocctt/tobacco-mooc-study/commit/f2a7abec40289d9284b60f61b56523b6f0f10aa2))

## 0.0.28 — 2026-12-08

### 新功能

- add credential login to userscripts ([7757b80](https://github.com/moocctt/tobacco-mooc-study/commit/7757b803c6bcd7610a8d3409aa33f76c7ec9aa1b))

### 修复

- align credential login token and panel state ([15eb796](https://github.com/moocctt/tobacco-mooc-study/commit/15eb79680a23e0ef6a578b4e0fc87dd651ef3a69))

## 0.0.27 — 2026-12-07

### 新功能

- **userscript**: 0.0.27 生活化参照加 emoji、档位迟滞与配额状态，文案全量用户化 ([aea83c0](https://github.com/moocctt/tobacco-mooc-study/commit/aea83c0f2874ff0cdfdcb5cc2d06f01770801120))

### 文档

- record credential login pitfalls ([7565c5e](https://github.com/moocctt/tobacco-mooc-study/commit/7565c5ed42aff208b29948a65af46b037ad7627c))

## 0.0.26 — 2026-12-06

### 修复

- **userscript**: hover/active 按钮色跟随主题派生，消除红色主题下的绿色裂色 ([2788c3f](https://github.com/moocctt/tobacco-mooc-study/commit/2788c3fb55c014007187614df1c3046c7981854f))
- **userscript**: 面板底部版本与快刷主动风险提醒 ([c36a40c](https://github.com/moocctt/tobacco-mooc-study/commit/c36a40c9396921797f5039e42ab35b01b30c34a5))
- **userscript**: 0.0.26——只刷必修、总剩余生活化参照、点击式文案与配额/多开提醒 ([5dcfa37](https://github.com/moocctt/tobacco-mooc-study/commit/5dcfa37da406c38604f502c9baf97799100546e7))

### 文档

- move skills testing guide to skill branch ([ec46920](https://github.com/moocctt/tobacco-mooc-study/commit/ec46920e0cf7f271d07b037adc93ddc3bddbee6a))
- 研究并成文 skills 的测试与迭代优化方法 ([269b77f](https://github.com/moocctt/tobacco-mooc-study/commit/269b77fa7d913cf244d4186960dd1acabfc46f84))

## 0.0.25 — 2026-12-05

### 新功能

- **release**: 版本发布自动化（bump + 徽章 + 提交 + 脚本猫即时同步） (#53) ([c655306](https://github.com/moocctt/tobacco-mooc-study/commit/c6553064ad5a0ccc0cf8365d9e0e9d16d394c59e))
- **ui**: 生活化参照移到按钮总进度处（0.0.25） (#49) ([a1da52d](https://github.com/moocctt/tobacco-mooc-study/commit/a1da52df1f4ecb7d30da0212ef26a5a1f8b5dee3))

### 修复

- **readme**: GreasyFork 版本徽章数据源改用 jsDelivr（shields 拉 raw 受限，实测 resource not found） (#52) ([31af29e](https://github.com/moocctt/tobacco-mooc-study/commit/31af29e08b0b8417370c5df70040a88e25667064))

### 文档

- **readme**: 版本徽章对齐样式并链接到脚本站详情页 (#54) ([2a568dd](https://github.com/moocctt/tobacco-mooc-study/commit/2a568ddfa9b63780fd70d6aaa28e41eef7572ad9))
- **faq**: 补充面板 [诊断] 日志说明 (#50) ([df53cf4](https://github.com/moocctt/tobacco-mooc-study/commit/df53cf49ca5f8b6ab28dd5a0227719846d1e4568))

### 其他

- 新增脚本站版本徽章 (#51) ([79faa3c](https://github.com/moocctt/tobacco-mooc-study/commit/79faa3c4eeb3a349b545fa84c131311943314bee))

## 0.0.24 — 2026-12-05

### 修复

- **progress**: 恢复连续性 + 剩余时间简化 (#48) ([6566f5a](https://github.com/moocctt/tobacco-mooc-study/commit/6566f5aa0be353d370d41c4e1709ad9b83ed2236))

### 其他

- 烟草网络学院 · 学习助手 v0.0.24（单提交快照，历史已清理） ([c6eb2c3](https://github.com/moocctt/tobacco-mooc-study/commit/c6eb2c30ba3476144e569bcca1b2606f2291328b))
