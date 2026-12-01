<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-header.svg" width="100%" alt="fast 模式发布页头图：标题、一句话价值与面板要点">
</p>

# 快速学习助手（快速刷课）

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-01.svg" width="100%" alt="章节 01：能实现什么效果">
</p>

把「我的任务」里的必修课在几分钟内学完：一门 4 学时的课约 **5 分钟**走完，全程不用你看视频、不用挂着等。

- 自动逐课、逐小节推进，视频/音频/文档/外链/图片全部处理；
- 已完成的小节自动跳过，只补没学完的；
- 全部处理完自动刷新页面，学时直接落到面板上；
- 考试、问卷、评估这类需要真实作答的内容不会碰。

它只做一件事：**把每轮上报的时长攒得比真实时间快**。开始学习时把 `createTime` 挪到过去
（当前时间减去 `单档秒数 + 60~300s`），服务端按日志年龄算额度，于是每一轮都有整档额度可用；
轮与轮之间只歇 0.6~1.6 秒，而不是真的等满一轮时长。

不播放课件、不伪造播放进度——**只提交学习时长**，完成判定按累计学时算，跟播放器进度无关。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-02.svg" width="100%" alt="章节 02：安装">
</p>

1. 装一个用户脚本管理器：[Tampermonkey](https://www.tampermonkey.net/) / Violentmonkey / ScriptCat 都行。
2. Chrome 138 起，用户脚本是独立开关：打开 `chrome://extensions` → 找到扩展 →「详情」→
   打开 <mark>允许运行用户脚本</mark>。不开这一步，脚本装上了也不会执行，而且不会报错。
3. 在浏览器里正常登录 `mooc.ctt.cn`，确认能自己打开课程页面。

> 不要和「自动学习助手」（无人值守）同时启用。两者共用一把会话锁，会互相拒启动。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-03.svg" width="100%" alt="章节 03：怎么用">
</p>

- 打开 `mooc.ctt.cn` 任意页面，右下角出现悬浮面板。
- 面板会先看当前地址：停在**课程/专题详情页**就只处理这一门，否则拉「我的任务」列表按课推进。
- 点 <kbd>开始本课程</kbd> 或 <kbd>开始全部任务</kbd> 开始，随时点 <kbd>停止</kbd>。停止是等当前这一轮报完再退，不会留下半条日志。
- 全部处理完会在 2 秒后自动刷新页面，让面板落到新值上。

token 不用填，账号密码也不用填。脚本只借用**你已经在网页上登录好的那次会话**：
先读 `localStorage.token`，读不到就挂钩页面自己的 `XMLHttpRequest` / `fetch`，
从页面发出的请求里截 `Authorization`。**`localStorage` 里有现成令牌时启动就能直接读到，不必等页面发请求**；
读不到才需要页面先正常发一次请求来截获——所以第一次点开始前，先随手点开一个课程页，别停在登录页。

脚本不收集、不保存、也不代你登录。日志里出现「登录态可用（已能获取学习任务）」才算可用登录态；
仅捕获到令牌时会提示「已捕获令牌（登录态待验证）」。登录态失效时它会直接停下报错，
在页面里重新登录一次、刷新，再点开始即可。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-04.svg" width="100%" alt="章节 04：面板与菜单">
</p>

面板可拖拽、可折叠，位置和折叠状态记忆在本机。配色不是写死的，而是每 2 秒采样宿主页面：强调色优先取导航栏，导航栏无色时取平台主按钮/链接的品牌色（实测采到 `#007556` 深绿），都没有才用脚本自带色；页面底色是浅色中性色时，面板底、顶栏、日志区和边框都会跟着对齐平台；字体直接用平台字体栈。暖纸底与 12px 圆角是脚本自己的兜底身份。

- **进度区**（按钮上方）：课程名、`小节 1/4，课程 2/3`、当前小节。
- **按钮**：既是操作入口也是进度条，未完成部分压暗，已完成部分从左往右填充，文字给出状态与百分比：
  `开始本课程` / `开始全部任务` → `学习中 45%`（悬停或键盘聚焦显示 `停止 45%`）→ `继续学习 45%` → `已完成`。
  触屏无 hover 时运行态直接显示停止；停止中固定显示 `正在停止…`。
  副行是 `第 3 轮，已记录 9 分钟 / 共 40 分钟，约 6 分钟，一首歌`：轮次、已上报与总时长，以及按实测速率外推的剩余时间与体感参照。
- **日志区**（按钮下方）：滚动保留最近 60 行，时间戳压暗，课程分隔行加粗。

标题栏右侧仍显示状态与百分比（如 `学习中 45%`）。未登录时按钮显示 `去登录`，点击进入登录页，不会空等。

真实账号实测的三个阶段如下。截图只保留面板，已裁掉页面背景带入的头像/导航残影，不含账号、姓名、令牌或密码。

**① 待机：登录态可用**

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-24-fast-ready.png" width="360" alt="快刷面板待机态：橙色按钮显示开始全部任务，日志显示登录态可用">
</p>

**② 学习中：进度条与实时日志**

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-25-fast-running.png" width="360" alt="快刷面板运行中：按钮显示学习中 41%，进度区显示课程小节与第 15 轮，日志显示逐轮已入账">
</p>

**③ 完成：复位等待下一门**

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/shots/live-26-fast-done.png" width="360" alt="快刷课程完成后面板复位：按钮显示开始本课程，日志只保留登录态可用">
</p>

| 油猴菜单项 | 作用 |
| :-- | :-- |
| 显示/隐藏面板 | 面板被点没了、或者想临时收起来 |
| 设置单档秒数(≥30) | 每轮上报的秒数，默认 `600`，低于 30 直接拒收 |

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-05.svg" width="100%" alt="章节 05：参数与硬上限">
</p>

| 项目 | 值 | 说明 |
| :-- | :-- | :-- |
| 单档秒数 | 默认 600s，可调 ≥30 | 菜单里改，即 `createTime` 的回填基准 |
| `createTime` 回填 | 单档秒数 + 60~300s 随机 | 让日志年龄始终大于本轮上报时长 |
| 单轮实际上报 | ≤90s | 平台硬上限，实测 ≥120s 会被**静默丢弃**（HTTP 200 但不入账） |
| 轮间等待 | 0.6~1.6s | 快就快在这里 |
| 课与课间隔 | 1.5~3s 随机 | |
| 每轮提交后 | 刷新一次课程进度 | 尽量让服务端读数一致 |

所以「600s/轮」指的是回填档位，不是单轮提交时长。别把单档秒数当成一次能提交的上限去调大，
90s 那道墙在服务端。

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-06.svg" width="100%" alt="章节 06：能刷 / 会跳过">
</p>

- **能刷**：`mp4`(6)、`mp3`(5)、`pdf`(1)、`epub`(7)、外链(3)、图片(2)、关联课程(10，递归两层，子课刷完再结算父记录)
- **跳过**：考试(9)、问卷(12)、评估(13) —— 需要真实作答；`scorm`(4)、任务(8)、课件(15) —— 暂无上报协议
- 已完成的（`finishStatus ∈ {2,4}`）直接略过，不重复提交

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-07.svg" width="100%" alt="章节 07：常见问题">
</p>

<details>
<summary>面板一直不出现</summary>

多半是当前页面不是 `mooc.ctt.cn`，或者停在 `#/login`、`#/register` 这类登录页——登录页不挂面板。
另外确认扩展里那个「允许运行用户脚本」已经打开。

</details>

<details>
<summary>日志停在「等待令牌」</summary>

页面还没自己发过带 `Bearer` 的请求。手动点开任意课程/我的任务页，让页面正常请求一次，
脚本截到令牌就会自己继续。等够久会超时退出，重新点开始即可。

</details>

<details>
<summary>日志显示「已捕获令牌（登录态待验证）」，之后没有下文</summary>

捕获到令牌不等于登录态可用。脚本会拿它实际拉一次学习任务来验证：
验证通过会提示「登录态可用（已能获取学习任务）」；失败则提示「登录态不可用（获取学习任务失败）」——
在页面里重新登录一次、刷新，再点开始。

</details>

<details>
<summary>报 401 或 errorCode 90901 / 90902</summary>

登录态失效（`401` 或 `errorCode` 为 `90901` / `90902`）。脚本会先回读 `localStorage`
看有没有新令牌，有就重试一次；没有就停下。**在页面里重新登录、刷新，再点开始**——
它本来就不碰账号密码，不负责替你登。

</details>

<details>
<summary>提示「服务端学时未入账」</summary>

如果剩余时长归零或长期不动，而 `chapter-progress` 的 `studyTotalTime` 连续 3 次核验都不增长，脚本会停止并提示「服务端学时未入账」。
**最常见的原因是当天 24 小时学时配额已用完**——平台按日累计学时，到顶后继续上报会被静默拦截（HTTP 200 但不入账）。
第二天配额刷新后再试即可；如果次日仍然如此，可能是平台风控/在场验证没有放行。
只有平台明确返回配额提示（`errorCode 40999` 或配额文案）时，才会标记为「配额已满」。

</details>

<details>
<summary>报了，但课程进度没动</summary>

两种可能：一是单轮提交超过 90s 被静默丢弃；二是平台开了 `enableUnique=1` 多端检测，
同一账号还有别处在学。先确认没在手机、别的浏览器上同时挂。

</details>

<details>
<summary>之前视频显示「复习」，但上级专题不显示「已完成」？</summary>

已修复（本轮版本起）。原因：平台只有在收到 `flush=true` 的终报后才把小节置为已完成，旧版每轮都是 `flush=false`，
学时虽报满但平台不结算，需要手动把视频播放到末尾触发播放器的终报。现在脚本在学时报满的最后一轮自动带 `flush=true`，
与播放器行为一致，报满即完成，专题随后自动结算。

如果仍在使用旧版本，遇到该问题先升级脚本。

</details>

<details>
<summary>「专卖学习」类班级任务（培训班）能处理吗？</summary>

已支持（本轮版本起）。这类任务（businessType 5）同时包含线上直播和在线课程，旧版会把它静默过滤掉，
需要手动点进「在线课程」才能跑。现在脚本会把班级任务自动展开为在线课程列表逐门处理；
直播/活动需要按时真实参加，脚本不代处理并会在日志中说明数量。

</details>

<details>
<summary>提示「另一个标签页的学习脚本正在运行」</summary>

两个脚本共用一把会话锁：同页互斥，跨标签页 45 秒内防多开。关掉多余的标签页，
或者等 45 秒锁过期再点开始。

</details>

<p>
  <img src="https://raw.githubusercontent.com/moocctt/tobacco-mooc-study/main/assets/readme/docs-fast-sec-08.svg" width="100%" alt="章节 08：风险提示">
</p>

- 自动化脚本存在账号风控风险，学时也可能被平台撤销，**后果自负**。
- 快刷与平台真实记录存在时间差，属于灰色地带；被平台认定为异常学习行为的后果由你自己承担。
- 平台规则随时可能收紧。这套方案依赖 `createTime` 由客户端提供，一旦改成服务端时钟就整体失效。
- 仅供个人账号的学习进度管理与协议研究，**不得用于代刷、售卖或商业用途**。
- 本脚本为非官方工具，与平台方无任何关系，不提供任何形式的担保。
