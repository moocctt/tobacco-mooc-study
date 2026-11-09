#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""诊断：直连打开 mooc 登录页，打印真实 DOM 结构，用于修正选择器。"""
import sys, base64
from playwright.sync_api import sync_playwright

OAUTH_PARAM = base64.b64encode(
    b"response_type=token&client_id=999&redirect_uri=https://mooc.ctt.cn"
    b"&state=/home&lang=cn&cancelRememberState=0"
).decode()
URL = "https://mooc.ctt.cn/oauth/#login/" + OAUTH_PARAM


def dump(pg, label):
    info = pg.evaluate(
        """() => {
          const r = {};
          r.url = location.href;
          r.title = document.title;
          r.bodyLen = document.body ? document.body.innerText.length : 0;
          r.snippet = (document.body ? document.body.innerText : '').slice(0, 500);
          r.hasD13 = !!document.querySelector('#D13step-2');
          r.hasMainApp = !!document.querySelector('div[data-region="mainApp"]');
          r.hasWechat = !!document.querySelector('div[data-current="login/wechat-login:main"]');
          r.hasScanMe = !!document.querySelector('img[alt="Scan me!"]');
          r.stepItems = [...document.querySelectorAll('.step-item')].map(e => ({cls: e.className, txt: (e.innerText||'').trim().slice(0,20), id: e.id}));
          r.titleB = [...document.querySelectorAll('.login-titleB')].map(e => (e.innerText||'').trim());
          r.imgs = [...document.querySelectorAll('img')].map(e => ({alt: e.alt, w: e.naturalWidth, src: (e.src||'').slice(0, 50)}));
          r.buttons = [...document.querySelectorAll('button, a, [role=tab], .tab, .login-titleB')].map(e => ({tag:e.tagName, cls:e.className.toString().slice(0,40), txt:(e.innerText||'').trim().slice(0,20)}));
          return r;
        }"""
    )
    print(f"\n===== {label} =====")
    print("URL:", info["url"])
    print("TITLE:", info["title"])
    print("bodyLen:", info["bodyLen"])
    print("hasD13:", info["hasD13"], " hasMainApp:", info["hasMainApp"],
          " hasWechat:", info["hasWechat"], " hasScanMe:", info["hasScanMe"])
    print("stepItems:", info["stepItems"])
    print("titleB:", info["titleB"])
    print("imgs:", info["imgs"][:8])
    print("buttons/tabs:", info["buttons"][:15])
    print("SNIPPET:", repr(info["snippet"]))


with sync_playwright() as p:
    b = p.chromium.launch(headless=True, args=["--no-proxy-server"])
    pg = b.new_page()
    errs = []
    pg.on("console", lambda m: errs.append(m.type + ":" + m.text))
    pg.on("pageerror", lambda e: errs.append("PAGEERR:" + str(e)))
    try:
        pg.goto(URL, wait_until="networkidle", timeout=30000)
    except Exception as e:
        print("goto error:", e)
    pg.wait_for_timeout(2500)
    dump(pg, "初始加载(2.5s后)")
    # 尝试点击 #D13step-2
    try:
        pg.click("#D13step-2", timeout=4000)
        pg.wait_for_timeout(1500)
        dump(pg, "点击#D13step-2后")
    except Exception as e:
        print("点击#D13step-2失败:", e)
        # 尝试点击任何含'微信'的文本元素
        try:
            pg.click("text=微信", timeout=4000)
            pg.wait_for_timeout(1500)
            dump(pg, "点击'微信'文本后")
        except Exception as e2:
            print("点击'微信'文本也失败:", e2)
    print("\nconsole/page errors:", errs[:15])
    b.close()
