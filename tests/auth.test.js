// 鉴权路径回归：只用页面登录态，不再有账密重登
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node auth.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const a = src.indexOf("  // src/token.js");
const b = src.indexOf("  // src/engine.js");
if (a < 0 || b < 0) throw new Error("markers not found");
const block = src.slice(a, b);

function makeMod(win = {}) {
  const g = { get: () => undefined, set: () => {}, del: () => {} };
  const doc = {
    cookie: "",
    dispatchEvent: () => {},
    createEvent: () => ({ initCustomEvent: () => {} }),
    head: { appendChild: () => {} },
    querySelector: () => null,
  };
  const body = `"use strict";\nreturn (() => {\n${block}\nreturn { createTokenHunter, createApi, API, ORIGIN };\n})();`;
  const fn = new Function("gm", "myFetch", "window", "document", "localStorage", "XMLHttpRequest", body);
  return fn(g, win.fetch, win, doc, win.localStorage || { getItem: () => null }, function () {});
}

function storageWith(token) {
  return {
    getItem: (k) => (k === "token" && token ? JSON.stringify(token) : null),
  };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  // A: 令牌过期 + localStorage 无新令牌 -> auth 错误；且全程没有请求登录接口
  const urlsA = [];
  const hunterA = makeMod().createTokenHunter({ log: () => {}, storage: storageWith(null) });
  hunterA.setToken("Bearer__stale");
  const fetchA = async (u) => {
    urlsA.push(String(u));
    return { status: 401, text: async () => "{}" };
  };
  const apiA = makeMod({ fetch: fetchA }).createApi({ hunter: hunterA, fetchImpl: fetchA, log: () => {} });
  let errA = null;
  try {
    await apiA.req("GET", "/api/v1/x");
  } catch (e) {
    errA = e;
  }
  check("A 401 无新令牌抛错", errA && /登录已过期/.test(errA.message), errA && errA.message);
  check("A 错误带 auth 标记", errA && errA.auth === true);
  check(
    "A 没有请求 app-login",
    !urlsA.some((u) => /app-login/.test(u)),
    urlsA.join(" | "),
  );

  // B: 401 后 localStorage 有新令牌 -> 重试一次成功，共 2 次请求，URL 一致
  const urlsB = [];
  const hunterB = makeMod().createTokenHunter({
    log: () => {},
    storage: storageWith({ token_type: "Bearer", access_token: "fresh" }),
  });
  hunterB.setToken("Bearer__stale");
  const fetchB = async (u) => {
    urlsB.push(String(u));
    if (urlsB.length === 1) return { status: 401, text: async () => "{}" };
    return { status: 200, text: async () => JSON.stringify({ ok: 1 }) };
  };
  const apiB = makeMod({ fetch: fetchB }).createApi({ hunter: hunterB, fetchImpl: fetchB, log: () => {} });
  const rB = await apiB.req("GET", "/api/v1/x");
  check("B 回读新令牌后重试成功", rB && rB[0] === 200 && rB[1] && rB[1].ok === 1, JSON.stringify(rB));
  check("B 共请求 2 次", urlsB.length === 2, String(urlsB.length));
  check(
    "B 重试的是同一个 URL，没有跑登录接口",
    urlsB.length === 2 && urlsB[0] === urlsB[1] && !urlsB.some((u) => /app-login/.test(u)),
    urlsB.join(" | "),
  );

  // C: 业务码 90901 -> 同一条 auth 分支
  const hunterC = makeMod().createTokenHunter({ log: () => {}, storage: storageWith(null) });
  hunterC.setToken("Bearer__stale");
  const fetchC = async () => ({ status: 200, text: async () => JSON.stringify({ errorCode: 90901 }) });
  const apiC = makeMod({ fetch: fetchC }).createApi({ hunter: hunterC, fetchImpl: fetchC, log: () => {} });
  let errC = null;
  try {
    await apiC.req("GET", "/api/v1/x");
  } catch (e) {
    errC = e;
  }
  check("C 90901 抛 auth 错误", errC && errC.auth === true && /登录已过期/.test(errC.message));

  // D: 换新令牌后重试，第二次仍鉴权失败 -> 只重试一次就抛，绝不无限循环
  let callsD = 0;
  const hunterD = makeMod().createTokenHunter({
    log: () => {},
    storage: storageWith({ token_type: "Bearer", access_token: "fresh" }),
  });
  hunterD.setToken("Bearer__stale");
  const fetchD = async () => {
    callsD++;
    return { status: 401, text: async () => "{}" };
  };
  const apiD = makeMod({ fetch: fetchD }).createApi({ hunter: hunterD, fetchImpl: fetchD, log: () => {} });
  let errD = null;
  try {
    await apiD.req("GET", "/api/v1/x");
  } catch (e) {
    errD = e;
  }
  check("D 两次都失败后抛错", errD && errD.auth === true);
  check("D 恰好请求 2 次", callsD === 2, String(callsD));

  // D2: 换令牌后第二次仍报 90901 -> 文案必须是 errorCode，不能谎报 HTTP 200
  let callsD2 = 0;
  const hunterD2 = makeMod().createTokenHunter({
    log: () => {},
    storage: storageWith({ token_type: "Bearer", access_token: "fresh" }),
  });
  hunterD2.setToken("Bearer__stale");
  const fetchD2 = async () => {
    callsD2++;
    return { status: 200, text: async () => JSON.stringify({ errorCode: 90901 }) };
  };
  const apiD2 = makeMod({ fetch: fetchD2 }).createApi({ hunter: hunterD2, fetchImpl: fetchD2, log: () => {} });
  let errD2 = null;
  try {
    await apiD2.req("GET", "/api/v1/x");
  } catch (e) {
    errD2 = e;
  }
  check("D2 二次 90901 文案带 errorCode", errD2 && /errorCode 90901/.test(errD2.message), errD2 && errD2.message);
  check("D2 二次 90901 不谎报 HTTP 200", errD2 && !/HTTP 200/.test(errD2.message), errD2 && errD2.message);

  // E: 500 不是鉴权错误 -> 原样返回，不能被吞也不能改判
  const hunterE = makeMod().createTokenHunter({ log: () => {}, storage: storageWith(null) });
  hunterE.setToken("Bearer__stale");
  const fetchE = async () => ({ status: 500, text: async () => JSON.stringify({ errorCode: 123 }) });
  const apiE = makeMod({ fetch: fetchE }).createApi({ hunter: hunterE, fetchImpl: fetchE, log: () => {} });
  let errE = null;
  let rE = null;
  try {
    rE = await apiE.req("GET", "/api/v1/x");
  } catch (e) {
    errE = e;
  }
  check(
    "E 500 原样返回且不带 auth 标记",
    !errE && rE && rE[0] === 500 && !(errE && errE.auth),
    errE ? errE.message : JSON.stringify(rE),
  );

  // F: waitToken 超时也要带 auth 标记（入口靠它区分「未登录」和「网络错」）
  const hunterF = makeMod().createTokenHunter({ log: () => {}, storage: storageWith(null) });
  let errF = null;
  try {
    await hunterF.waitToken(20);
  } catch (e) {
    errF = e;
  }
  check("F waitToken 超时抛 auth 错误", errF && errF.auth === true && /未捕获到令牌/.test(errF.message));

  // G: 主路径——挂钩 XHR/fetch 从页面请求里截 Authorization，并归一化成平台要的 Bearer__ 形式
  const hunterG = makeMod().createTokenHunter({ log: () => {}, storage: storageWith(null) });
  let recorded = null;
  function FakeXHR() {}
  FakeXHR.prototype.setRequestHeader = function (k, v) {
    recorded = [k, v];
  };
  const fakeWin = {
    XMLHttpRequest: FakeXHR,
    fetch: () => Promise.resolve({ ok: true }),
  };
  hunterG.installHooks({ win: fakeWin, XMLHttpRequest: FakeXHR, fetch: fakeWin.fetch });
  // 平台真实形态：双下划线前缀（单空格会 401，见 README「Bearer__ 双下划线」）
  new FakeXHR().setRequestHeader("authorization", "Bearer__from-xhr");
  check("G XHR 钩子截到平台真实 Bearer__ 令牌", hunterG.getToken() === "Bearer__from-xhr", String(hunterG.getToken()));
  // 页面若发标准单空格形式，也接受，但重发时必须是双下划线
  new FakeXHR().setRequestHeader("authorization", "Bearer from-xhr-space");
  check("G 单空格 Bearer 归一化为 Bearer__", hunterG.getToken() === "Bearer__from-xhr-space", String(hunterG.getToken()));
  await fakeWin.fetch("/x", { headers: { Authorization: "Bearer__from-fetch" } });
  check("G fetch 钩子截到令牌", hunterG.getToken() === "Bearer__from-fetch", String(hunterG.getToken()));
  check("G 原始 setRequestHeader 仍被调用", recorded && recorded[0] === "authorization");

  // H: 页面钩子里截到的新令牌不能被 localStorage 里的旧令牌降级；也不会拿旧令牌去重试
  const hunterH = makeMod().createTokenHunter({
    log: () => {},
    storage: storageWith({ token_type: "Bearer", access_token: "old-storage" }),
  });
  function HookXHR() {}
  HookXHR.prototype.setRequestHeader = function () {};
  hunterH.installHooks({
    win: { XMLHttpRequest: HookXHR, fetch: () => Promise.resolve({ ok: true }) },
    XMLHttpRequest: HookXHR,
    fetch: () => Promise.resolve({ ok: true }),
  });
  new HookXHR().setRequestHeader("authorization", "Bearer hook-fresh");
  let callsH = 0;
  const fetchH = async () => {
    callsH++;
    return { status: 401, text: async () => "{}" };
  };
  const apiH = makeMod({ fetch: fetchH }).createApi({ hunter: hunterH, fetchImpl: fetchH, log: () => {} });
  let errH = null;
  try {
    await apiH.req("GET", "/api/v1/x");
  } catch (e) {
    errH = e;
  }
  check("H 钩子新令牌不被 localStorage 降级", hunterH.getToken() === "Bearer__hook-fresh", String(hunterH.getToken()));
  check("H 钩子令牌鉴权失败只请求一次就抛 auth", callsH === 1 && errH && errH.auth === true, JSON.stringify({ callsH, err: errH && errH.message }));

  // I: localStorage 里的占位 access_token 不能让面板误以为已登录
  for (const placeholder of ["null", "undefined", "NaN", "placeholder", "Bearer"]) {
    const logsI = [];
    const hunterI = makeMod().createTokenHunter({
      log: (m) => logsI.push(m),
      storage: storageWith({ token_type: "Bearer", access_token: placeholder }),
    });
    const gotI = hunterI.tokenFromStorage();
    check(
      `I 占位 access_token=${placeholder} 不被当成登录态`,
      gotI === false && !hunterI.getToken() && !logsI.some((m) => /已读取登录状态/.test(m)),
      JSON.stringify({ gotI, token: hunterI.getToken(), logs: logsI }),
    );
  }

  // J: 页面初始请求里的占位 Authorization 头也不能被当成真实令牌
  const logsJ = [];
  const hunterJ = makeMod().createTokenHunter({ log: (m) => logsJ.push(m), storage: storageWith(null) });
  function PlaceholderXHR() {}
  PlaceholderXHR.prototype.setRequestHeader = function () {};
  hunterJ.installHooks({
    win: { XMLHttpRequest: PlaceholderXHR, fetch: () => Promise.resolve({ ok: true }) },
    XMLHttpRequest: PlaceholderXHR,
    fetch: () => Promise.resolve({ ok: true }),
  });
  for (const header of ["Bearer", "Bearer ", "Bearer null", "Bearer undefined", "Bearer NaN", "Bearer placeholder", "Bearer__", "Bearer__null", "Bearer__placeholder"]) {
    new PlaceholderXHR().setRequestHeader("authorization", header);
  }
  check(
    "J 占位 Authorization 头不被当成登录态",
    !hunterJ.getToken() && !logsJ.some((m) => /已读取登录状态/.test(m)),
    JSON.stringify({ token: hunterJ.getToken(), logs: logsJ }),
  );

  // K: 校验失败后能清掉旧登录态，后续真实令牌仍可正常写入
  const logsK = [];
  const hunterK = makeMod().createTokenHunter({
    log: (m) => logsK.push(m),
    storage: storageWith({ token_type: "Bearer", access_token: "real-token" }),
  });
  hunterK.setToken("Bearer__stale");
  hunterK.clearToken("占位登录态不可用");
  check("K clearToken 清空登录态", !hunterK.getToken(), String(hunterK.getToken()));
  check("K clearToken 写出原因", logsK.some((m) => /占位登录态不可用/.test(m)), JSON.stringify(logsK));
  check("K 清空后仍可读取真实令牌", hunterK.tokenFromStorage() === true && hunterK.getToken() === "Bearer__real-token", String(hunterK.getToken()));

  let pass = 0;
  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"}  ${name}${extra && !ok ? "  → " + extra : ""}`);
    if (ok) pass++;
  }
  console.log(`${pass}/${results.length} passed  ${path.basename(file)}`);
  process.exit(pass === results.length ? 0 : 1);
})().catch((e) => {
  console.error("THROW", e && e.message);
  process.exit(1);
});
