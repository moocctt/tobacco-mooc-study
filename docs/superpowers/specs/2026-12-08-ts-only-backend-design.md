# TS-only 后端与 100% 覆盖设计

日期：2026-12-08

## 目标

把 tui 分支从“TS UI + Python 行为桥接”改成**运行时完全 TypeScript**：`src/` 不再调用 `python3`，不再依赖 `scripts/ts_bridge.py`。所有登录、HTTP、学时、任务、课程、学习引擎、二维码、账本都由 TS 实现。

Node 内置覆盖率必须达到 line/branch/function 三项 100%，并成为 `npm run test:coverage` 的明确门槛。

## 非目标

- 不删除 Python 源码；它们保留为行为参考和回滚材料，但不是运行时依赖。
- 不新增业务功能；行为对齐 `docs/features.md` 与 Python 源码。
- 不做 native binary 发布门槛；`scriptc` 构建仍是可选。

## 架构

```
src/
  backend/
    types.ts       领域类型和 gateway 接口
    crypto.ts      AES-128-ECB/PKCS7，逐字段加密
    http.ts        Bearer__ 请求头、401 重登、错误分类
    auth.ts        app-login、token 缓存、账号解析与写入
    parse.ts       外部 JSON 解析
    hours.ts       detail-hour-member + 今日账本
    tasks.ts       human/task + personCourse-list + allViewItems
    sections.ts    register + chapter-progress + info 回退
    learning.ts    runCourse/runTodo/runHours、配额熔断、dry-run
    logs.ts        person-courselog + subject-log
    qr.ts          deriveQRCode/loginCheck/create/checkUUIDStatus/weChat-auth + ASCII
    result.ts      RESULT 行
    index.ts       createStudyGateway，纯 TS 实现
```

所有外部 IO 通过依赖注入：`fetchImpl`、`fs`、`now`、`env`、`random`。生产默认使用 Node 原生实现；测试注入 fake，保证 100% 覆盖不靠真实网络。

## 关键契约

- 认证头固定 `Authorization: Bearer__<token>`。
- app-login 九字段逐字段 AES-128-ECB/PKCS7+Base64；空 `captcha` 原样传空。
- token 缓存按账号隔离，有效期 30 天；401/90901/90902 触发一次重登。
- 完成态：finishStatus 2/4 或 status 3 为完成；expired 独立。
- 学习上报：单轮最多 90 秒；`createTime` 用回填偏移；最后一轮 `flush=true`；dry-run 不 POST。
- 配额：remainingTime 连续两轮不降视为 24 学时到顶。
- 今日额度：北京时间跨日归零，`min(cap-used, need-got)`。
- QR：APP 与微信双通道；ASCII 由 `pngjs` 解码 PNG 生成；可反色、切通道、失败可诊断。

## 测试门槛

- `npm test`: 全部测试通过。
- `npm run test:coverage`: `node --test --experimental-test-coverage tests/*.test.ts`，line/branch/function 全部 100%。
- 不通过覆盖率门槛不得宣称完成。

## 取舍

- 使用 `pngjs` 而不是自写 PNG 解码：减少无业务价值的分支，利于 100% 覆盖。
- Python 文件保留但不在 `src/` 引用：回滚和对照成本最低。
- 先保证 TS 实现与测试完备，再做 native build。
