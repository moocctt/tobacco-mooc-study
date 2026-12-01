#!/usr/bin/env node
// 烟草网络学院「账密换凭证」测试工具：模拟 APP 渠道登录（login-by-user，无需验证码），
// 用账密换 access_token，供油猴脚本的本地/浏览器测试注入登录态，绕过网页端的动态口令二次验证。
//
// 协议要点（逆向自 APP 前端拦截器，协议见 tui 分支 mooc_api_login.py）：
//   POST https://mooc.ctt.cn/oauth/api/v1/app-login
//   x-www-form-urlencoded，每个字段值单独 AES-128-ECB/PKCS7 -> Base64
//   key = "d8cg8gVakEq9Agup"（APP 内硬编码），空字符串原样不加密
//   响应: {access_token, token_type:"Bearer", expires_in, userid, loginToken}
//
// 用法：
//   node scripts/mooc-login.mjs <账号> <密码>            # 登录并打印 token JSON
//   MOOC_USER=… MOOC_PWD=… node scripts/mooc-login.mjs   # 从环境变量读账密
//   … --out <file>                                        # token 另存文件（勿提交）
//   … --inject                                            # 写入 agent-browser 会话的 localStorage 并回到首页
//
// 安全约定：账密不落盘；token 只打印到 stdout 或写入 --out 指定路径；.gitignore 已排除测试产物。

import { createCipheriv, createDecipheriv } from "node:crypto";
import { writeFileSync } from "node:fs";
import { execFileSync } from "node:child_process";
import { pathToFileURL } from "node:url";

export const AES_KEY = Buffer.from("d8cg8gVakEq9Agup", "utf8");
export const LOGIN_URL = "https://mooc.ctt.cn/oauth/api/v1/app-login";

export function encryptField(value) {
  if (value === null || value === undefined) return value;
  if (value === "") return "";
  const plain = Buffer.from(String(value), "utf8");
  const cipher = createCipheriv("aes-128-ecb", AES_KEY, null);
  return Buffer.concat([cipher.update(plain), cipher.final()]).toString("base64");
}

export function decryptField(b64) {
  const decipher = createDecipheriv("aes-128-ecb", AES_KEY, null);
  return Buffer.concat([decipher.update(Buffer.from(b64, "base64")), decipher.final()]).toString("utf8");
}

export function buildLoginBody({ username, password, company = "全行业", terminal = "Google Inc.", system = "Linux armv8l" } = {}) {
  return {
    username: encryptField(username),
    pword: encryptField(password),
    company_name: encryptField(company),
    login_method: encryptField("login-by-user"),
    client_id: encryptField(999),
    displayDynamic: encryptField(true),
    terminal: encryptField(terminal),
    system: encryptField(system),
    captcha: "",
  };
}

export async function login({ username, password, fetchImpl = fetch } = {}) {
  const body = buildLoginBody({ username, password });
  const res = await fetchImpl(LOGIN_URL, {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
      Accept: "application/json;charset=UTF-8",
      "X-Requested-With": "XMLHttpRequest",
      "User-Agent": "Mozilla/5.0 (Linux; Android 15; BSN-AN00) Mobile",
      Origin: "https://mooc.ctt.cn",
      Referer: "https://mooc.ctt.cn/oauth/",
    },
    body: new URLSearchParams(body).toString(),
  });
  const text = await res.text();
  let data;
  try {
    data = JSON.parse(text);
  } catch {
    throw new Error(`非 JSON 响应 HTTP ${res.status}: ${text.slice(0, 200)}`);
  }
  if (!data || typeof data !== "object" || !data.access_token) {
    throw new Error(`登录失败 HTTP ${res.status}: ${JSON.stringify(data)}`);
  }
  return data;
}

export function injectionJs(token) {
  // 油猴脚本与平台页面都从 localStorage.token 读 {token_type, access_token}
  return `localStorage.setItem('token', ${JSON.stringify(JSON.stringify(token))}); location.href = 'https://mooc.ctt.cn/#/home'; location.reload();`;
}

export function injectIntoBrowser(token, { run = (cmd, args) => execFileSync(cmd, args, { encoding: "utf8" }) } = {}) {
  return run("npx", ["-y", "agent-browser", "eval", injectionJs(token)]);
}

async function main(argv) {
  const args = argv.slice(2);
  const flags = args.filter((a) => a.startsWith("--"));
  const rest = args.filter((a) => !a.startsWith("--"));
  const username = rest[0] || process.env.MOOC_USER;
  const password = rest[1] || process.env.MOOC_PWD;
  if (!username || !password) {
    console.error("用法: node scripts/mooc-login.mjs <账号> <密码> [--out <file>] [--inject]");
    console.error("      或设环境变量 MOOC_USER / MOOC_PWD");
    process.exit(2);
  }
  const token = await login({ username, password });
  const outFlag = flags.indexOf("--out");
  if (outFlag !== -1 && flags[outFlag + 1]) {
    writeFileSync(flags[outFlag + 1], JSON.stringify(token, null, 2));
    console.error(`[OK] token 已写入 ${flags[outFlag + 1]}`);
  }
  if (flags.includes("--inject")) {
    const out = injectIntoBrowser(token);
    console.error(`[OK] 已注入浏览器${out ? "" : ""}`);
  }
  console.log(JSON.stringify(token, null, 2));
}

if (process.argv[1] && import.meta.url === pathToFileURL(process.argv[1]).href) {
  main(process.argv).catch((e) => {
    console.error(`[FAIL] ${e.message}`);
    process.exit(1);
  });
}
