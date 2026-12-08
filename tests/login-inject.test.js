// 账密换凭证脚本回归：AES 字段加密、请求体形态、注入片段与 token 解析。
const fs = require("fs");
const path = require("path");
const { pathToFileURL } = require("url");

const file = path.join(__dirname, "..", "scripts", "mooc-login.mjs");
const src = fs.readFileSync(file, "utf8");
const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  check("不收集也不保存账密", !/MOOC_PWD[^"\n]*write|writeFileSync\([^)]*pwd/i.test(src));
  check("AES 密钥与应用一致", src.includes('"d8cg8gVakEq9Agup"'));
  check("AES-128-ECB 加密字段", src.includes('createCipheriv("aes-128-ecb"'));
  check("不手动补 PKCS7（Node 自动 padding）", !/Buffer\.alloc\(pad|pad\s*=\s*16/.test(src));
  check("空字符串原样不加密", /if \(value === ""\) return "";/.test(src));
  check("走 app-login 接口", src.includes("/oauth/api/v1/app-login"));
  check("账密渠道 login-by-user", src.includes("login-by-user"));
  check("captcha 字段为空", src.includes('captcha: ""'));
  check("表单编码而非 JSON", src.includes("x-www-form-urlencoded"));

  const mod = await import(pathToFileURL(file).href);
  const { encryptField, decryptField, buildLoginBody, injectionJs, login } = mod;

  check("加密字段可解密还原", decryptField(encryptField("hello-账密")) === "hello-账密");
  check("单次 PKCS7 已知向量", encryptField("1") === "N8XxZPBkHR4UcAuMtuMC4Q==");
  check("布尔值按 true/false 加密", decryptField(buildLoginBody({ username: "u", password: "p" }).displayDynamic) === "true");
  check("数字按字符串加密", decryptField(buildLoginBody({ username: "u", password: "p" }).client_id) === "999");
  const body = buildLoginBody({ username: "test-user-001", password: "secret" });
  check("请求体含全部九个字段", Object.keys(body).length === 9 && body.captcha === "", JSON.stringify(Object.keys(body)));
  check("账密字段不等于明文", body.username !== "test-user-001" && body.pword !== "secret");

  let captured = null;
  const fakeToken = { access_token: "abc123", token_type: "Bearer", expires_in: 2592000 };
  const token = await login({
    username: "u1",
    password: "p1",
    fetchImpl: async (url, opts) => {
      captured = { url, opts };
      return { status: 200, text: async () => JSON.stringify(fakeToken) };
    },
  });
  check("登录返回 access_token", token.access_token === "abc123");
  check("请求打在 app-login 且为 POST", captured.url.endsWith("/oauth/api/v1/app-login") && captured.opts.method === "POST");
  const sent = Object.fromEntries(new URLSearchParams(captured.opts.body));
  check("线上请求体与构建体一致", sent.username === encryptField("u1") && sent.pword === encryptField("p1") && sent.login_method === encryptField("login-by-user"));
  check("注入片段写入 localStorage.token", injectionJs(fakeToken).includes("localStorage.setItem('token'"));
  check("注入片段回到首页并刷新", injectionJs(fakeToken).includes("location.reload()"));

  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  login-inject.test.js`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && (e.stack || e.message));
  process.exit(1);
});
