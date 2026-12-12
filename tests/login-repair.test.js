// Bug1 回归：页面登录态与令牌同步/清理（verifyStoredLogin 自愈）
// 背景：web SPA 只在 boot 时读 localStorage.token 建立页面登录态，登出流程从不清理它；
// 失效残留会让页面显示未登录而面板却提示已验证。修复 = 验证成功后同步令牌到页面 + 刷新；
// 验证失败时清理页面残留的同一枚死令牌。
const fs = require("fs");

const file = process.argv[2];
if (!file) throw new Error("usage: node login-repair.test.js <userscript>");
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

// 带真实行为的 localStorage mock（getItem/setItem/removeItem）
function makeStorage(initial) {
  const map = new Map(Object.entries(initial || {}));
  return {
    getItem: (k) => (map.has(k) ? map.get(k) : null),
    setItem: (k, v) => map.set(k, String(v)),
    removeItem: (k) => map.delete(k),
    _map: map,
  };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  // R1: 页面残留旧令牌 + hunter 持有新令牌 -> stale；pageTokenShape 能还原 SPA 形状
  const stR1 = makeStorage({ token: JSON.stringify({ token_type: "Bearer", access_token: "old-dead" }) });
  const hunterR1 = makeMod({ localStorage: stR1 }).createTokenHunter({ log: () => {} });
  hunterR1.setToken("Bearer__fresh123");
  check("R1 页面令牌与 hunter 不一致判 stale", hunterR1.pageLoginDiff("Bearer__fresh123") === "stale");
  check(
    "R1 pageTokenShape 还原 {token_type, access_token}",
    JSON.stringify(hunterR1.pageTokenShape("Bearer__fresh123")) === JSON.stringify({ token_type: "Bearer", access_token: "fresh123" }),
    JSON.stringify(hunterR1.pageTokenShape("Bearer__fresh123")),
  );
  // 模拟 verifyStoredLogin 成功分支的同步动作：写入后 diff 变 match
  stR1.setItem("token", JSON.stringify(hunterR1.pageTokenShape("Bearer__fresh123")));
  check("R1 同步写入后判 match", hunterR1.pageLoginDiff("Bearer__fresh123") === "match");
  check(
    "R1 写入形状与 SPA boot 读取兼容",
    (() => {
      const cur = JSON.parse(stR1.getItem("token"));
      return cur && cur.access_token === "fresh123" && cur.token_type === "Bearer";
    })(),
  );

  // R2: 页面令牌与 hunter 一致 -> match，不触发同步
  const stR2 = makeStorage({ token: JSON.stringify({ token_type: "Bearer", access_token: "same" }) });
  const hunterR2 = makeMod({ localStorage: stR2 }).createTokenHunter({ log: () => {} });
  check("R2 一致判 match", hunterR2.pageLoginDiff("Bearer__same") === "match");

  // R3: 页面无令牌 -> stale（缺失也同步，SPA boot 读不到会停登录页）
  const stR3 = makeStorage({});
  const hunterR3 = makeMod({ localStorage: stR3 }).createTokenHunter({ log: () => {} });
  check("R3 页面无令牌判 stale", hunterR3.pageLoginDiff("Bearer__abc") === "stale");

  // R4: 非法令牌 -> invalid，绝不写入
  const stR4 = makeStorage({});
  const hunterR4 = makeMod({ localStorage: stR4 }).createTokenHunter({ log: () => {} });
  check("R4 非法令牌判 invalid", hunterR4.pageLoginDiff("Bearer__") === "invalid");
  check("R4 invalid 不写页面", stR4.getItem("token") === null);

  // R5: 死令牌清理——页面残留与失效令牌同 access 时应移除（verifyStoredLogin 失败分支）
  const stR5 = makeStorage({ token: JSON.stringify({ token_type: "Bearer", access_token: "dead" }) });
  const hunterR5 = makeMod({ localStorage: stR5 }).createTokenHunter({ log: () => {} });
  const dead = hunterR5.pageTokenShape("Bearer__dead");
  const cur5 = JSON.parse(stR5.getItem("token"));
  if (dead && cur5 && cur5.access_token === dead.access_token) stR5.removeItem("token");
  check("R5 同 access 死令牌被清理", stR5.getItem("token") === null);

  // R6: 页面登录的是另一个令牌时绝不误清（verifyStoredLogin 失败分支守卫）
  const stR6 = makeStorage({ token: JSON.stringify({ token_type: "Bearer", access_token: "other-live" }) });
  const hunterR6 = makeMod({ localStorage: stR6 }).createTokenHunter({ log: () => {} });
  const dead6 = hunterR6.pageTokenShape("Bearer__dead");
  const cur6 = JSON.parse(stR6.getItem("token"));
  if (dead6 && cur6 && cur6.access_token === dead6.access_token) stR6.removeItem("token");
  check("R6 异令牌不被误清", stR6.getItem("token") !== null);

  // R7-R9: 探测请求本身必须带真实参数——平台对缺参数的任务请求一律回 422 "Invalid input"
  // （与登录态无关），旧实现把 422 当成功，于是未登录也报「登录已验证」，且永远发现不了死令牌。
  const verifySlice = (() => {
    const vA = src.indexOf("  async function verifyStoredLogin()");
    const vE = src.indexOf("\n  }", src.indexOf("panel.ui();", vA)) + 4;
    return src.slice(vA + 2, vE);
  })();
  function makeVerify(fetchImpl) {
    const logs = [];
    const st = makeStorage({});
    const mod = makeMod({ localStorage: st });
    // hunter 的 log 在成品脚本里就是面板日志（clearToken 的原因走这条），测试同样接到 logs 才能断言
    const hunter = mod.createTokenHunter({ log: (m) => logs.push(String(m)), storage: st });
    hunter.setToken("Bearer__abc123");
    const panel = { log: (m) => logs.push(String(m)), ui: () => {} };
    const loc = { hash: "#/home", reload: () => logs.push("[reload]") };
    const fn = new Function("hunter", "createApi", "API", "panel", "location", "localStorage", "isAuthPage", "hunterRef",
      verifySlice + "\n; return verifyStoredLogin;");
    const run = async () => {
      const api = (o) => mod.createApi({ ...o, fetchImpl });
      await fn(hunter, api, mod.API, panel, loc, st, () => false, hunter)();
      return { logs, st, hunter };
    };
    return run;
  }
  const resp = (status, body) => ({ status, text: async () => JSON.stringify(body) });
  let seenUrl = "";
  const r7 = await makeVerify((u) => { seenUrl = String(u); return resp(422, { errorCode: 900000, message: "Invalid input." }); })();
  check("R7 探测请求带 page/pageSize 等真实参数", /[?&]pageSize=1(&|$)/.test(seenUrl) && /[?&]filterAuthExam=1(&|$)/.test(seenUrl), seenUrl);
  check("R7 422 不得报「登录已验证」", !r7.logs.some((l) => l.includes("登录已验证")), r7.logs.join(" | "));
  check("R7 422 说明校验未通过", r7.logs.some((l) => l.includes("登录校验未通过（HTTP 422）")), r7.logs.join(" | "));
  check("R7 422 不改动 localStorage", r7.st.getItem("token") === null);

  const r8 = await makeVerify(() => resp(200, { recordCount: 1, items: [] }))();
  check("R8 200 报「登录已验证」", r8.logs.some((l) => l.includes("登录已验证（能读取学习任务）")), r8.logs.join(" | "));

  const r9 = await makeVerify(() => resp(401, { errorCode: 0, message: "Access is Denied" }))();
  check("R9 401 走登录失效清理", r9.logs.some((l) => l.includes("登录不可用")) && !r9.hunter.getToken(), r9.logs.join(" | "));
  check("R9 401 不报「已验证」", !r9.logs.some((l) => l.includes("登录已验证")), r9.logs.join(" | "));

  // W: 两个修复点都已接入 verifyStoredLogin（源码级接线断言）
  const vA = src.indexOf("async function verifyStoredLogin");
  const vB = src.indexOf("(function boot()", vA);
  check("W verify 存在", vA > 0);
  const wiring = src.slice(vA, vB > 0 ? vB : undefined);
  check("W 探测必带真实参数（422 与登录态无关）", /API\.TASKS, \{ params: \{ page: 1, pageSize: 1, status: "", filterAuthExam: 1 \} \}/.test(wiring));
  check("W 非 200 不算已验证", /status !== 200/.test(wiring));
  check("W 成功分支接 pageLoginDiff 同步", /pageLoginDiff\(checked\) === "stale"/.test(wiring));
  check("W 成功分支写 localStorage.token 并刷新", /localStorage\.setItem\("token", JSON\.stringify\(shape\)\)/.test(wiring) && /location\.reload\(\)/.test(wiring));
  check("W 失败分支清理同 access 残留", /localStorage\.removeItem\("token"\)/.test(wiring));
  check("W 失败分支守卫同 access 才清理", /cur\.access_token === dead\.access_token/.test(wiring));
})();

process.on("exit", () => {
  let fail = 0;
  for (const [name, ok, extra] of results) {
    if (!ok) fail++;
    console.log(`${ok ? "ok" : "FAIL"} - ${name}${!ok && extra !== undefined ? ` :: ${extra}` : ""}`);
  }
  console.log(`\n# pass ${results.length - fail}, fail ${fail}`);
  if (fail) process.exit(1);
});
