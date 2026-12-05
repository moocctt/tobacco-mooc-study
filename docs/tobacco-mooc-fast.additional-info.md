# 快速学习助手（快速刷课）

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-header.svg" width="100%" alt="快速刷课模式头图：一门课几分钟学完，学时报满自动终报结算">
</p>

## 它能帮你做什么

一句话：**把「我的任务」里没学完的必修课，在几分钟内自动学完。**

- 一门 4 学时（约 2 小时视频）的课，**5 分钟左右**自动走到 100%；
- 自动逐课、逐小节推进，视频、音频、文档、外链、图片全部处理；
- 学时报满自动发出「结算终报」，课程和上级专题随之显示已完成；
- **某些班级类任务**（如各类培训班）会自动展开成在线课程逐门处理；
- 考试、问卷、需要真实作答的内容**不会碰**，如实跳过并告诉你。

不需要挂机等待，点一个按钮，看着面板进度走完，刷新页面学时就落袋了。

> 想要「看起来像真人在听课」的低风险方式？同仓库还有 **无人值守学习助手**：真实播放、学时与真实时间 1:1，适合挂过夜。两个脚本二选一，不要同时开。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/pacing.svg" width="100%" alt="节奏对比：快速刷课约 5 分钟拿满一门 4 学时课，无人值守下学时与真实时间 1:1 增长">
</p>

## 第一步：安装一个「用户脚本管理器」扩展

油猴脚本本身不是普通软件，它需要浏览器里先有一个「用户脚本管理器」扩展来运行它。常用的有三家，**任选其一**：

| 扩展 | 特点 | 适合谁 |
| :-- | :-- | :-- |
| **脚本猫 ScriptCat**（推荐） | 国产扩展，官网直接下载，**全程不需要访问谷歌** | 国内网络、新手 |
| **篡改猴 Tampermonkey** | 用户量最大、生态最全 | 需要能访问应用商店 |
| **暴力猴 Violentmonkey** | 开源轻量 | 略懂动手的用户 |

### 方案 A：脚本猫（国内网络首选，零门槛）

1. 浏览器打开官网 <https://scriptcat.org/>；
2. 首页点「下载」→ 按提示安装（支持 Chrome / Edge / Firefox）；
3. 装完浏览器右上角会出现脚本猫图标——扩展就绪。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-scriptcat-home.png" width="480" alt="脚本猫官网：首页有「添加到 Chrome 浏览器」按钮与脚本搜索">
</p>


脚本猫官网和它的脚本商店都在国内可直连，**整个流程不需要任何代理**。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-scriptcat-install.png" width="480" alt="脚本猫商店中的快速刷课脚本页面，右上角为安装按钮">
</p>


### 方案 B：篡改猴 Tampermonkey

正常安装入口是 Chrome 应用商店：<https://chromewebstore.google.com/detail/tampermonkey/dhdgffkkebhmkfjojejmpbldmpobfkfo>

**国内网络打不开谷歌商店？** 这是最常见的问题，四条路任选：

1. **换 Edge 商店装篡改猴**（最省事）：Edge 浏览器或 Chrome 里打开
   <https://microsoftedge.microsoft.com/addons/detail/tampermonkey/iikmkjmpaadaobahmlepeloendndfphd>
   ——微软商店国内可直连，装出来的篡改猴在 Chrome 里也能用（Chrome 允许安装 Edge 商店提供的 crx 包时需从 Edge 商店页面安装到 Edge；若想在 Chrome 用，见第 3 条）。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-edge-store-tampermonkey.png" width="480" alt="微软 Edge 商店中的篡改猴页面：1300 万+ 用户、特别推荐">
</p>

2. **开代理**再访问谷歌商店：有代理工具的用户直接走这条路。
3. **离线 crx 安装**：从篡改猴官方 GitHub Releases（<https://github.com/Tampermonkey/tampermonkey/releases>）下载 crx，Chrome 打开 `chrome://extensions` → 右上角开「开发者模式」→ 把 crx 拖进页面。**只从官方渠道下载**，来路不明的 crx 不要装。也可以在篡改猴官网 <https://www.tampermonkey.net/> 按浏览器下载。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-tampermonkey-site.png" width="480" alt="篡改猴官网下载页：按 Chrome/Edge/Firefox 等浏览器提供下载入口">
</p>

4. **Firefox 用户**：直接在 Firefox 附加组件中心装 <https://addons.mozilla.org/firefox/addon/tampermonkey/>（国内一般可直连）。

### 方案 C：暴力猴 Violentmonkey

1. Firefox 用户：<https://addons.mozilla.org/firefox/addon/violentmonkey/>；
2. Chrome/Edge 用户：从官方 GitHub Releases <https://github.com/violentmonkey/violentmonkey/releases> 下载 crx，按方案 B 第 3 条的方式拖入（需开「开发者模式」）；
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-violentmonkey-releases.png" width="480" alt="暴力猴官方 GitHub Releases 页面：下载对应版本的 crx">
</p>

3. 或在 Edge 商店搜索 Violentmonkey 安装。

## 第二步：给扩展「允许运行用户脚本」的权限

Chrome 138 起，浏览器把用户脚本收进了独立开关。**不开这一步，脚本装上了也不会运行，而且不报任何错误**——这是新手最容易踩的坑：

1. 地址栏输入 `chrome://extensions` 回车；
2. 找到刚装的扩展（篡改猴 / 脚本猫 / 暴力猴），点「详情」；
3. 打开 **「允许运行用户脚本」** 开关；
4. 个别版本还需要回到扩展页打开右上角「开发者模式」。

Edge 和 Firefox 一般没有这道开关，装好即可。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-chrome-extensions.png" width="480" alt="Chrome 扩展管理页：右上角为开发者模式开关，每个扩展的详情页里有「允许运行用户脚本」开关">
</p>


## 第三步：安装脚本

三种方式任选其一：

**方式 A：GreasyFork 一键安装**（国内可直连）

- 快速刷课：<https://greasyfork.org/zh-CN/scripts/604497>
- 打开页面 → 点绿色的「安装此脚本」→ 扩展弹出确认 → 确认。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-greasyfork-install.png" width="480" alt="GreasyFork 上的快速刷课脚本页面，绿色安装此脚本按钮">
</p>


**方式 B：脚本猫商店安装**（脚本猫用户首选）

- 快速刷课：<https://scriptcat.org/zh-CN/script-show-page/9059>
- 打开页面 → 点「安装」→ 脚本猫弹窗确认。

**方式 C：复制源码粘贴**（商店打不开时的兜底）

1. 打开源码页：<https://github.com/moocctt/tobacco-mooc-study/raw/refs/heads/main/userscript/tobacco-mooc-fast.user.js>（GitHub 打不开时，可先解决 GitHub 访问，或在本仓库页面下载后用记事本打开复制全部内容）；
2. 点浏览器右上角扩展图标 → 篡改猴选「添加新脚本」（`+` 号）/ 脚本猫选「新建脚本」/ 暴力猴选「添加新脚本」；
3. 把编辑器里的模板**全部删掉**，粘贴源码 → `Ctrl+S` 保存。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-greasyfork-code.png" width="480" alt="GreasyFork 代码页：带行号的脚本源码，可全选复制">
</p>


> 复制时注意别漏掉第一行 `// ==UserScript==`——缺它扩展不认这份脚本，也不会报错，只会在列表里显示一条空白。

## 第四步：使用

1. 浏览器正常登录 <https://mooc.ctt.cn>。登录页有三种方式：**微信扫码**、**「烟草网络学院」APP 扫码**、**账号密码 + APP 动态口令**（口令在 APP 内获取，输入账密后页面会弹出动态口令输入框）；
2. 登录后随便打开一个课程页或回到首页——**右下角出现悬浮面板**（暖纸底，强调色自动取自平台品牌色）；
3. 面板日志出现「登录态可用（已能获取学习任务）」说明一切就绪；
4. 点 **「开始全部任务」**——脚本自动逐课推进；
   - 停在某个课程/专题页时，按钮变为「开始本课程」，只处理这一门；
   - 随时点 **「停止」**，停止会等当前这一轮报完再退，不留半条日志；
5. 全部处理完，页面 2 秒后自动刷新，学时直接显示在平台上；
6. 完成后在「我的任务」/ 专题页确认状态为已完成。

**日常就三步：打开平台 → 点开始 → 等刷新。**
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-24-fast-ready.png" width="480" alt="面板待机：按钮显示开始全部任务">
</p>

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-25-fast-running.png" width="480" alt="面板学习中：进度条推进、日志逐条入账">
</p>

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-26-fast-done.png" width="480" alt="面板完成：复位等待下一门">
</p>


## 使用建议与技巧

- **每天有 24 小时学时配额**（平台按日累计上限）。配额用完后继续上报不会入账，脚本会检测到并明确提示「当天配额已用完，次日再试」——这不是脚本的错，是平台的天花板。
- 一批任务里夹杂考试、问卷，脚本会跳过它们并写进日志，**考试请自己认真作答**。
- **某些班级类任务**（既有直播又有在线课程的培训班）会自动展开课程列表逐门处理；直播需要按时真实参加，脚本不代劳。
- 面板可以拖拽、折叠，位置和状态会记住；日志区保留最近 60 行，出问题先看日志。
- 油猴菜单里可以调「单档秒数」（默认 600，≥30），一般不用动。

## 常见问题（FAQ）

<details>
<summary>谷歌商店打不开 / 商店安装一直转圈</summary>

国内网络访问谷歌服务被阻断，与脚本无关。解决：① 用微软 Edge 商店安装扩展（国内直连）；② 安装脚本猫（国产，官网直连）；③ 有代理则开代理访问；④ 离线 crx 拖入（只从官方 GitHub 下载）。详见上文「第一步」。

</details>

<details>
<summary>脚本装了但面板一直不出现</summary>

按顺序检查：① 当前页面是否为 `mooc.ctt.cn`（其他网站不挂面板）；② 是否停在 `#/login` 登录页（登录页不挂面板，先登录）；③ `chrome://extensions` 里「允许运行用户脚本」开关是否打开；④ 装完后是否刷新过页面。

</details>

<details>
<summary>面板出现但显示「未登录」/「去登录」</summary>

先在网页上完成登录（含 APP 动态口令验证），然后刷新页面。脚本只借用你已在网页上登录好的会话——它不收集、不保存账号密码，也不代你登录。

</details>

<details>
<summary>日志显示「已捕获令牌（登录态待验证）」没有下文</summary>

捕获到令牌不等于登录态可用。脚本会实际拉一次学习任务来验证：通过则提示「登录态可用（已能获取学习任务）」；失败则提示重新登录。刷新页面重新登录一次即可。

</details>

<details>
<summary>报 401 或 errorCode 90901 / 90902</summary>

登录态失效。在页面里重新登录、刷新页面、再点开始。脚本会先自动回读新令牌重试一次，仍失败才停下。

</details>

<details>
<summary>日志里的 [诊断] 行是什么意思？</summary>

每 3 轮上报后脚本会自动「体检」一次：独立回查服务端实际记录的学时，确认报上去的时长**真的被平台记账了**。
字段含义：`已报 Xs`（本小节累计上报）｜`rem Ys`（平台剩余时长）｜`服务端学时 Zs`（服务端实记）｜`finish`（完成状态）｜`已入账 / 未增长`（服务端学时是否增长）。
看到「已入账」即健康；连续 3 次「未增长」会触发停止并提示未入账（详见下一条）。

</details>

<details>
<summary>提示「服务端学时未入账」/「当日 24 小时学时配额已用完」</summary>

平台按日累计学时，上限约 24 小时；到顶后继续上报会被静默拦截（HTTP 200 但不入账）。**这是平台天花板，次日配额刷新后再跑**。若次日仍如此，可能是平台验证防护，联系脚本作者前先换一天再试。

</details>

<details>
<summary>班级类任务（培训班、专卖学习等）会处理吗？</summary>

支持（0.0.23 起）。**某些班级类任务**（businessType 5，如各类培训班）会自动展开为在线课程列表逐门处理；直播需要按时真实参加，日志里会说明直播数量。平台班级结构多样，若你的班级展开失败，把面板日志发给我们补充适配。

</details>

<details>
<summary>视频显示「复习」但专题不显示「已完成」？（旧版本遗留）</summary>

0.0.23 已修复：学时报满的最后一轮会自动补发平台的结算终报。如果还有 0.0.22 时代遗留的这种小节，用 0.0.24 重新跑一遍「开始全部任务」，脚本检测到后会自动补发终报并完成结算。

</details>

<details>
<summary>提示「另一个标签页的学习脚本正在运行」</summary>

两个脚本共用一把会话锁：同页互斥、跨标签页 45 秒内防多开。关掉多余标签页，或等 45 秒再点开始。

</details>

<details>
<summary>「快速刷课」和「无人值守」能一起用吗？</summary>

不能。两者机制不同、共用一把会话锁，同时启用会互相拒启动。想要快用本脚本；想要低风险挂机用「无人值守学习助手」。

</details>

## 风险提示

- 自动化脚本存在账号风控风险，学时也可能被平台撤销，**后果自负**；
- 平台页脚明确标注「禁止刷课」——请自行权衡使用方式与频率，本脚本按日配额上限自动停手，不突破平台硬边界；
- 平台规则随时可能收紧，方案依赖的机制一旦变更就整体失效；
- 仅供个人账号的学习进度管理与协议研究，**不得用于代刷、售卖或商业用途**；
- 本脚本为非官方工具，与平台方无任何关系，不提供任何形式的担保。
- **法律风险评估**：三类角色的风险阶梯与具体条文分析，见 [docs/legal-risk-assessment.md](https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/docs/legal-risk-assessment.md)（也可在本仓库 docs/ 目录阅读）；
