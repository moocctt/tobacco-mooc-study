# 自动学习助手（无人值守）

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-unattended-header.svg" width="100%" alt="无人值守模式头图：真实播放不代报，学时与真实时间 1:1，静音挂后台自动续播">
</p>

## 它能帮你做什么

一句话：**把没学完的必修课真实地一集一集看完——你不用盯着，学时由平台自己记。**

- 真实打开课件、真实播放，**一个上报请求都不发**，从平台侧看就是有人开着页面听课；
- 自动逐课推进：上一集播完自动下一集，翻页、刷新后可以自动续跑；
- 播放器自动静音、画质降到普清、页面保活——挂在后台标签页里就行；
- 学时与真实时间 **1:1 增长**：一门 4 学时的课就是 4 小时，不快，但稳；
- 考试、问卷等需要真实作答的内容直接跳过。

> 想几分钟学完？同仓库还有 **快速刷课学习助手**，但两者机制不同、互斥运行，一次只开一个。追求低风险选本脚本，追求速度选快速刷课。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/pacing.svg" width="100%" alt="节奏对比：快速刷课约 5 分钟拿满一门 4 学时课，无人值守下学时与真实时间 1:1 增长">
</p>

## 第一步：安装一个「用户脚本管理器」扩展

油猴脚本需要一个「用户脚本管理器」扩展来运行。常用三家**任选其一**：

| 扩展 | 特点 | 适合谁 |
| :-- | :-- | :-- |
| **脚本猫 ScriptCat**（推荐） | 国产扩展，官网直接下载，**全程不需要访问谷歌** | 国内网络、新手 |
| **篡改猴 Tampermonkey** | 用户量最大、生态最全 | 需要能访问应用商店 |
| **暴力猴 Violentmonkey** | 开源轻量 | 略懂动手的用户 |

### 方案 A：脚本猫（国内网络首选，零门槛）

1. 浏览器打开官网 <https://scriptcat.org/>；
2. 首页点「下载」→ 按提示安装（支持 Chrome / Edge / Firefox）；
3. 装完浏览器右上角出现脚本猫图标——扩展就绪。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-scriptcat-home.png" width="480" alt="脚本猫官网：首页有「添加到 Chrome 浏览器」按钮与脚本搜索">
</p>


脚本猫官网和脚本商店国内可直连，**全程无需代理**。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-scriptcat-install-unattended.png" width="480" alt="脚本猫商店中的无人值守脚本页面，右上角为安装按钮">
</p>


### 方案 B：篡改猴 Tampermonkey

正常入口是 Chrome 应用商店：<https://chromewebstore.google.com/detail/tampermonkey/dhdgffkkebhmkfjojejmpbldmpobfkfo>

**国内网络打不开谷歌商店？** 四条路任选：

1. **换 Edge 商店装篡改猴**：打开 <https://microsoftedge.microsoft.com/addons/detail/tampermonkey/iikmkjmpaadaobahmlepeloendndfphd>（微软商店国内直连）；
2. **开代理**再访问谷歌商店；
3. **离线 crx 安装**：从篡改猴官方 GitHub Releases <https://github.com/Tampermonkey/tampermonkey/releases> 下载 crx，Chrome 打开 `chrome://extensions` → 开「开发者模式」→ 拖入 crx。**只从官方渠道下载**。也可以在篡改猴官网 <https://www.tampermonkey.net/> 按浏览器下载。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-tampermonkey-site.png" width="480" alt="篡改猴官网下载页：按浏览器提供下载入口">
</p>

4. **Firefox 用户**：<https://addons.mozilla.org/firefox/addon/tampermonkey/>。

### 方案 C：暴力猴 Violentmonkey

1. Firefox：<https://addons.mozilla.org/firefox/addon/violentmonkey/>；
2. Chrome/Edge：官方 GitHub Releases <https://github.com/violentmonkey/violentmonkey/releases> 下载 crx 拖入，或 Edge 商店搜索安装。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-violentmonkey-releases.png" width="480" alt="暴力猴官方 GitHub Releases 页面">
</p>


## 第二步：给扩展「允许运行用户脚本」的权限

Chrome 138 起的独立开关，**不开则脚本不运行且不报错**——新手第一大坑：

1. 地址栏输入 `chrome://extensions` 回车；
2. 找到扩展 → 点「详情」；
3. 打开 **「允许运行用户脚本」**；
4. 个别版本还需打开「开发者模式」。

Edge 和 Firefox 一般无需此步。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-chrome-extensions.png" width="480" alt="Chrome 扩展管理页：右上角为开发者模式开关，每个扩展的详情页里有「允许运行用户脚本」开关">
</p>


## 第三步：安装脚本

**方式 A：GreasyFork 一键安装**（国内可直连）

- 无人值守：<https://greasyfork.org/zh-CN/scripts/604496>
- 打开 → 点「安装此脚本」→ 扩展弹窗确认。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-greasyfork-install-unattended.png" width="480" alt="GreasyFork 上的无人值守脚本页面，绿色安装此脚本按钮">
</p>


**方式 B：脚本猫商店安装**

- 无人值守：<https://scriptcat.org/zh-CN/script-show-page/9058>
- 打开 → 点「安装」→ 脚本猫弹窗确认。

**方式 C：复制源码粘贴**（兜底）

1. 打开源码：<https://github.com/moocctt/tobacco-mooc-study/raw/refs/heads/main/userscript/tobacco-mooc-unattended.user.js>；
2. 扩展图标 →「添加新脚本」/「新建脚本」；
3. 清空模板 → 粘贴源码 → `Ctrl+S` 保存。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/guide-greasyfork-code-unattended.png" width="480" alt="GreasyFork 代码页：带行号的脚本源码，可全选复制">
</p>


> 第一行 `// ==UserScript==` 不能漏——缺了扩展不认，且不报错。

## 第四步：使用

1. 浏览器正常登录 <https://mooc.ctt.cn>。登录页有三种方式：**微信扫码**、**「烟草网络学院」APP 扫码**、**账号密码 + APP 动态口令**（口令在 APP 内获取）；
2. 任意页面右下角出现**悬浮面板**（暖纸底，强调色自动取自平台品牌色），日志出现「登录态可用（已能获取学习任务）」即就绪；
3. 点 **「开始全部任务」**（或停在课程页点「开始本课程」）；
4. 想挂过夜：油猴菜单里打开 **「自动续跑」**，把标签页留在后台——刷新、翻页、跳新课程页后它会自己接着跑；
5. 随时点 **「停止」**：会同步暂停播放器，不再续播；
6. 一门课播完，面板进度走一格；全部完成页面自动刷新落学时。

**挂机要点**：把标签页留在后台即可，浏览器对后台标签页的定时器有节流——最稳的挂法是**把标签页单独放一个窗口、不要最小化**，别和几十个标签页挤在一起。
<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-27-unattended-ready.png" width="480" alt="面板待机：按钮显示开始全部任务">
</p>

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-29-unattended-playing.png" width="480" alt="面板播放中：副行显示已播时长与体感剩余时间">
</p>

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-30-unattended-progress.png" width="480" alt="面板进度更新：日志按 20% 打点">
</p>


## 使用建议与技巧

- 播放器会被自动静音、降为普清：省带宽、后台稳定，不影响平台记录；
- 每天学时配额约 24 小时，平台到顶后不再记账，脚本会等超时并提示「平台未记录完成」——等次日即可；
- **某些班级类任务**（如各类培训班）会自动展开在线课程逐门播放（0.0.23 起）；直播需按时真实参加；
- 面板可拖拽、折叠，位置和状态会记住；日志保留最近 60 行。

## 常见问题（FAQ）

<details>
<summary>谷歌商店打不开</summary>

国内网络访问谷歌被阻断。解决：① 脚本猫官网直连安装脚本猫；② Edge 商店装篡改猴；③ 代理；④ 官方 GitHub 下载 crx 拖入。详见上文「第一步」。

</details>

<details>
<summary>面板一直不出现</summary>

检查：页面是否为 `mooc.ctt.cn`、是否停在登录页、`chrome://extensions` 的「允许运行用户脚本」是否打开、是否刷新过页面。

</details>

<details>
<summary>一直提示「播放页未出现播放器」</summary>

播放器 20 秒内没加载出来。多半是网络慢，或该课件类型本就不给播放器（看日志里的类型）。刷新重试；连续失败先换一门课。

</details>

<details>
<summary>播放器被静音了、画质被改了</summary>

故意的：静音 + 普清为了后台稳定推进，不影响平台记录。想自己看就停掉脚本手动调，下一次轮询它还会设回去。

</details>

<details>
<summary>日志显示「已捕获令牌（登录态待验证）」没有下文</summary>

捕获令牌≠登录可用。脚本会实际拉一次学习任务验证：通过提示「登录态可用」；失败提示重新登录。刷新页面重新登录即可。

</details>

<details>
<summary>报 401 或 errorCode 90901 / 90902</summary>

登录态失效。页面重新登录、刷新、再点开始。

</details>

<details>
<summary>提示「平台未记录完成, 已放弃」</summary>

脚本只负责打开课件、播完，不代报，所以平台不记账时它无计可施。常见原因：**当日学时到顶（约 24 小时/天）**，或该课件需要页面真实互动。等次日，或用「快速刷课」处理这一节。

</details>

<details>
<summary>挂后台进度变慢 / 被浏览器挂起</summary>

脚本会申请 `wakeLock` 并在暂停时自动续播，但浏览器对后台标签页定时器有节流。最稳做法：标签页单独一个窗口、不最小化。

</details>

<details>
<summary>提示「另一个标签页的学习脚本正在运行」</summary>

会话锁：同页互斥、跨标签页 45 秒防多开。关掉多余标签页或等 45 秒。

</details>

<details>
<summary>「快速刷课」和「无人值守」能一起用吗？</summary>

不能，互斥。同一时间只开一个。

</details>

## 风险提示

- 与「快速刷课助手」**互斥**，同一时间只开一个；
- 平台开了 `enableUnique=1` 检测多端同时学习——同一账号不要在多台设备、多个浏览器上同时跑；
- 虽然脚本不发任何上报请求，自动翻页与自动播放仍是自动化行为，存在账号风控风险，学时也可能被撤销，**后果自负**；
- 平台规则随时可能收紧，接口一变脚本就可能失效；
- 仅供个人账号的学习进度管理与协议研究，**不得用于代刷、售卖或商业用途**；
- 本脚本为非官方工具，与平台方无任何关系，不提供任何形式的担保。
- **法律风险评估**：三类角色的风险阶梯与具体条文分析，见 [docs/legal-risk-assessment.md](https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/docs/legal-risk-assessment.md)（也可在本仓库 docs/ 目录阅读）；
