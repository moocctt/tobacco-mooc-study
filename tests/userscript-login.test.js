// 两个油猴脚本的账密登录闭环回归：AES、九字段、成功注入、错误映射、失败冷却、UI 契约。
const fs = require("fs");
const path = require("path");
const { createCipheriv } = require("crypto");

const root = path.join(__dirname, "..");
const scripts = [
  ["fast", path.join(root, "userscript", "tobacco-mooc-fast.user.js")],
  ["unattended", path.join(root, "userscript", "tobacco-mooc-unattended.user.js")],
];
const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

const AES_KEY = Buffer.from("d8cg8gVakEq9Agup", "utf8");
function nodeEncrypt(value) {
  if (value === null || value === undefined) return value;
  if (value === "") return "";
  const cipher = createCipheriv("aes-128-ecb", AES_KEY, null);
  return Buffer.concat([cipher.update(String(value), "utf8"), cipher.final()]).toString("base64");
}

function loadLoginModule(file) {
  const src = fs.readFileSync(file, "utf8");
  const begin = src.indexOf("  // src/login.js\n");
  const end = src.indexOf("  // src/constants.js\n", begin);
  if (begin < 0 || end < 0) throw new Error(`缺少登录模块：${path.basename(file)}`);
  const body = src.slice(begin, end);
  const factory = new Function("fetch", "localStorage", "AbortSignal", `${body}\nreturn { loginEncField, loginMessage, createAppLogin };`);
  return { src, api: factory(fetch, new Map(), AbortSignal) };
}

function fakeFetch(responder) {
  const calls = [];
  const fn = async (url, init) => {
    calls.push({ url, init });
    return responder(url, init, calls.length);
  };
  fn.calls = calls;
  return fn;
}

function jsonResponse(status, data) {
  return { status, text: async () => JSON.stringify(data) };
}

async function testScript(kind, file) {
  const { src, api } = loadLoginModule(file);

  check(`${kind}: 脚本版本 0.0.28`, src.includes("// @version      0.0.28") && src.includes('SCRIPT_VERSION = "0.0.28"'));
  check(`${kind}: 面板无 innerHTML/outerHTML`, !/innerHTML|outerHTML/.test(src));
  check(`${kind}: 提供账号/密码/登录按钮`, src.includes('loginUser0.id = `${prefix}-user`') && src.includes('loginPass0.id = `${prefix}-pass`') && src.includes('btnCred0.id = `${prefix}-cred`') && src.includes('loginPass0.type = "password"'));
  check(`${kind}: 提交后立即清空密码`, src.includes('authPass.value = "";') && src.indexOf('authPass.value = "";') < src.indexOf("onCredentialLogin(user, pass);"));
  check(`${kind}: 不保存账密`, !/GM_setValue\(["']account|GM_setValue\(["']password|localStorage\.setItem\(["']account/.test(src));
  check(`${kind}: 入口接入 createAppLogin`, src.includes("onCredentialLogin: async (user, pass) =>") && src.includes("await appLogin.login(user, pass)") && src.includes("appLogin = createAppLogin("));

  check(`${kind}: AES 向量一致`, api.loginEncField("1") === nodeEncrypt("1"));
  check(`${kind}: 多字节 AES 一致`, api.loginEncField("全行业") === nodeEncrypt("全行业"));
  check(`${kind}: 空 captcha 不加密`, api.loginEncField("") === "");

  const storage = new Map();
  const hunterCalls = [];
  const logLines = [];
  const gmValues = new Map();
  const gm = {
    getValue: (key, fallback) => gmValues.has(key) ? gmValues.get(key) : fallback,
    setValue: (key, value) => gmValues.set(key, value),
  };
  const hunter = { setToken: (token, origin) => hunterCalls.push([token, origin]) };
  const successFetch = fakeFetch(() => jsonResponse(200, { access_token: "fixture-token", token_type: "Bearer", expires_in: 2592000 }));
  const appLogin = api.createAppLogin({
    fetchImpl: successFetch,
    storage: {
      getItem: (key) => storage.has(key) ? storage.get(key) : null,
      setItem: (key, value) => storage.set(key, value),
      removeItem: (key) => storage.delete(key),
    },
    gm,
    hunter,
    log: (line) => logLines.push(String(line)),
  });
  const fixtureUser = "fixture-user";
  const fixturePass = "fixture-secret";
  const token = await appLogin.login(fixtureUser, fixturePass);
  check(`${kind}: 登录请求走 app-login`, successFetch.calls.length === 1 && successFetch.calls[0].url.endsWith("/oauth/api/v1/app-login") && successFetch.calls[0].init.method === "POST");
  const sent = Object.fromEntries(new URLSearchParams(successFetch.calls[0].init.body));
  check(`${kind}: 九个字段且 captcha 为空`, Object.keys(sent).length === 9 && sent.captcha === "", JSON.stringify(Object.keys(sent)));
  check(`${kind}: 九字段逐项加密`, ["username", "pword", "company_name", "login_method", "client_id", "displayDynamic", "terminal", "system"].every((key) => typeof sent[key] === "string" && sent[key].length > 0));
  check(`${kind}: 账号密码字段不等于明文`, sent.username !== fixtureUser && sent.pword !== fixturePass);
  check(`${kind}: 固定字段按协议加密`, sent.username === nodeEncrypt(fixtureUser) && sent.pword === nodeEncrypt(fixturePass) && sent.company_name === nodeEncrypt("全行业") && sent.login_method === nodeEncrypt("login-by-user") && sent.client_id === nodeEncrypt(999) && sent.displayDynamic === nodeEncrypt(true) && sent.terminal === nodeEncrypt("Google Inc.") && sent.system === nodeEncrypt("Linux armv8l"));
  check(`${kind}: token 写入 localStorage`, JSON.parse(storage.get("token") || "{}").access_token === "fixture-token");
  check(`${kind}: token 元数据完整`, token && token.token_source === "app-login" && token.token_type === "Bearer" && token.expires_in === 2592000 && Number.isFinite(token.login_time));
  const storedToken = JSON.parse(storage.get("token") || "{}");
  check(`${kind}: token 不含账号字段`, Object.keys(storedToken).sort().join(",") === "access_token,expires_in,login_time,token_source,token_type", JSON.stringify(Object.keys(storedToken)));
  check(`${kind}: 登录按钮禁用并同步 UI`, src.includes('btnCred.disabled = true;') && src.includes('btnCred.disabled = false;') && src.includes('await onCredentialLogin(user, pass);') && src.includes('panel.ui();\n      }\n    },\n    state,'));
  check(`${kind}: hunter 注入 Bearer__token`, hunterCalls.length === 1 && hunterCalls[0][0] === "Bearer__fixture-token" && hunterCalls[0][1] === "manual");
  check(`${kind}: 日志不泄露密码`, logLines.every((line) => !line.includes(fixturePass)) && !String(storage.get("token")).includes(fixturePass));

  const cases = [[90105, "账号格式"], [90101, "参数无效"], [90908, "密码错误"], [90906, "锁定"]];
  for (const [code, text] of cases) {
    const err = api.loginMessage({ errorCode: code }, 422);
    check(`${kind}: 错误码 ${code} 中文提示`, err.message.includes(text), err.message);
  }
  check(`${kind}: 422 兜底提示`, api.loginMessage({ errorCode: 0 }, 422).message.includes("平台拒绝"));

  const fails = new Map();
  const failGm = {
    getValue: (key, fallback) => fails.has(key) ? fails.get(key) : fallback,
    setValue: (key, value) => fails.set(key, value),
  };
  const failFetch = fakeFetch(() => jsonResponse(422, { errorCode: 90908 }));
  const failLogin = api.createAppLogin({ fetchImpl: failFetch, storage: new Map(), gm: failGm, hunter: null, log: () => {} });
  for (let i = 0; i < 3; i++) {
    try { await failLogin.login(fixtureUser, fixturePass); } catch {}
  }
  const failState = fails.get("loginFails");
  let cooldownMessage = "";
  try { await failLogin.login(fixtureUser, fixturePass); } catch (e) { cooldownMessage = e && e.message || String(e); }
  check(`${kind}: 连续 3 次失败进入 10 分钟冷却`, failState && failState.n === 3 && failState.until > Date.now() && cooldownMessage.includes("分钟后再试") && failFetch.calls.length === 3, cooldownMessage);
}

(async () => {
  for (const [kind, file] of scripts) await testScript(kind, file);
  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  userscript-login.test.js`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && (e.stack || e.message));
  process.exit(1);
});
