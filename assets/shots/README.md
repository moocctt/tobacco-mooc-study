# TUI 截图索引

这些截图由测试夹具生成，不是真实账号数据。固定终端尺寸、固定 `viewModel` 状态，通过 `npm run test:shots` 可重新生成。

```bash
npm run test:shots
```

## 启动与布局

| 场景 | 截图 |
| --- | --- |
| 手机 40×20 启动 | ![手机启动](tui/01-phone-startup.png) |
| 极窄 32×12 启动 | ![极窄启动](tui/02-small-startup.png) |
| 紧凑 70×24 启动 | ![紧凑启动](tui/03-compact-startup.png) |
| 宽屏 110×30 启动 | ![宽屏启动](tui/04-wide-startup.png) |
| 当前选中行下移 | ![选中下移](tui/27-selection-moved.png) |

## 主操作与菜单

| 场景 | 截图 |
| --- | --- |
| 数字菜单 | ![菜单](tui/05-menu.png) |
| DRY-RUN 开启 | ![DRY-RUN](tui/06-dry-run.png) |
| 必修筛选 | ![必修筛选](tui/07-filter-required.png) |
| 今日筛选 | ![今日筛选](tui/08-filter-today.png) |
| 筛选输入 | ![筛选输入](tui/08b-filter-input.png) |
| 排序 | ![排序](tui/09-sort.png) |
| 完成优先排序 | ![完成优先](tui/09b-sort-done.png) |
| 显示已完成 | ![显示已完成](tui/10-show-done.png) |
| 补学时输入 | ![补学时输入](tui/11-hours-input.png) |
| 今日额度 | ![今日额度](tui/21-today-quota.png) |
| 退出状态 | ![退出](tui/28-exit.png) |

## 账号

| 场景 | 截图 |
| --- | --- |
| 切换账号输入 | ![切换账号输入](tui/12-user-input.png) |
| 已切换账号 | ![已切换账号](tui/13-user-switched.png) |
| 添加账号用户名 | ![添加用户名](tui/14-add-user.png) |
| 添加账号密码 | ![添加密码](tui/15-add-password.png) |
| 添加账号成功 | ![添加成功](tui/16-add-success.png) |

## 扫码

| 场景 | 截图 |
| --- | --- |
| APP 二维码 | ![APP 二维码](tui/17-qr-app.png) |
| 微信二维码 | ![微信二维码](tui/18-qr-wechat.png) |
| 反色二维码 | ![反色二维码](tui/19-qr-invert.png) |
| 扫码取消 | ![扫码取消](tui/19b-qr-cancelled.png) |
| 二维码图片路径 | ![二维码路径](tui/19c-qr-image-path.png) |

## 学习与反馈

| 场景 | 截图 |
| --- | --- |
| 学习记录 | ![学习记录](tui/20-study-logs.png) |
| 完成全部确认 | ![完成全部确认](tui/22-study-all-confirm.png) |
| 完成全部成功 | ![完成全部成功](tui/22b-study-all-success.png) |
| 考试不可自动完成 | ![不可自动完成](tui/22c-non-runnable.png) |
| 学习成功 | ![学习成功](tui/23-study-success.png) |
| 小节列表 | ![小节列表](tui/24-sections.png) |
| 刷新失败 | ![刷新失败](tui/25-refresh-error.png) |
| 学习失败 | ![学习失败](tui/26-study-error.png) |
