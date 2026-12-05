# 更新日志

> 本文件由 `scripts/changelog.js` 从 git 提交历史自动生成，请勿手工编辑。
> 版本号取自 userscript 的 `@version`：脚本靠它触发脚本站更新，所以升版之后的改动归入「未发布」。

## 未发布

> 已合并但尚未升版（当前发布版为 0.0.24）。

### 文档

- **legal**: 新增「开发者的自守建议」章节 (#47) ([ab8e3a9](https://github.com/moocctt/tobacco-mooc-study/commit/ab8e3a93ed45c7c702936384bc902dce1ed3c1e7))
- 新增法律风险评估文档（含企事业单位职工视角） (#46) ([c1bd897](https://github.com/moocctt/tobacco-mooc-study/commit/c1bd8970b05fb21f169330812aa0ca31ca32634c))
- **guide**: 补全新手文档全部配图 (#45) ([14da897](https://github.com/moocctt/tobacco-mooc-study/commit/14da897029e83b46ed2b2f103df89d9e88af3fb5))
- **guide**: 小白文档补充全流程截图 (#44) ([8cfee1f](https://github.com/moocctt/tobacco-mooc-study/commit/8cfee1fcf76b73702a9718fb72c332e2d7e47b40))
- 班级任务说明泛化——所有班级类任务（培训班）均自动展开，不限专卖学习 (#43) ([3ebc90a](https://github.com/moocctt/tobacco-mooc-study/commit/3ebc90ac4a0c253569a60fc09dcfe5c566e6602f))

### 其他

- docs+fix: 小白友好文档重写、README 原理加深、专题 link-pc 路由识别 (#42) ([dcf25d6](https://github.com/moocctt/tobacco-mooc-study/commit/dcf25d6b48b4940cb95d02abbd0ae0b0a49b9f44))

## 0.0.24 — 2026-12-05

### 其他

- 0.0.24 —— 边界加固与性能打磨 (#41) ([8cb7397](https://github.com/moocctt/tobacco-mooc-study/commit/8cb7397084a39b23da53c2f124c7e66d5bcc16b1))

## 0.0.23 — 2026-12-01

### 新功能

- 终报 flush=true 结算专题，班级任务自动展开，面板主题采样 (0.0.23) ([5cd7ca4](https://github.com/moocctt/tobacco-mooc-study/commit/5cd7ca44fb0cb2c07e41ee1bee76c2985ea3e3c7))

### 修复

- **study**: 学时已满但缺终报时补发 flush=true，消除误报未入账 (#40) ([e42124f](https://github.com/moocctt/tobacco-mooc-study/commit/e42124f5d5234a70407e7dd99cf7554fd5f12272))

### 文档

- 分标题恢复纯文本 H2，撤下章节横幅图 (#38) ([c70333b](https://github.com/moocctt/tobacco-mooc-study/commit/c70333b141e65540ecc2234a2ec0a76e24831f93))
- **visual**: 发布页文档装修：专属头图与章节横幅 (#37) ([8679f82](https://github.com/moocctt/tobacco-mooc-study/commit/8679f82f25e00421bb3d2362896562e865405872))
- README 以原理为主，发布页文案聚焦使用、FAQ 与风险 ([99947fa](https://github.com/moocctt/tobacco-mooc-study/commit/99947fae0f0030f991da5198f4d71c78e584d571))

### 杂务

- .impeccable/ 本地设计稿不入库 (#39) ([417b976](https://github.com/moocctt/tobacco-mooc-study/commit/417b9763b3492ed2fdcc630d56f8923b628d70dd))

## 0.0.22 — 2026-11-21

### 修复

- **auth**: 占位登录态不再被当成已登录 (#32) ([a5b73ba](https://github.com/moocctt/tobacco-mooc-study/commit/a5b73bac8ff50e243eedef9319fae77f0f280c4d))

### 文档

- 补充真实测试多阶段截图并脱敏 (#35) ([bf8cebd](https://github.com/moocctt/tobacco-mooc-study/commit/bf8cebd9884fe61e6d341aa3818e01a2e4881730))
- 使用真实账号截图并脱敏 (#34) ([61b7105](https://github.com/moocctt/tobacco-mooc-study/commit/61b71050fac0460b511d31eddd61f8ad11b0c8b9))
- 优化截图位置并替换运行态截图 (#33) ([cf76193](https://github.com/moocctt/tobacco-mooc-study/commit/cf7619380ad1062290049b79da88746181e83393))

## 0.0.21 — 2026-11-19

### 新功能

- **ui**: 优化面板文案与视觉，并恢复导航栏取色 (#31) ([262f091](https://github.com/moocctt/tobacco-mooc-study/commit/262f091b8cda537dcd52b3367c65f8accfe41f69))

## 0.0.20 — 2026-11-19

### 修复

- 核验服务端学时，未入账停止空转 (#30) ([3eb8264](https://github.com/moocctt/tobacco-mooc-study/commit/3eb8264e1af3480c82fc3f4c4a2b5d1136ebac29))

## 0.0.19 — 2026-11-18

### 修复

- 快刷剩余时长停滞不再观察阻塞 (#29) ([d7d46d7](https://github.com/moocctt/tobacco-mooc-study/commit/d7d46d7f25fee58c6f8938dca4cf32f7a9582111))

## 0.0.18 — 2026-11-18

### 修复

- 快刷停滞不再停，无人值守停止同步暂停播放 (#28) ([9c70561](https://github.com/moocctt/tobacco-mooc-study/commit/9c70561e1ab45a58316231d2c76ffefbb42adbd4))

## 0.0.17 — 2026-11-18

### 新功能

- **ui**: 折叠面板仍显示状态与进度 (#27) ([c9db5b7](https://github.com/moocctt/tobacco-mooc-study/commit/c9db5b75173547345430267e2cf2fa8c430f83a6))

## 0.0.16 — 2026-11-18

### 新功能

- **ui**: 运行时按钮悬停显示停止 (#26) ([1ab3b13](https://github.com/moocctt/tobacco-mooc-study/commit/1ab3b130ed511784e6e46bd72d673cb129c32d8e))

## 0.0.15 — 2026-11-18

### 新功能

- **ui**: 快刷脚本不显示剩余时间 (#25) ([3842e87](https://github.com/moocctt/tobacco-mooc-study/commit/3842e878bf14061831cb737393f4a64602843c83))

## 0.0.14 — 2026-11-18

### 修复

- **ui**: 快速模式首轮也显示 ETA (#24) ([df60384](https://github.com/moocctt/tobacco-mooc-study/commit/df6038405ee2bf9f4ac961b7f9f48c8e9193e411))

## 0.0.13 — 2026-11-18

### 新功能

- **ui**: 剩余时间加上生活化参照 (#23) ([0a832c7](https://github.com/moocctt/tobacco-mooc-study/commit/0a832c7e142e683eece60d34329bb3c89acd22ee))

## 0.0.12 — 2026-11-18

### 修复

- **auth**: review-loop 修复与鉴权回归测试 (#22) ([7f69932](https://github.com/moocctt/tobacco-mooc-study/commit/7f699328985282a3db8a04f5f912e970cd5a0360))

## 0.0.11 — 2026-11-18

### 重构

- **auth**: 移除账密保存与自动重登，只用页面登录态 (#21) ([c61ad02](https://github.com/moocctt/tobacco-mooc-study/commit/c61ad025490914da70249bf068d01bbd5207622a))

## 0.0.10 — 2026-11-18

### 杂务

- **panel**: 移除面板深色主题 (#20) ([b4361ed](https://github.com/moocctt/tobacco-mooc-study/commit/b4361ed097ab21e675f9562f25ddefc5f0a1f908))

## 0.0.9 — 2026-11-18

### 修复

- **unattended**: 从课程详情页启动时不再跳过播放页，播到底后等平台结算 (#19) ([69017d8](https://github.com/moocctt/tobacco-mooc-study/commit/69017d83fe3d72c01c4b03c264f1e796c0fa57de))

## 0.0.8 — 2026-11-18

### 修复

- **unattended**: 副行进度跟随播放器而不是平台记录位置 (#18) ([fd72e8e](https://github.com/moocctt/tobacco-mooc-study/commit/fd72e8e03b3607e1ddc916a94e73e71b6f1d77fd))

## 0.0.7 — 2026-11-17

### 修复

- **unattended**: 副行改「已播」并按 1:1 剩余时间显示 ETA (#17) ([4fc556d](https://github.com/moocctt/tobacco-mooc-study/commit/4fc556de8568c2ce09a09023e7e4b84150f75459))

## 0.0.6 — 2026-11-17

### 新功能

- **unattended**: 只驱动页面真实播放，不代报任何进度 (#16) ([a0d596e](https://github.com/moocctt/tobacco-mooc-study/commit/a0d596e7992a268d50eb2337eccbd169e723f814))

## 0.0.5 — 2026-11-16

### 新功能

- **ci**: 用 GitHub Actions 自动生成 CHANGELOG (#14) ([9839020](https://github.com/moocctt/tobacco-mooc-study/commit/983902008ec8cff7ec3b005045bc513d306d6ab6))

### 修复

- **ci**: 修 changelog 的两处误判 (#15) ([9c0cc92](https://github.com/moocctt/tobacco-mooc-study/commit/9c0cc9209822adede4bfa6de69000e8ac21f3d60))
- 修幽灵锁误报与停止按钮文案滞后 (#13) ([f84da08](https://github.com/moocctt/tobacco-mooc-study/commit/f84da087e49bdb6d8f0ab3af0bc53115bbc91705))

### 样式

- **panel**: 精修面板视觉与信息层级 (#6) ([99d4696](https://github.com/moocctt/tobacco-mooc-study/commit/99d4696286ff688816f88c40419a0011090a7460))

## 0.0.4 — 2026-11-16

### 其他

- 面板改版：去掉进度条，按钮底色直接表示总进度 (#5) ([f0b7c02](https://github.com/moocctt/tobacco-mooc-study/commit/f0b7c02a36ba69222d8fe66e270cea61cf83a7ef))

## 0.0.1 — 2026-11-14

### 新功能

- **panel**: 面板改为「进度区 / 按钮 / 日志区」三段布局 (#3) ([ae12e4d](https://github.com/moocctt/tobacco-mooc-study/commit/ae12e4d990da9798cf69075a15688fd3d4df9d7f))

### 其他

- Initial commit ([5519d24](https://github.com/moocctt/tobacco-mooc-study/commit/5519d24c28798bc297b3526142ec50bf6ae2b26a))
