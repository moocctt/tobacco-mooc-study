#!/usr/bin/env python3
"""优雅实现：烟草网络学院登录换票 + 浏览器注入

逆向结论（2026-12-09 真机验证）：
1. 换票接口 app-login 不需要短信验证码（短信验证码是网页端二次验证，不拦 App 接口）
   - POST https://mooc.ctt.cn/oauth/api/v1/app-login
   - 每个字段值单独 AES-128-ECB(PKCS7) -> Base64，key = d8cg8gVakEq9Agup
   - displayDynamic 不影响换票（false/true 都返回 access_token）
2. 登录态存储（关键，与早期 mooc-login.mjs 的 localStorage.token 不同）：
   - localStorage.save_cookie = "authorization=Bearer__<access_token>"
   - localStorage.user_logout_state = "false"
   - App 读 save_cookie.split("=")[1] 得到 authorization，据此判 isLogin
3. 单端登录：新 token 会把旧会话（真机 App）挤下线，接口返回 90902「账号已在另一台设备登陆」
4. 验证：human/task（学习任务）、human/member/getMemberInfo（个人中心）

用法：
  python3 mooc_inject.py <账号> <密码> [--out <file>] [--inject] [--verify]
  账号密码也可用环境变量 MOOC_USER / MOOC_PWD
"""
import base64
import json
import os
import subprocess
import sys

import requests
from Crypto.Cipher import AES

AES_KEY = b"d8cg8gVakEq9Agup"
LOGIN_URL = "https://mooc.ctt.cn/oauth/api/v1/app-login"
HOME_URL = "https://mooc.ctt.cn/#/home"
TASK_URL = "https://mooc.ctt.cn/api/v1/human/task"
MEMBER_URL = "https://mooc.ctt.cn/api/v1/human/member/getMemberInfo"


def encrypt_field(value) -> str:
    """AES-128-ECB(PKCS7) -> Base64"""
    v = str(value).encode("utf-8")
    pad_len = 16 - len(v) % 16
    v = v + bytes([pad_len]) * pad_len
    return base64.b64encode(AES.new(AES_KEY, AES.MODE_ECB).encrypt(v)).decode()


def login(username: str, password: str) -> dict:
    body = {
        "username": encrypt_field(username),
        "pword": encrypt_field(password),
        "company_name": encrypt_field("全行业"),
        "login_method": encrypt_field("login-by-user"),
        "client_id": encrypt_field(999),
        "displayDynamic": encrypt_field(False),
        "terminal": encrypt_field("Google Inc."),
        "system": encrypt_field("Linux armv8l"),
        "captcha": "",
    }
    headers = {
        "Content-Type": "application/x-www-form-urlencoded",
        "Accept": "application/json;charset=UTF-8",
        "X-Requested-With": "XMLHttpRequest",
        "User-Agent": "Mozilla/5.0 (Linux; Android 15; BSN-AN00) Mobile",
        "Origin": "https://mooc.ctt.cn",
        "Referer": "https://mooc.ctt.cn/oauth/",
    }
    resp = requests.post(LOGIN_URL, data=body, headers=headers, timeout=15)
    token = resp.json()
    if not token.get("access_token"):
        raise RuntimeError(f"换票失败: {json.dumps(token, ensure_ascii=False)}")
    return token


def inject_js(token: dict) -> str:
    at = token["access_token"]
    return (
        f"localStorage.setItem('save_cookie','authorization=Bearer__{at}');"
        "localStorage.setItem('user_logout_state','false');"
        f"location.href='{HOME_URL}';"
    )


def inject_browser(token: dict):
    subprocess.run(["agent-browser", "eval", inject_js(token)], check=True)
    subprocess.run(["agent-browser", "open", HOME_URL], check=True)


def verify(token: dict, member_id: str):
    hdr = {"Authorization": f"Bearer__{token['access_token']}", "Accept": "application/json;charset=UTF-8"}
    task = requests.get(f"{TASK_URL}?clientType=1&page=1&pageSize=1", headers=hdr, timeout=15).json()
    info = requests.get(f"{MEMBER_URL}?memberId={member_id}", headers=hdr, timeout=15).json()
    print(f"[验证] 学习任务数 = {task.get('recordCount')}")
    print(f"[验证] 个人中心 = {info.get('fullName')} | {info.get('organization', {}).get('name')} | {info.get('dutyName')}")


def main():
    args = sys.argv[1:]
    pos = [a for a in args if not a.startswith("--")]
    username = pos[0] if len(pos) > 0 else os.environ.get("MOOC_USER")
    password = pos[1] if len(pos) > 1 else os.environ.get("MOOC_PWD")
    if not username or not password:
        print("用法: python3 mooc_inject.py <账号> <密码> [--out <file>] [--inject] [--verify]")
        sys.exit(2)
    token = login(username, password)
    print(f"[换票] access_token 长度 {len(token['access_token'])}，有效期 {token.get('expires_in')}s")
    if "--out" in args:
        out = args[args.index("--out") + 1]
        with open(out, "w") as f:
            json.dump(token, f, ensure_ascii=False, indent=2)
        print(f"[OK] token 已写入 {out}")
    if "--inject" in args:
        inject_browser(token)
        print("[注入] save_cookie 已写入浏览器，跳转 #/home")
    if "--verify" in args:
        verify(token, token.get("userid", ""))
    print(json.dumps({k: token.get(k) for k in ("access_token", "userid", "expires_in")}, ensure_ascii=False))


if __name__ == "__main__":
    main()
