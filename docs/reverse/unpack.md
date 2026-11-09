# APK 解包与源码定位（脱敏版）

目标平台：某 SaaS MOOC（下文以 `<HOST>` 指代其域名）。
客户端为 **Cordova H5 混合应用**，业务逻辑几乎全部在前端 JS 里，Java 层只是壳。

## 1. 拿到安装包

应用商店下载或从已安装设备提取：

```bash
# 设备上已安装时
adb shell pm path <package>          # 得到 base.apk 路径
adb pull <base.apk路径> app.apk
```

## 2. 解包 APK（拿到 assets/www）

APK 本质是 zip，前端资源在 `assets/www/`，未做加密壳：

```bash
unzip app.apk -d apk-extracted
# 业务代码全部在 apk-extracted/assets/www/
```

`assets/www/` 结构：

```text
www/
├── index.html
├── js/
│   ├── app.<hash>.js        # 主包: 请求拦截器、AES 加密、API 常量表、全局路由
│   ├── module-study.<hash>.js   # 学习模块: 课程学习、进度上报、心跳 WS
│   ├── module-profile.<hash>.js
│   └── ...                      # 其余业务模块, 按路由懒加载
├── css/
└── static/
```

> 注意：`app.js` 与各 `module-*.js` 是 webpack 打包后的压缩单行文件（各约 1MB）。
> 不要尝试美化整个文件，直接用 `python -c` 按关键字定位偏移量后切片阅读即可。

## 3. 反编译 Java 层（可选）

Java 层主要是 Cordova 插件与推送，业务价值低，但对确认「是否有 native 加固」有用：

```bash
jadx -d jadx-out app.apk
```

## 4. OAuth 登录页（独立入口）

App 与网页共用一套 OAuth 页面，登录逻辑单独打在一个非 webpack 的文件里：

```text
oauth-main.js    # 含 oauth 流程、登录页 DOM 操作, 可直接阅读
```

抓网页流量验证时，登录入口为：

```text
https://<HOST>/oauth/#login/<base64(oauth参数)>
# oauth 参数: response_type=token&client_id=999&redirect_uri=https://<HOST>&state=/home&lang=cn
```

## 5. 关键代码定位速查

| 想找什么 | 去哪个文件 | 关键字 |
|---|---|---|
| 请求拦截器 / emulateJSON | `app.<hash>.js` | `emulateJSON`、`interceptors` |
| AES 字段加密 | `app.<hash>.js` module 165 | `AES`、`ECB`、`encrypt` |
| API URL 常量表 | `app.<hash>.js` | `urlRoot`（值为 `api/v1/`）、各 action 名 |
| 学习进度上报 | `module-study.<hash>.js` | `video-progress`、`doc-progress`、`start-progress` |
| 心跳 WebSocket | `module-study.<hash>.js` | `ws/course`、`PING`、`PONG` |
| 小节类型枚举 | `module-study.<hash>.js` | `sectionTypes` |
| 学习时长阈值规则 | 服务端接口 | `system/rule-config/key` |

## 6. 定位技巧

压缩单行文件无法 grep 出上下文，用偏移量切片：

```python
import re
s = open('module-study.<hash>.js', encoding='utf-8', errors='ignore').read()
for m in re.finditer('video-progress', s):
    print(m.start())                       # 先拿偏移
print(s[158000:164500])                    # 再切片看上下文
```

抓不到的接口（如 WebSocket）直接看运行时：DevTools → Network → WS，
或对着源码里的 URL 常量表逐个用 `requests` 试请求。
