// ==UserScript==
// @name         烟草网络学院 · 无人值守学习助手
// @namespace    https://github.com/moocctt/tobacco-mooc-study
// @version      0.0.30
// @license      MIT
// @homepageURL  https://github.com/moocctt/tobacco-mooc-study
// @supportURL   https://github.com/moocctt/tobacco-mooc-study/issues
// @description  在学院页面上保持真实节奏的无人值守学习：按"我的任务"逐课推进，只驱动页面真实播放、不代报任何进度，学时由平台自己记录；只复用页面已有登录态；页面保活；考试/调研等需真实作答的类型自动跳过。非官方工具，仅供学习进度管理。
// @author       tobacco-mooc-study
// @match        https://mooc.ctt.cn/*
// @noframes
// @run-at       document-start
// @icon         data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAxMjggMTI4IiB3aWR0aD0iMTI4IiBoZWlnaHQ9IjEyOCI+DQogIDwhLS0g5a2m5Lmg6L+b5bqm5Yqp5omLOiDlpb3lpYfnmoTkuabmnKwgKyDov5vluqbkuabnrb4gKOWvueixoS/liqjkvZwv5oOF57uqID0g5LmmICsg5ZCR5LiK6L+b5bqmICsg5aW95aWH5b6u56yRKSAtLT4NCiAgPGRlZnM+DQogICAgPGxpbmVhckdyYWRpZW50IGlkPSJiZyIgeDE9IjAiIHkxPSIwIiB4Mj0iMC40IiB5Mj0iMSI+DQogICAgICA8c3RvcCBvZmZzZXQ9IjAiIHN0b3AtY29sb3I9IiMxMjRBMzEiLz4NCiAgICAgIDxzdG9wIG9mZnNldD0iMC41NSIgc3RvcC1jb2xvcj0iIzFGNkY0QSIvPg0KICAgICAgPHN0b3Agb2Zmc2V0PSIxIiBzdG9wLWNvbG9yPSIjMkU4QjVGIi8+DQogICAgPC9saW5lYXJHcmFkaWVudD4NCiAgICA8bGluZWFyR3JhZGllbnQgaWQ9InJpYmJvbiIgeDE9IjAiIHkxPSIwIiB4Mj0iMCIgeTI9IjEiPg0KICAgICAgPHN0b3Agb2Zmc2V0PSIwIiBzdG9wLWNvbG9yPSIjRkREQTM0Ii8+DQogICAgICA8c3RvcCBvZmZzZXQ9IjEiIHN0b3AtY29sb3I9IiNDOThBM0UiLz4NCiAgICA8L2xpbmVhckdyYWRpZW50Pg0KICA8L2RlZnM+DQoNCiAgPCEtLSDog4zmma86IOWTgeeJjOe7vyAoZWRnZS10by1lZGdlLCDlnIbop5IpIC0tPg0KICA8cmVjdCB4PSIwIiB5PSIwIiB3aWR0aD0iMTI4IiBoZWlnaHQ9IjEyOCIgcng9IjI4IiBmaWxsPSJ1cmwoI2JnKSIvPg0KDQogIDwhLS0g5Lmm5pysOiDkuKTniYflpKflnIbop5LlnZcgKyDph43mj4/ovrksIOi9u+W+ruWAvuaWnCAtLT4NCiAgPGcgdHJhbnNmb3JtPSJyb3RhdGUoLTcgNjQgNjgpIj4NCiAgICA8IS0tIOS5puiEiihwYWdlIGJsb2NrKSAtLT4NCiAgICA8cmVjdCB4PSIzMCIgeT0iMzQiIHdpZHRoPSI3MCIgaGVpZ2h0PSI2MiIgcng9IjE2IiBmaWxsPSIjRThGMkVDIiBzdHJva2U9IiMxNjIxMUMiIHN0cm9rZS13aWR0aD0iNyIvPg0KICAgIDwhLS0g5bCB6Z2iIC0tPg0KICAgIDxyZWN0IHg9IjI0IiB5PSIyOCIgd2lkdGg9IjcwIiBoZWlnaHQ9IjYyIiByeD0iMTYiIGZpbGw9IiNGOEY2RjUiIHN0cm9rZT0iIzE2MjExQyIgc3Ryb2tlLXdpZHRoPSI3Ii8+DQogICAgPCEtLSDkuabpobXnur86IOS4gOadoeWuvee6v+WNs+WPr+WcqCAxNnB4IOWtmOa0uyAtLT4NCiAgICA8cGF0aCBkPSJNMzggNzYgaDMwIiBzdHJva2U9IiM4RkJGQTYiIHN0cm9rZS13aWR0aD0iNyIgc3Ryb2tlLWxpbmVjYXA9InJvdW5kIi8+DQogIDwvZz4NCg0KICA8IS0tIOi/m+W6puS5puetvijllK/kuIDphY3ku7YpOiAzLzQg6auYLCDlupXpg6jnh5XlsL4gLS0+DQogIDxnIHRyYW5zZm9ybT0icm90YXRlKC03IDY0IDY4KSI+DQogICAgPHBhdGggZD0iTTgwIDIyIGgxNiB2MzQgbC04IC03IC04IDcgeiIgZmlsbD0idXJsKCNyaWJib24pIiBzdHJva2U9IiMxNjIxMUMiIHN0cm9rZS13aWR0aD0iNiIgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCIvPg0KICA8L2c+DQoNCiAgPCEtLSDooajmg4U6IOWPjOecvCArIOWwj+W+rueskSjnlaXlgY8sIOW4puS4gOeCueWlveWlhykgLS0+DQogIDxnIHRyYW5zZm9ybT0icm90YXRlKC03IDY0IDY4KSI+DQogICAgPGNpcmNsZSBjeD0iNDkiIGN5PSI1MyIgcj0iNi40IiBmaWxsPSIjMTYyMTFDIi8+DQogICAgPGNpcmNsZSBjeD0iNzIiIGN5PSI1MSIgcj0iNi40IiBmaWxsPSIjMTYyMTFDIi8+DQogICAgPGNpcmNsZSBjeD0iNTEiIGN5PSI1MSIgcj0iMi4xIiBmaWxsPSIjRjhGNkY1Ii8+DQogICAgPGNpcmNsZSBjeD0iNzQiIGN5PSI0OSIgcj0iMi4xIiBmaWxsPSIjRjhGNkY1Ii8+DQogICAgPHBhdGggZD0iTTUyIDY1IHE3IDYgMTQgMiIgc3Ryb2tlPSIjMTYyMTFDIiBzdHJva2Utd2lkdGg9IjUuNCIgc3Ryb2tlLWxpbmVjYXA9InJvdW5kIiBmaWxsPSJub25lIi8+DQogIDwvZz4NCjwvc3ZnPg0K
// @grant        GM_getValue
// @grant        GM_setValue
// @grant        GM_deleteValue
// @grant        GM_registerMenuCommand
// ==/UserScript==
(() => {
  var SCRIPT_VERSION = "0.0.30";   // 发版脚本同步更新（与 @version / 徽章一致）
  // src/token.js
  function createTokenHunter({ log = () => {
  }, storage = typeof localStorage !== "undefined" ? localStorage : null } = {}) {
    const st = storage || { getItem: () => null };
    let token = null;
    let tokenOrigin = "manual";
    let tokenWaiters = [];
    const PLACEHOLDERS = /^(?:bearer[_\s-]*)?(?:null|undefined|nan|none|placeholder|dummy|fake|unknown|test|token|empty|true|false|0|bearer|-+)$/i;
    function usableCredential(v) {
      if (typeof v !== "string") return "";
      const s = v.trim();
      if (!s || PLACEHOLDERS.test(s)) return "";
      if (!/[A-Za-z0-9]/.test(s)) return "";
      return s;
    }
    function bearerHeaderToken(v) {
      // 平台授权头是 `Bearer__<token>`（双下划线，单空格会 401），但页面也可能发标准
      // `Bearer <token>`；两种都接受，统一归一化成平台要的双下划线形式再发出去。
      const m = /^Bearer(?:_+|\s+)(.+)$/i.exec(String(v || "").trim());
      if (!m) return "";
      const cred = usableCredential(m[1]);
      return cred ? `Bearer__${cred}` : "";
    }
    function setToken(v, origin = "manual") {
      const next = origin === "hook" ? bearerHeaderToken(v) : (typeof v === "string" ? v.trim() : "");
      if (!next || next === token) return;
      token = next;
      tokenOrigin = origin;
      log("已读取登录信息，正在验证");
      const ws = tokenWaiters;
      tokenWaiters = [];
      ws.forEach((w) => w());
    }
    function clearToken(reason) {
      if (!token) return;
      token = null;
      tokenOrigin = "manual";
      if (reason) log(reason);
    }
    function waitToken(ms = 3e4) {
      if (token) return Promise.resolve();
      tokenFromStorage();
      if (token) return Promise.resolve();
      return new Promise((resolve, reject) => {
        let entry = null;
        const t = setTimeout(() => {
          tokenWaiters = tokenWaiters.filter((w) => w !== entry);
          const e = new Error("\u672A\u6355\u83B7\u5230\u4EE4\u724C: \u9875\u9762\u672A\u53D1\u51FA\u5E26\u6388\u6743\u5934\u7684\u8BF7\u6C42, \u4E14 localStorage \u65E0\u4EE4\u724C");
          // 这就是「登录态失效」的一种：打上 auth 标记，runAll 才会报 authFailed，入口才不会误走自动刷新分支
          e.auth = true;
          reject(e);
        }, ms);
        entry = () => {
          clearTimeout(t);
          resolve();
        };
        tokenWaiters.push(entry);
      });
    }
    function tokenFromStorage() {
      try {
        const raw = st.getItem("token");
        if (!raw) return false;
        const obj = JSON.parse(raw);
        if (!obj) return false;
        const access = usableCredential(obj.access_token);
        if (!access) return false;
        const typeRaw = typeof obj.token_type === "string" ? obj.token_type.trim() : "";
        const type = !typeRaw || /^Bearer$/i.test(typeRaw) ? "Bearer" : typeRaw;
        const v = `${type}__${access}`;
        if (v === token) return false;
        setToken(v, "storage");
        return true;
      } catch {
        return false;
      }
    }
    function pageTokenShape(cred) {
      // cred 形如 "<type>__<access>"（Bearer__…）；转成 web SPA localStorage.token 的 JSON 形状。
      // web SPA boot 只读 localStorage.token 建立页面登录态（bundle 实测），形状 {token_type, access_token}。
      const m = /^([A-Za-z][A-Za-z0-9]*)__(.+)$/.exec(String(cred || "").trim());
      if (!m || !usableCredential(m[2])) return null;
      const typeRaw = m[1];
      return { token_type: !typeRaw || /^Bearer$/i.test(typeRaw) ? "Bearer" : typeRaw, access_token: m[2] };
    }
    function pageLoginDiff(cred) {
      // 对比页面 localStorage.token 与给定令牌：match=一致；stale=缺失或不一致（页面登录态
      // 可能残留失效令牌——登出流程从不清理它）；invalid=令牌本身不可用。
      if (!st || typeof st.getItem !== "function") return "invalid";
      const want = pageTokenShape(cred);
      if (!want) return "invalid";
      let cur = null;
      try {
        cur = JSON.parse(st.getItem("token") || "null");
      } catch {
        cur = null;
      }
      return cur && cur.access_token === want.access_token ? "match" : "stale";
    }
    function installHooks(args = {}) {
      const win = args.win || globalThis;
      const XHR = args.XMLHttpRequest || win.XMLHttpRequest;
      const origFetch = args.fetch || win.fetch;
      if (!XHR || !origFetch) return;
      const origSetHeader = XHR.prototype.setRequestHeader;
      XHR.prototype.setRequestHeader = function(k, v) {
        try {
          if (/^authorization$/i.test(k)) setToken(String(v), "hook");
        } catch {
        }
        return origSetHeader.call(this, k, v);
      };
      win.fetch = function(input, init) {
        try {
          const h = init && init.headers || input && input.headers;
          if (h) {
            const get = (k) => typeof h.get === "function" ? h.get(k) : h[k];
            const v = get("Authorization") || get("authorization");
            if (v) setToken(String(v), "hook");
          }
        } catch {
        }
        return origFetch.apply(this, arguments);
      };
    }
    return { getToken: () => token, tokenOrigin: () => tokenOrigin, setToken, clearToken, waitToken, tokenFromStorage, installHooks, pageTokenShape, pageLoginDiff };
  }

  // src/constants.js
  var ORIGIN = "https://mooc.ctt.cn";
  var API = {
    TASKS: "/api/v1/human/task",
    START: "/api/v1/course-study/course-front/start-progress",
    VIDEO: "/api/v1/course-study/course-front/video-progress",
    DOC: "/api/v1/course-study/course-front/doc-progress",
    PROGRESS_UPD: "/api/v1/course-study/course-front/course-progress-update",
    CHAPTERS: "/api/v1/course-study/subject/chapter-progress",
    REGISTER: "/api/v1/course-study/course-front/register",
    SECTION_PROGRESS: "/api/v1/course-study/course-front/course-section-progress",
    COURSE_INFO: "/api/v1/course-study/course-front/course-info-progress",
    INFO: "/api/v1/course-study/course-front/info",
    REGISTER_STUDY: "/api/v1/course-study/course-front/registerStudy",
    CLASS_COURSES: "/api/v1/training/student/class-course/activity-list",
    CLASS_ACTIVITIES: "/api/v1/training/student/class-activity/activity-list",
    CLASS_STATUS: "/api/v1/training/student/class-student/front/center-page",
    COUNT_COURSE_INFO: "/api/v1/training/student/class-course/count-course-info",
    EXAM_BASIC: "/api/v1/exam/exam/basic-by-ids",
    MAX_STEP: 90
    // 单步上报上限（实测 ≥120s 会被平台静默丢弃）
  };
  var MEDIA = /* @__PURE__ */ new Set([5, 6]);
  var NESTED = 10;
  var SKIP = /* @__PURE__ */ new Set([4, 8, 9, 12, 13, 15]);
  var DONE = /* @__PURE__ */ new Set([2, 4]);
  var TYPE_NAME = { 1: "pdf", 2: "\u56FE\u7247", 3: "\u5916\u94FE", 4: "scorm", 5: "mp3", 6: "mp4", 7: "epub", 8: "\u4EFB\u52A1", 9: "\u8003\u8BD5", 10: "\u5173\u8054\u8BFE\u7A0B", 12: "\u95EE\u5377", 13: "\u8BC4\u4F30", 15: "\u8BFE\u4EF6" };

  // src/util.js
  var rand = (a, b) => a + Math.random() * (b - a);
  var pystr = (v) => v === true ? "True" : v === false ? "False" : v === null || v === void 0 ? "" : String(v);
  function toParams(data) {
    const sp = new URLSearchParams();
    for (const [k, v] of Object.entries(data || {})) if (v !== null && v !== void 0) sp.append(k, pystr(v));
    return sp;
  }
  var qs = (params) => toParams(params).toString();
  var form = (data) => toParams(data);

  // src/aes.js
  // AES-128-ECB（FIPS-197）纯 JS 实现。课程库课程（clientType=0）上报必须全字段 AES-128-ECB(PKCS7)→Base64，
  // 无 encrypt 字段；我的课程（clientType=1）仍用 encrypt=false 明文。密钥硬编码于 app.js 统一加解密拦截器。
  var AES_KEY = "d8cg8gVakEq9Agup";
  var AES_SBOX = [0x63,0x7c,0x77,0x7b,0xf2,0x6b,0x6f,0xc5,0x30,0x01,0x67,0x2b,0xfe,0xd7,0xab,0x76,0xca,0x82,0xc9,0x7d,0xfa,0x59,0x47,0xf0,0xad,0xd4,0xa2,0xaf,0x9c,0xa4,0x72,0xc0,0xb7,0xfd,0x93,0x26,0x36,0x3f,0xf7,0xcc,0x34,0xa5,0xe5,0xf1,0x71,0xd8,0x31,0x15,0x04,0xc7,0x23,0xc3,0x18,0x96,0x05,0x9a,0x07,0x12,0x80,0xe2,0xeb,0x27,0xb2,0x75,0x09,0x83,0x2c,0x1a,0x1b,0x6e,0x5a,0xa0,0x52,0x3b,0xd6,0xb3,0x29,0xe3,0x2f,0x84,0x53,0xd1,0x00,0xed,0x20,0xfc,0xb1,0x5b,0x6a,0xcb,0xbe,0x39,0x4a,0x4c,0x58,0xcf,0xd0,0xef,0xaa,0xfb,0x43,0x4d,0x33,0x85,0x45,0xf9,0x02,0x7f,0x50,0x3c,0x9f,0xa8,0x51,0xa3,0x40,0x8f,0x92,0x9d,0x38,0xf5,0xbc,0xb6,0xda,0x21,0x10,0xff,0xf3,0xd2,0xcd,0x0c,0x13,0xec,0x5f,0x97,0x44,0x17,0xc4,0xa7,0x7e,0x3d,0x64,0x5d,0x19,0x73,0x60,0x81,0x4f,0xdc,0x22,0x2a,0x90,0x88,0x46,0xee,0xb8,0x14,0xde,0x5e,0x0b,0xdb,0xe0,0x32,0x3a,0x0a,0x49,0x06,0x24,0x5c,0xc2,0xd3,0xac,0x62,0x91,0x95,0xe4,0x79,0xe7,0xc8,0x37,0x6d,0x8d,0xd5,0x4e,0xa9,0x6c,0x56,0xf4,0xea,0x65,0x7a,0xae,0x08,0xba,0x78,0x25,0x2e,0x1c,0xa6,0xb4,0xc6,0xe8,0xdd,0x74,0x1f,0x4b,0xbd,0x8b,0x8a,0x70,0x3e,0xb5,0x66,0x48,0x03,0xf6,0x0e,0x61,0x35,0x57,0xb9,0x86,0xc1,0x1d,0x9e,0xe1,0xf8,0x98,0x11,0x69,0xd9,0x8e,0x94,0x9b,0x1e,0x87,0xe9,0xce,0x55,0x28,0xdf,0x8c,0xa1,0x89,0x0d,0xbf,0xe6,0x42,0x68,0x41,0x99,0x2d,0x0f,0xb0,0x54,0xbb,0x16];
  var AES_RCON = [0x01,0x02,0x04,0x08,0x10,0x20,0x40,0x80,0x1b,0x36];
  function aesKeyExpansion(keyBytes) {
    var w = [], i;
    for (i = 0; i < 4; i++) w.push([keyBytes[4 * i], keyBytes[4 * i + 1], keyBytes[4 * i + 2], keyBytes[4 * i + 3]]);
    for (i = 4; i < 44; i++) {
      var temp = w[i - 1].slice();
      if (i % 4 === 0) {
        temp = [temp[1], temp[2], temp[3], temp[0]];
        for (var j = 0; j < 4; j++) temp[j] = AES_SBOX[temp[j]];
        temp[0] ^= AES_RCON[i / 4 - 1];
      }
      var prev = w[i - 4];
      w.push([prev[0] ^ temp[0], prev[1] ^ temp[1], prev[2] ^ temp[2], prev[3] ^ temp[3]]);
    }
    return w;
  }
  function aesAddRoundKey(state, w, round) {
    for (var c = 0; c < 4; c++) {
      var k = w[round * 4 + c];
      state[4 * c] ^= k[0];
      state[4 * c + 1] ^= k[1];
      state[4 * c + 2] ^= k[2];
      state[4 * c + 3] ^= k[3];
    }
  }
  function aesSubBytes(state) {
    for (var i = 0; i < 16; i++) state[i] = AES_SBOX[state[i]];
  }
  function aesShiftRows(state) {
    var t;
    t = state[5]; state[5] = state[9]; state[9] = state[13]; state[13] = state[1]; state[1] = t;
    t = state[2]; state[2] = state[10]; state[10] = t;
    t = state[6]; state[6] = state[14]; state[14] = t;
    t = state[15]; state[15] = state[11]; state[11] = state[7]; state[7] = state[3]; state[3] = t;
  }
  function aesGmul(a, b) {
    var p = 0;
    for (var i = 0; i < 8; i++) {
      if (b & 1) p ^= a;
      var hi = a & 0x80;
      a = (a << 1) & 0xff;
      if (hi) a ^= 0x1b;
      b >>= 1;
    }
    return p;
  }
  function aesMixColumns(state) {
    for (var c = 0; c < 4; c++) {
      var a0 = state[4 * c], a1 = state[4 * c + 1], a2 = state[4 * c + 2], a3 = state[4 * c + 3];
      state[4 * c] = aesGmul(a0, 2) ^ aesGmul(a1, 3) ^ a2 ^ a3;
      state[4 * c + 1] = a0 ^ aesGmul(a1, 2) ^ aesGmul(a2, 3) ^ a3;
      state[4 * c + 2] = a0 ^ a1 ^ aesGmul(a2, 2) ^ aesGmul(a3, 3);
      state[4 * c + 3] = aesGmul(a0, 3) ^ a1 ^ a2 ^ aesGmul(a3, 2);
    }
  }
  function aesEncryptBlock(block, w) {
    var state = block.slice();
    aesAddRoundKey(state, w, 0);
    for (var round = 1; round < 10; round++) {
      aesSubBytes(state);
      aesShiftRows(state);
      aesMixColumns(state);
      aesAddRoundKey(state, w, round);
    }
    aesSubBytes(state);
    aesShiftRows(state);
    aesAddRoundKey(state, w, 10);
    return state;
  }
  function aesStrToBytes(s) {
    var b = [];
    for (var i = 0; i < s.length; i++) {
      var c = s.charCodeAt(i);
      b.push(c < 0x80 ? c : 0xEF);
    }
    return b;
  }
  function aesBytesToBase64(bytes) {
    var bin = "";
    for (var i = 0; i < bytes.length; i++) bin += String.fromCharCode(bytes[i]);
    if (typeof btoa === "function") return btoa(bin);
    return Buffer.from(bin, "binary").toString("base64");
  }
  function aesEncrypt(plaintext, keyStr) {
    if (plaintext == null || plaintext === "") return "";
    var key = aesStrToBytes(keyStr);
    var data = aesStrToBytes(String(plaintext));
    var padLen = 16 - data.length % 16;
    for (var i = 0; i < padLen; i++) data.push(padLen);
    var w = aesKeyExpansion(key);
    var out = [];
    for (var off = 0; off < data.length; off += 16) {
      var block = aesEncryptBlock(data.slice(off, off + 16), w);
      for (var j = 0; j < 16; j++) out.push(block[j]);
    }
    return aesBytesToBase64(out);
  }
  function genUuid() {
    if (typeof crypto !== "undefined" && crypto.randomUUID) return crypto.randomUUID();
    return "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx".replace(/[xy]/g, function(c) {
      var r = Math.random() * 16 | 0;
      return (c === "x" ? r : r & 0x3 | 0x8).toString(16);
    });
  }
  // 上报表单构造：课程库 library=true 时全字段 AES（无 encrypt、无 flush）；我的课程 library=false 时 encrypt=false 明文。
  function buildReportData(library, fields, singleMark) {
    if (!library) return Object.assign({ encrypt: "false" }, fields);
    var out = {};
    for (var k in fields) {
      var v = fields[k];
      if (v === null || v === void 0 || v === "") continue;
      out[k] = aesEncrypt(String(v), AES_KEY);
    }
    if (!out.organizationId) out.organizationId = aesEncrypt("1", AES_KEY);
    if (!out.singleMark) out.singleMark = aesEncrypt(singleMark, AES_KEY);
    return out;
  }

  // src/api.js
  var AUTH_CODES = /* @__PURE__ */ new Set([90901, 90902]);
  function createApi({ hunter: hunter2, fetchImpl, log = () => {
  }, origin = ORIGIN, timeoutMs = 2e4 }) {
    const doFetch = fetchImpl || ((...a) => fetch(...a));
    // 全链路无超时会让整批永远卡在一个请求上，这里统一加硬超时
    async function doFetchWithTimeout(url, init, ms = timeoutMs) {
      const ctl = typeof AbortController === "function" ? new AbortController() : null;
      let timer = null;
      const guard = new Promise((_r, reject) => {
        timer = setTimeout(() => {
          if (ctl) ctl.abort();
          const e = new Error(`请求超时（${Math.round(ms / 1e3)}s）: ${url}`);
          e.timeout = true;
          reject(e);
        }, ms);
      });
      try {
        return await Promise.race([doFetch(url, ctl ? Object.assign({}, init, { signal: ctl.signal }) : init), guard]);
      } finally {
        clearTimeout(timer);
      }
    }
    async function req(method, path, { params, data } = {}, retried = false) {
      await hunter2.waitToken();
      const url = origin + path + (params ? `?${qs(params)}` : "");
      const res = await doFetchWithTimeout(url, {
        method: method.toUpperCase(),
        body: data ? form(data) : void 0,
        credentials: "include",
        headers: { Authorization: hunter2.getToken(), Accept: "application/json;charset=UTF-8", "X-Requested-With": "XMLHttpRequest" }
      });
      const text = await res.text();
      let body = null;
      if (text.trimStart().startsWith("{") || text.trimStart().startsWith("[")) {
        try {
          body = JSON.parse(text);
        } catch {
        }
      }
      const authError = res.status === 401 || body && AUTH_CODES.has(body.errorCode);
      if (authError && !retried) {
        const before = hunter2.getToken();
        // 页面自己请求里捕获的令牌比 localStorage 新，不能回读旧值把它降级
        if (!hunter2.tokenOrigin || hunter2.tokenOrigin() !== "hook") hunter2.tokenFromStorage();
        if (hunter2.getToken() && hunter2.getToken() !== before) {
          log("登录信息有更新，重试请求");
          return req(method, path, { params, data }, true);
        }
        log("登录已过期，请刷新页面重新登录");
        const err = new Error("登录已过期 —— 脚本只使用你当前页面的登录状态，请刷新页面重新登录后再启动");
        err.auth = true;
        throw err;
      }
      if (authError) {
        const err = new Error(body && body.errorCode ? `登录已过期（errorCode ${body.errorCode}）—— 已重试仍失败，请刷新页面重新登录` : `登录已过期（HTTP ${res.status}）—— 已重试仍失败，请刷新页面重新登录`);
        err.auth = true;
        throw err;
      }
      return [res.status, body];
    }
    return { req };
  }

  // src/engine.js
  var QuotaExhausted = class extends Error {
  };
  function buildStartParams(backdateS, clientType, nowMs = Date.now()) {
    return { clientType, createTime: nowMs - Math.trunc(backdateS * 1e3) };
  }
  function parseRemaining(v) {
    if (v === null || v === void 0 || v === "") return { kind: "missing", value: null };
    const n = Number(v);
    if (!Number.isFinite(n) || n < 0) return { kind: "invalid", value: v };
    return { kind: "number", value: n };
  }
  function normalizeReport(code, body) {
    const raw = body && body.errorCode;
    const ec = raw === null || raw === void 0 ? 0 : Number(raw);
    if (ec === 40909) return { status: "conflict", errorCode: ec };
    if (code !== 200) return { status: "fail", errorCode: ec, reason: `\u4E0A\u62A5\u5931\u8D25 HTTP ${code}` };
    if (!Number.isFinite(ec)) return { status: "fail", errorCode: raw, reason: `\u4E0A\u62A5\u5931\u8D25 errorCode ${raw}` };
    if (ec !== 0) return { status: "fail", errorCode: ec, reason: `\u4E0A\u62A5\u5931\u8D25 errorCode ${ec}` };
    return { status: "ok", errorCode: 0 };
  }
  function computeMaxRounds(total, step0, slack) {
    const t = Number(total), per = Math.min(Number(step0) || 0, API.MAX_STEP);
    const n = Math.ceil(t / per) + (Number(slack) || 0);
    return Number.isFinite(n) && n > 0 ? n : 5000;
  }
  function taskFilter(all) {
    // 只处理必修：sourceForm=1（平台派发）、isRequired=1（课程库口径）、businessType=5（班级）。
    // sourceForm=null 的选修课此前会被一起刷掉——用户只需要必修，这里显式过滤。
    const required = (t) => Number(t.sourceForm) === 1 || Number(t.isRequired) === 1 || Number(t.businessType) === 5;
    return (all || []).filter((t) => required(t) && [1, 2].includes(t.status)
      && [1, 2, 5].includes(t.businessType) && !DONE.has(t.finishStatus) && !t.expired);
  }
  function sectionSkipped(type) {
    return SKIP.has(type);
  }
  function createEngine({ api: api2, state: state2, config: config2, log = () => {
  }, ui = () => {
  }, sleep = (ms) => new Promise((r) => setTimeout(r, ms)), lock: lock2 = null, currentBid: currentBid2 = () => "", currentClass: currentClass2 = () => "", playSection: playSection2 = null, playDoc: playDoc2 = null, settleWith: settleWith2 = null }) {
    function setSectionProgress(submitted, total, t0, depth) {
      const p = state2.prog;
      if (!p) return;
      p.sectionSec = Math.max(0, Number(submitted) || 0);
      p.sectionTotalSec = Math.max(0, Number(total) || 0);
      const frac = p.sectionTotalSec ? Math.min(1, p.sectionSec / p.sectionTotalSec) : 0;
      const nt = Math.max(0, Number(p.nestedTotal) || 0);
      p.curFrac = depth > 0 && nt ? Math.min(1, ((Number(p.nestedDone) || 0) + frac) / nt) : frac;
      const elapsed = t0 ? Math.max(1, Date.now() - t0) : 0;
      const remaining = Math.max(0, p.sectionTotalSec - p.sectionSec);
      p.etaMs = p.sectionTotalSec && p.sectionSec > 0 && remaining > 0 && elapsed > 0
        ? Math.max(1100, remaining / (p.sectionSec / elapsed))
        : null;
    }
    function resetCourseProgress(secTotal) {
      const p = state2.prog;
      if (!p) return;
      p.secDone = 0;
      p.secTotal = Math.max(0, Number(secTotal) || 0);
      p.curFrac = 0;
      p.sectionSec = 0;
      p.sectionTotalSec = 0;
      p.nestedDone = 0;
      p.nestedTotal = 0;
      p.etaMs = null;
    }
    async function classCourses(classId) {
      const out = [];
      for (let page = 1; page <= 10; page++) {
        const [code, body] = await api2.req("GET", API.CLASS_COURSES, { params: { classId, required: "", page, pageSize: 200 } });
        if (code !== 200 || !body) throw new Error(`班级课程列表请求失败 (HTTP ${code})`);
        const items = body.items || [];
        for (const it of items) if (it.courseId) out.push(it.courseId);
        if (!items.length || (body.recordCount && out.length >= Number(body.recordCount))) break;
      }
      return [...new Set(out)];
    }
    async function classActivities(classId) {
      try {
        const [code, body] = await api2.req("GET", API.CLASS_ACTIVITIES, { params: { classId, flag: 1, page: 1, pageSize: 200 } });
        if (code !== 200 || !body) return 0;
        return Number(body.recordCount) || (body.items || []).length;
      } catch {
        return 0;
      }
    }
    // 班级结业不只看课程：必修考试/活动未通过时，课程全学完也不会结业（“视频显示复习但专题未完成”特征）
    async function classGap(classId) {
      const gap = { reqDone: null, reqTotal: null, pendings: [] };
      try {
        const [code, body] = await api2.req("GET", API.COUNT_COURSE_INFO, { params: { classId } });
        if (code === 200 && body && !body.errorCode) {
          gap.reqDone = Number(body.requiredCompleteCount) || 0;
          gap.reqTotal = Number(body.requiredCount) || 0;
        }
      } catch (e) { if (e && e.auth) throw e; }
      const seenExams = new Set();
      try {
        const [code, body] = await api2.req("GET", API.CLASS_ACTIVITIES, { params: { classId, flag: 2, page: 1, pageSize: 200 } });
        if (code === 200 && body) {
          for (const it of body.items || []) for (const sec of it.activitySections || []) {
            const fin = Number(sec.classStudentSectionProgress && sec.classStudentSectionProgress.finishStatus) || 0;
            if (!DONE.has(fin)) {
              gap.pendings.push(`${sec.businessType === 1 ? "考试" : "活动"}《${String(sec.name || "").slice(0, 16)}》`);
              if (sec.businessId) seenExams.add(String(sec.businessId));
            }
          }
        }
      } catch (e) { if (e && e.auth) throw e; }
      try {
        const [code, body] = await api2.req("GET", API.CLASS_ACTIVITIES, { params: { classId, flag: 1, page: 1, pageSize: 200 } });
        const ids = [];
        if (code === 200 && body) for (const it of body.items || []) {
          if (it.businessId && !seenExams.has(String(it.businessId))) { seenExams.add(String(it.businessId)); ids.push(it.businessId); }
        }
        if (ids.length) {
          const [c2, b2] = await api2.req("GET", API.EXAM_BASIC, { params: { ids: ids.join(",") } });
          if (c2 === 200 && b2) for (const ex of (Array.isArray(b2) ? b2 : b2.items || [])) {
            if (!ex.examRecord) gap.pendings.push(`考试《${String(ex.name || "").slice(0, 16)}》`);
          }
        }
      } catch (e) { if (e && e.auth) throw e; }
      return gap;
    }
    function logClassGap(gap) {
      if (!gap) return;
      if (gap.reqTotal !== null && gap.reqDone === gap.reqTotal) log(`🎯 班级必修课程 ${gap.reqDone}/${gap.reqTotal} 已全部完成`);
      if (gap.pendings.length) log(`🔒 结业还差 ${gap.pendings.length} 项考试/活动：${gap.pendings.join("、")}；不代处理，需本人完成`);
    }
    async function undoneTasks() {
      const all = [];
      const seen = /* @__PURE__ */ new Set();
      for (let page = 1; page <= 50; page++) {
        const [code, body] = await api2.req("GET", API.TASKS, { params: { page, pageSize: 500, status: "", filterAuthExam: 1 } });
        if (code !== 200 || !body) throw new Error(`\u4EFB\u52A1\u5217\u8868\u8BF7\u6C42\u5931\u8D25 (HTTP ${code})`);
        const items = body.items || [];
        const before = all.length;
        for (const t of items) if (!seen.has(t.id)) {
          seen.add(t.id);
          all.push(t);
        }
        if (!items.length) break;
        if (page > 1 && all.length === before) break;
        if (body.total && all.length >= Number(body.total)) break;
      }
      const kept = taskFilter(all);
      // 被过滤掉的任务给出原因，否则像「专卖学习」这类 businessType 不在 [1,2] 的任务会被静默丢弃，无从核对
      const dropped = all.filter((t) => !kept.includes(t));
      if (dropped.length) {
        const reasons = dropped.slice(0, 10).map((t) => {
          const why = [];
          if (![1, 2].includes(t.status)) why.push("状态异常");
          if (![1, 2].includes(t.businessType)) why.push("非课程任务");
          if (DONE.has(t.finishStatus)) why.push("已完成");
          if (t.expired) why.push("过期");
          if (t.sourceForm === 0 || t.isRequired === 0) why.push("选修");
          return `${String(t.name || "").slice(0, 16)}(${why.join("/") || "未知"})`;
        });
        log(`跳过 ${dropped.length} 个任务：${reasons.join("；")}${dropped.length > 10 ? " …" : ""}`);
      }
      return kept;
    }
    async function sections(courseId, versionId, register) {
      const [code, body] = await api2.req("GET", API.CHAPTERS, { params: { courseId, versionId, isRegister: register } });
      if (code !== 200 || !Array.isArray(body)) throw new Error(`\u7AE0\u8282\u5217\u8868\u8BF7\u6C42\u5931\u8D25 (HTTP ${code})`);
      const out = [];
      for (const ch of body) {
        for (const sec of ch.courseChapterSections || []) {
          const p = sec.progress || {};
          out.push({
            id: sec.referenceId,
            rid: sec.resourceId,
            name: sec.sectionName || sec.name || "",
            type: sec.sectionType,
            required: Number(sec.required ?? sec.isRequired ?? 1),
            finish: p.finishStatus ?? 0,
            studied: p.studyTotalTime || 0
          });
        }
      }
      return out;
    }
    async function openCourse(courseId) {
      const [code, det] = await api2.req("POST", API.REGISTER, { data: { courseId } });
      if (code !== 200 || typeof det !== "object" || !det) return openLibraryCourse(courseId);
      state2.versionId = det.versionId || "";
      state2.isRegister = !!det.register;
      return [det, await sections(courseId, det.versionId || "", det.register || false), false];
    }
    async function openLibraryCourse(courseId) {
      await api2.req("POST", API.REGISTER_STUDY, { data: { courseId, type: 1, isRequired: 0 } });
      state2.versionId = "";
      state2.isRegister = false;
      const [infoCode, det] = await api2.req("GET", `${API.INFO}/${courseId}`, { params: { source: 1, type: 1 } });
      if (infoCode !== 200 || !det) throw new Error(`\u8BFE\u7A0B\u4FE1\u606F\u8BF7\u6C42\u5931\u8D25 (HTTP ${infoCode})`);
      const secs = [];
      const map = { pdf: 1, image: 2, url: 3, scorm: 4, mp3: 5, mp4: 6, epub: 7, task: 8, exam: 9, other: 10, survey: 12, assessment: 13, kj: 15 };
      for (const ch of det && det.courseChapters || []) {
        for (const sec of ch.courseChapterSections || []) {
          const ft = String(sec.fileType || "").toLowerCase();
          secs.push({ id: sec.id, rid: sec.attachmentId, name: sec.name || sec.sectionName || "", type: map[ft] ?? 0, finish: 0, studied: 0 });
        }
      }
      return [Object.assign(det || {}, { _library: true }), secs, true];
    }
    async function startProgress(sectionId, backdateS, clientType) {
      const [code, body] = await api2.req("GET", `${API.START}/${sectionId}`, { params: buildStartParams(backdateS, clientType) });
      if (code !== 200 || !body || !body.id) return { ok: false, logId: null, rem: null, reason: `start-progress \u5931\u8D25 (HTTP ${code})` };
      return { ok: true, logId: body.id, rem: parseRemaining(body.remainingTime) };
    }
    async function progressUpdate(courseId) {
      await api2.req("POST", API.PROGRESS_UPD, { data: { encrypt: "false", courseId } });
    }
    async function syncSections(courseId, secs) {
      const ids = (secs || []).map((s) => s.rid).filter(Boolean).map(String).join(",");
      if (!ids) return false;
      try {
        const [code] = await api2.req("POST", API.SECTION_PROGRESS, { data: { courseId, resourceIds: ids } });
        return code === 200;
      } catch (e) {
        if (e && e.auth) throw e;
        log("[\u540C\u6B65] \u5C0F\u8282\u8FDB\u5EA6\u540C\u6B65\u5931\u8D25: " + (e && e.message || e));
        return false;
      }
    }
    async function courseFinish(courseId) {
      if (!courseId) return null;
      try {
        const [code, rows] = await api2.req("GET", API.COURSE_INFO, { params: { ids: courseId } });
        if (code !== 200 || !Array.isArray(rows) || !rows.length) return null;
        return Number(rows[0].finishStatus) || 0;
      } catch (e) {
        if (e && e.auth) throw e;
        return null;
      }
    }
    async function repairNestedRegression(courseId) {
      let fresh = null;
      try { fresh = await sections(courseId, state2.versionId, state2.isRegister); } catch { return 0; }
      const bad = (fresh || []).filter((s) => s.type === NESTED && !DONE.has(s.finish) && s.rid);
      for (const sec of bad) {
        log("[\u590D\u6838] \u5173\u8054\u8BFE\u7A0B\u7236\u5C0F\u8282\u56DE\u9000\uFF0C\u91CD\u65B0\u7ED3\u7B97");
        await settleNested(courseId, sec.rid, sec.id);
      }
      return bad.length;
    }
    async function waitCourseFinish(courseId, secs, timeoutMs, intervalMs) {
      const limit = Math.max(0, Number(timeoutMs) || 0);
      const gap = Math.max(100, Number(intervalMs) || 1000);
      const t0 = Date.now();
      let streak = 0, finish = null, sawDone = false;
      for (;;) {
        if (state2.stopFlag) return { ok: false, stopped: true, finish };
        finish = await courseFinish(courseId);
        if (DONE.has(finish)) { streak += 1; sawDone = true; }
        else {
          streak = 0;
          if (sawDone) {
            log("[\u590D\u6838] \u8BFE\u7A0B\u5B8C\u6210\u6001\u56DE\u9000\uFF0C\u91CD\u65B0\u540C\u6B65\u5C0F\u8282\u8FDB\u5EA6");
            await syncSections(courseId, secs);
            await progressUpdate(courseId);
            sawDone = false;
          }
        }
        if (streak >= 2) return { ok: true, finish, waited: Date.now() - t0 };
        if (Date.now() - t0 >= limit) return { ok: false, finish, timedOut: true, waited: Date.now() - t0 };
        await sleep(gap);
      }
    }
    async function classFinish(classId) {
      if (!classId) return null;
      try {
        const [code, body] = await api2.req("GET", API.CLASS_STATUS, { params: { page: 1, pageSize: 50 } });
        if (code !== 200 || !body || !Array.isArray(body.items)) return null;
        const row = body.items.find((it) => String(it.classId) === String(classId));
        return row ? Number(row.graduateStatus) || 0 : null;
      } catch (e) {
        if (e && e.auth) throw e;
        return null;
      }
    }
    async function waitClassFinish(classId, timeoutMs, intervalMs) {
      const limit = Math.max(0, Number(timeoutMs) || 0);
      const gap = Math.max(100, Number(intervalMs) || 1000);
      const t0 = Date.now();
      let streak = 0, finish = null;
      for (;;) {
        if (state2.stopFlag) return { ok: false, stopped: true, finish };
        finish = await classFinish(classId);
        if ([3, 4].includes(Number(finish))) streak += 1;
        else streak = 0;
        if (streak >= 2) return { ok: true, finish, waited: Date.now() - t0 };
        if (Date.now() - t0 >= limit) return { ok: false, finish, timedOut: true, waited: Date.now() - t0 };
        await sleep(gap);
      }
    }
    async function settleNested(parentId, childId, sectionId, tries = 4) {
      await api2.req("POST", API.SECTION_PROGRESS, { data: { courseId: parentId, resourceIds: childId } });
      for (let i = 0; i < tries; i++) {
        if (state2.stopFlag) return false;
        const sp = await startProgress(sectionId, 300, 1);
        if (sp.ok) {
          const [, body] = await api2.req("POST", API.DOC, { data: { encrypt: "false", logId: sp.logId, lessonLocation: 999 } });
          if (body && DONE.has(body.finishStatus)) return true;
        }
        await sleep(rand(2500, 4e3));
      }
      const [, rows] = await api2.req("POST", API.SECTION_PROGRESS, { data: { courseId: parentId, resourceIds: childId } });
      return Array.isArray(rows) && rows.length ? DONE.has(rows[0].finishStatus) : false;
    }
    async function doSection(sec, { depth = 0, courseId, library = false } = {}) {
      if (SKIP.has(sec.type)) {
        const human = [9, 12, 13].includes(sec.type);
        return [false, `${TYPE_NAME[sec.type] || sec.type} ${human ? "\u9700\u771F\u5B9E\u4F5C\u7B54" : "\u6682\u65E0\u4E0A\u62A5\u534F\u8BAE"}, \u8DF3\u8FC7`];
      }
      if (DONE.has(sec.finish)) return [true, "\u5DF2\u5B8C\u6210, \u8DF3\u8FC7"];
      if (MEDIA.has(sec.type) && playSection2) {
        state2.section = sec.name;
        return await playSection2(sec, { courseId, depth });
      }
      if (playDoc2 && sec.type !== NESTED) {
        state2.section = sec.name;
        return await playDoc2(sec, { courseId, depth });
      }
      if (sec.type === NESTED) {
        if (depth >= 2) return [false, "\u5D4C\u5957\u8FC7\u6DF1, \u8DF3\u8FC7"];
        const parentCourse = state2.course;
        const parentVid = state2.versionId, parentReg = state2.isRegister;
        log(`\u21B3 \u5173\u8054\u8BFE\u7A0B ${sec.rid}`);
        const [done, total2, childConfirmed] = await runCourse(sec.rid, depth + 1);
        state2.course = parentCourse;
        state2.versionId = parentVid;
        state2.isRegister = parentReg;
        if (done < total2) return [false, `\u5B50\u8BFE\u7A0B\u672A\u5B8C\u6210 ${done}/${total2}`];
        if (childConfirmed === false) return [false, "\u5B50\u8BFE\u7A0B\u5C0F\u8282\u5DF2\u5B8C\u6210, \u8BFE\u7A0B\u5C42\u5C1A\u672A\u6C47\u603B"];
        const settled = settleWith2 ? await settleWith2(courseId, sec.rid, sec.id) : await settleNested(courseId, sec.rid, sec.id);
        return [settled, settled ? "\u5B50\u8BFE\u7A0B\u5B8C\u6210, \u7236\u8BB0\u5F55\u5DF2\u7ED3\u7B97" : "\u5B50\u8BFE\u7A0B\u5B8C\u6210, \u7236\u8BB0\u5F55\u7ED3\u7B97\u672A\u786E\u8BA4(\u7A0D\u540E\u590D\u6838)"];
      }
      const step0 = config2.getStep();
      const secT0 = Date.now();
      let total = null, submitted = 0, prevRem = null, stuck = 0, maxRounds = 0, conflicts = 0;
      // 课程库（library）上报需要 singleMark（课程学习会话标识，可复用非每次随机）：首次生成后缓存在 state
      const singleMark = library ? state2.libraryUuid || (state2.libraryUuid = genUuid()) : null;
      for (let i = 0; ; i++) {
        if (state2.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
        if (maxRounds && i >= maxRounds) return [false, `\u8F6E\u6B21\u7528\u5B8C (\u5DF2\u63D0\u4EA4 ${submitted}s)`];
        state2.round = i + 1;
        // 记录本轮起点：本轮网络耗时要从等待里扣掉，否则节奏不是 1:1（越慢的网络睡得越久）
        const roundStart = Date.now();
        const sp = await startProgress(sec.id, config2.backdateS(step0), library ? 0 : 1);
        if (!sp.ok) return [false, sp.reason];
        const logId = sp.logId;
        if (sp.rem.kind === "missing") {
          const progress = submitted || Number(sec.studied) || 0;
          return progress ? [true, `\u5B8C\u6210\uFF08\u5DF2\u4E0A\u62A5 ${progress}s\uFF0C\u65E0\u5269\u4F59\u65F6\u957F\uFF09`] : [false, "start-progress \u65E0 remainingTime \u5B57\u6BB5"];
        }
        if (sp.rem.kind === "invalid") return [false, `remainingTime \u5F02\u5E38: ${String(sp.rem.value)}`];
        const rem = sp.rem.value;
        if (rem <= 0) {
          if (submitted || sec.studied) return [true, `\u65F6\u957F\u5DF2\u7528\u5B8C\uFF08\u5171 ${submitted}s\uFF09`];
          return [true, "\u8BE5\u5C0F\u8282\u65E0\u5269\u4F59\u65F6\u957F"];
        }
        if (prevRem !== null && rem >= prevRem) {
          stuck += 1;
          if (stuck >= 2) throw new QuotaExhausted(`\u5269\u4F59\u65F6\u957F\u672A\u4E0B\u964D (${prevRem}\u2192${rem}) \u2014\u2014 \u5224\u5B9A\u5F53\u65E5\u5B66\u65F6\u914D\u989D\u5DF2\u6EE1`);
        } else stuck = 0;
        prevRem = rem;
        if (total === null) {
          total = rem + (Number(sec.studied) || 0);
          maxRounds = computeMaxRounds(total, step0, config2.roundsSlack);
        }
        // rem<1 的碎秒向上取整为 1s：studyTime=0 的上报会被平台忽略
        const step = Math.min(step0, Math.max(1, rem), API.MAX_STEP);
        const isMedia = MEDIA.has(sec.type);
        // 平台只在 flush=true 的终报后把小节 finishStatus 翻成已完成（与快刷同一机制）
        const isFinal = rem - step <= 0;
        const reportFields = isMedia ? { logId, studyTime: Math.trunc(step), lessonLocation: Math.trunc(Math.min(total, total - rem + step)), resourceTotalTime: Math.trunc(total) } : { logId, lessonLocation: 999 };
        if (!library && isMedia) reportFields.flush = isFinal ? "true" : "false";
        const [code, body] = await api2.req("POST", isMedia ? API.VIDEO : API.DOC, { data: buildReportData(library, reportFields, singleMark) });
        const rep = normalizeReport(code, body);
        if (rep.status === "conflict") {
          conflicts += 1;
          if (conflicts > 20) return [false, "\u5E76\u53D1\u51B2\u7A81(40909)\u91CD\u8BD5\u8FC7\u591A, \u5DF2\u653E\u5F03\u8BE5\u5C0F\u8282"];
          i -= 1;
          await sleep(Math.min(1e3 * conflicts, 5e3));
          continue;
        }
        if (rep.status !== "ok") return [false, rep.reason];
        conflicts = 0;
        submitted += step;
        state2.submitted = submitted;
        // 每日配额提醒用实际提交秒数累计（任务 duration 多数为空，不能只靠估时）
        state2.daySubmitted = (Number(state2.daySubmitted) || 0) + step;
        if (state2.daySubmitted > 24 * 3600 && !state2.dayQuotaNotified) {
          state2.dayQuotaNotified = true;
          log("\u26A0 \u4ECA\u65E5\u5DF2\u63D0\u4EA4\u8D85\u8FC7 24 \u5B66\u65F6\uFF08\u5E73\u53F0\u6BCF\u65E5\u914D\u989D\uFF09: \u5269\u4F59\u4EFB\u52A1\u8BF7\u660E\u5929\u7EE7\u7EED");
        }
        setSectionProgress(submitted, total, secT0, depth);
        if (courseId) await progressUpdate(courseId);
        ui();
        await sleep(Math.max(0, config2.roundSleepMs(step) - (Date.now() - roundStart)));
      }
    }
    async function runCourse(courseId, depth = 0, preDet = null) {
      const managed = !state2.running;
      if (managed) {
        state2.running = true;
        state2.stopFlag = false;
      }
      try {
        return await runCourseInner(courseId, depth, preDet);
      } finally {
        if (managed) state2.running = false;
      }
    }
    async function runCourseInner(courseId, depth = 0, preDet = null) {
      if (config2.canStart && !config2.canStart()) {
        log(`\u26D4 \u68C0\u6D4B\u5230\u5176\u4ED6\u6807\u7B7E\u9875\u6B63\u5728\u5B66\u4E60, \u8DF3\u8FC7\u300C${String(courseId).slice(0, 8)}\u2026\u300D(\u9632\u591A\u5F00)`);
        return [0, 1];
      }
      let det, secs, library;
      if (preDet) {
        // 预扫描已注册过：复用注册结果，省一次 register/info 往返；章节重新拉取（finish 可能已变）
        // 与 openCourse 保持一致：缺 versionId 时回落空串（toParams 会丢掉 undefined，视图会跟着变）
        state2.versionId = preDet.versionId || "";
        state2.isRegister = !!preDet.register;
        det = preDet;
        library = false;
        secs = await sections(courseId, preDet.versionId || "", preDet.register || false);
      } else {
        [det, secs, library] = await openCourse(courseId);
      }
      const name = det && det.name || courseId;
      state2.course = name;
      log(`===== ${name} =====`);
      const todo = secs.filter((s) => !DONE.has(s.finish));
      const countable = todo.filter((s) => !SKIP.has(s.type)).length;
      // 进度连续性：分母用全部可完成小节、分子预置已完成数——
      // 暂停后继续学习时面板从上次位置接续，而不是对「剩余工作」从 0 重算
      const countableAll = secs.filter((s) => !SKIP.has(s.type)).length;
      const doneCountable = countableAll - countable;
      if (depth === 0) {
        resetCourseProgress(countableAll);
        state2.prog.secDone = doneCountable;
      } else if (state2.prog) {
        state2.prog.nestedDone = doneCountable;
        state2.prog.nestedTotal = countableAll;
      }
      ui();
      log(`\u5C0F\u8282 ${secs.length} \u4E2A, \u5F85\u5904\u7406 ${todo.length}`);
      if (!secs.length) {
        log("\u26A0 \u7AE0\u8282\u5217\u8868\u4E3A\u7A7A(\u63A5\u53E3\u5F02\u5E38\u6216\u8BFE\u7A0B\u65E0\u5C0F\u8282), \u6309\u672A\u5B8C\u6210\u5904\u7406");
        return [0, 1];
      }
      let ok = 0, skipped = 0;
      for (let i = 0; i < todo.length; i++) {
        if (state2.stopFlag) break;
        const sec = todo[i];
        state2.section = `${i + 1}/${todo.length} (${TYPE_NAME[sec.type] || sec.type}) ${String(sec.name).slice(0, 30)}`;
        state2.round = 0;
        state2.submitted = 0;
        ui();
        log(`[${i + 1}/${todo.length}] ${state2.section}`);
        try {
          const [good, msg] = await doSection(sec, { depth, courseId, library });
          if (good) {
            ok += 1;
            if (state2.prog) {
              if (depth === 0) {
                state2.prog.secDone += 1;
                state2.prog.curFrac = 0;
                state2.prog.etaMs = null;
              } else {
                state2.prog.nestedDone = (Number(state2.prog.nestedDone) || 0) + 1;
              }
            }
          } else if (SKIP.has(sec.type)) skipped += 1;
          log(`   \u2192 ${msg}`);
          ui();
        } catch (e) {
          if (e instanceof QuotaExhausted) {
            if (depth === 0) log("[\u914D\u989D] " + e.message + ", \u7EC8\u6B62\u5168\u90E8");
            throw e;
          }
          if (e.auth) throw e;
          log(`   \u2717 ${e.message}`);
        }
      }
      const total = todo.length - skipped;
      const allDone = ok === total && !state2.stopFlag;
      let confirmed = true;
      if (allDone && secs.length) {
        const rawWait = typeof config2.waitFinishMs === "function" ? config2.waitFinishMs() : config2.waitFinishMs;
        const waitMs = Math.max(0, Number(rawWait) || 0);
        const rawGap = typeof config2.waitFinishIntervalMs === "function" ? config2.waitFinishIntervalMs() : config2.waitFinishIntervalMs;
        if (waitMs > 0) {
          confirmed = false;
          await repairNestedRegression(courseId);
          await syncSections(courseId, secs);
          await progressUpdate(courseId);
          const w = await waitCourseFinish(courseId, secs, waitMs, rawGap);
          confirmed = !!w.ok;
          if (w.ok) log("[\u590D\u6838] \u5E73\u53F0\u5DF2\u5B8C\u6210\u6C47\u603B\uFF08\u8BFE\u7A0B\u5C0F\u8282\u4E0E\u8BFE\u7A0B\u5C42\u5747\u5DF2\u786E\u8BA4\uFF09");
          else if (w.stopped) log("[\u590D\u6838] \u5DF2\u505C\u6B62\u7B49\u5F85\u5E73\u53F0\u6C47\u603B");
          else log(`[\u590D\u6838] \u5E73\u53F0\u5C1A\u672A\u6C47\u603B\uFF08\u5DF2\u7B49 ${Math.round((w.waited || 0) / 1000)}s\uFF09\uFF1B\u5C0F\u8282\u5DF2\u5B8C\u6210\uFF0C\u8BF7\u7A0D\u540E\u5237\u65B0\u590D\u6838\uFF0C\u4E0D\u5FC5\u91CD\u65B0\u5B66\u4E60\uFF1B\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\u7EA6 15\u201320 \u5206\u949F\uFF0C\u5C5E\u6B63\u5E38`);
        }
      }
      return [ok, total, confirmed];
    }
    // 预扫描：逐门课程拉章节列表，把目标分成「必修未完成 / 选修未完成 / 已学完待结算」三档。
    // 用于快速锁定必修未完成的课程与小节，并把它们排到最前面先学。
    async function scanTargets(targets) {
      const locked = [];
      const settled = [];
      const failed = [];
      for (const t of targets) {
        if (state2.stopFlag) break;
        try {
          const [scanDet, scanSecs, scanLib] = await openCourse(t.businessId);
          const secs = scanSecs;
          if (!scanLib) t._scanDet = scanDet; // 学习阶段复用注册结果，省一次 register/info 往返
          if (!secs.length) {
            failed.push(t);
            continue;
          }
          const undone = secs.filter((s) => !DONE.has(s.finish));
          if (!undone.length) {
            settled.push(t);
            continue;
          }
          const reqUndone = undone.filter((s) => s.required === 1).length;
          locked.push({ t, reqUndone, optUndone: undone.length - reqUndone });
        } catch (e) {
          if (e instanceof QuotaExhausted || e instanceof StudyNotCredited || (e && e.auth)) throw e;
          failed.push(t);
        }
      }
      return { locked, settled, failed };
    }
    async function runAll() {
      const owner = lock2 ? lock2.lockOwner() : "";
      if (owner || state2.running) {
        log(`\u2717 ${owner || "\u5F53\u524D\u4EFB\u52A1"}\u6B63\u5728\u8FD0\u884C, \u8BF7\u5148\u505C\u6B62\u5B83`);
        return { quotaHit: false, ok: false, authFailed: false };
      }
      if (lock2) lock2.acquire();
      state2.running = true;
      state2.stopFlag = false;
      // 平台按端单会话（enableUnique=1）：手动点课学习会另起会话，把脚本令牌顶下线（401 风暴）
      log("⚠ 运行中别在其它标签页或 App 学同一门课：平台只认一个登录端，会把脚本顶下线。");
      ui();
      let failCount = 0, quotaHit = false, pendingCount = 0;
      const classId = currentClass2 ? currentClass2() : "";
      const bid = currentBid2();
      const mode = classId ? "class" : bid ? "course" : "tasks";
      state2.prog = { secDone: 0, secTotal: 0, curFrac: 0, coursesDone: 0, coursesTotal: 0, sectionSec: 0, sectionTotalSec: 0, nestedDone: 0, nestedTotal: 0, etaMs: null };
      ui();
      try {
        if (classId) {
          log("\u5F53\u524D\u4E3A\u73ED\u7EA7\u8BE6\u60C5\u9875 \u2192 \u5C55\u5F00\u73ED\u7EA7\u5728\u7EBF\u8BFE\u7A0B");
          try {
            const liveN = await classActivities(classId);
            const cids = await classCourses(classId);
            log(`\u73ED\u7EA7\u300C${String(classId).slice(0, 8)}\u2026\u300D\u5C55\u5F00\u4E3A\u5728\u7EBF\u8BFE\u7A0B ${cids.length} \u95E8${liveN ? `, \u76F4\u64AD/\u6D3B\u52A8 ${liveN} \u573A\u9700\u6309\u65F6\u53C2\u52A0, \u4E0D\u4EE3\u5904\u7406` : ""}`);
            logClassGap(await classGap(classId));
            state2.prog.coursesTotal = cids.length;
            ui();
            if (!cids.length) log("\u73ED\u7EA7\u6CA1\u6709\u5728\u7EBF\u8BFE\u7A0B");
            for (const cid of cids) {
              if (state2.stopFlag) break;
              try {
                const [ok, total, confirmed] = await runCourse(cid);
                if (ok < total) {
                  failCount += 1;
                  log(`⚠ \u8BFE\u7A0B ${String(cid).slice(0, 8)}\uFF1A\u5B8C\u6210 ${ok}/${total}`);
                } else if (confirmed === false) {
                  pendingCount += 1;
                  log(`\u23F3 \u8BFE\u7A0B ${String(cid).slice(0, 8)}\uFF1A\u5C0F\u8282\u5DF2\u5B8C\u6210\uFF0C\u8BFE\u7A0B\u5C42\u5C1A\u672A\u6C47\u603B\uFF08\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\uFF0C\u5C5E\u6B63\u5E38\uFF09`);
                }
              } catch (e) {
                if (e instanceof QuotaExhausted) { quotaHit = true; break; }
                if (e.auth) throw e;
                failCount += 1;
                log(`\u2717 \u8BFE\u7A0B\u5931\u8D25: ${e.message}`);
              }
              state2.prog.coursesDone += 1;
              if (state2.prog.coursesTotal > 1 && state2.prog.coursesDone < state2.prog.coursesTotal) {
                state2.prog.secDone = 0; state2.prog.secTotal = 0; state2.prog.curFrac = 0;
                state2.prog.sectionSec = 0; state2.prog.sectionTotalSec = 0; state2.prog.etaMs = null;
              }
              ui();
              await sleep(config2.taskGapMs());
            }
            if (!state2.stopFlag && !quotaHit && failCount === 0 && cids.length) {
              const rawWait = typeof config2.waitFinishMs === "function" ? config2.waitFinishMs() : config2.waitFinishMs;
              const waitMs = Math.max(0, Number(rawWait) || 0);
              const rawGap = typeof config2.waitFinishIntervalMs === "function" ? config2.waitFinishIntervalMs() : config2.waitFinishIntervalMs;
              const w = await waitClassFinish(classId, waitMs, rawGap);
              if (w.ok) log("[\u590D\u6838] \u73ED\u7EA7\u5DF2\u7ED3\u4E1A");
              else { pendingCount += 1; log("\u23F3 \u73ED\u7EA7\u5728\u7EBF\u8BFE\u7A0B\u5DF2\u5B8C\u6210\uFF0C\u4F46\u5E73\u53F0\u5C1A\u672A\u7ED3\u4E1A\uFF1B\u7A0D\u540E\u5237\u65B0\u590D\u6838\uFF0C\u4E0D\u5FC5\u91CD\u65B0\u5B66\u4E60\uFF08\u7ED3\u4E1A\u7531\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\uFF0C\u5C5E\u6B63\u5E38\uFF09"); }
            }
          } catch (e) {
            if (e instanceof QuotaExhausted) quotaHit = true;
            else if (e.auth) throw e;
            else { failCount += 1; log(`\u2717 \u73ED\u7EA7\u5904\u7406\u5931\u8D25: ${e.message}`); }
          }
        } else if (bid) {
          log(`\u5F53\u524D\u4E3A\u8BFE\u7A0B/\u4E13\u9898\u9875 \u2192 ${config2.coursePageLabel}`);
          try {
            const [ok, total, confirmed] = await runCourse(bid);
            if (state2.stopFlag) log(`■ 已停止：完成 ${ok}/${total}`);
            else if (ok < total) {
              failCount += 1;
              log(`⚠ 有 ${total - ok} 项未完成（${ok}/${total}）`);
            }
            else if (confirmed === false) {
              pendingCount += 1;
              log("\u23F3 \u5C0F\u8282\u5DF2\u5B8C\u6210\uFF0C\u8BFE\u7A0B\u5C42\u5C1A\u672A\u6C47\u603B\uFF08\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\uFF0C\u5C5E\u6B63\u5E38\uFF09\uFF1B\u7A0D\u540E\u5237\u65B0\u590D\u6838\uFF0C\u4E0D\u5FC5\u91CD\u65B0\u5B66\u4E60");
            }
          } catch (e) {
            if (e instanceof QuotaExhausted) quotaHit = true;
            else if (e.auth) throw e;
            else {
              failCount += 1;
              log(`\u2717 \u8BFE\u7A0B\u5931\u8D25: ${e.message}`);
            }
          }
        } else {
          const tasks = await undoneTasks();
          // 班级任务（businessType 5，如专卖学习培训班）展开为在线课程列表；直播/活动不处理
          let targets = [];
          for (const t of tasks) {
            if (t.businessType !== 5) {
              targets.push(t);
              continue;
            }
            const liveN = await classActivities(t.businessId);
            const cids = await classCourses(t.businessId);
            log(`班级「${String(t.name || "").slice(0, 20)}」展开为在线课程 ${cids.length} 门${liveN ? `, 直播/活动 ${liveN} 场需按时参加, 不代处理` : ""}`);
            logClassGap(await classGap(t.businessId));
            for (const cid of cids) targets.push({ businessId: cid, name: t.name });
          }
          // 预扫描：快速锁定必修未完成的课程/小节，排到最前先学；已学完待结算的殿后
          const seenBid = new Set();
          targets = targets.filter((t) => seenBid.has(String(t.businessId)) ? false : (seenBid.add(String(t.businessId)), true));
          log(`🔍 预扫描 ${targets.length} 门课程，锁定必修未完成…`);
          const scan = await scanTargets(targets);
          const reqCourses = scan.locked.filter((x) => x.reqUndone > 0).length;
          const reqSecs = scan.locked.reduce((n, x) => n + x.reqUndone, 0);
          const optSecs = scan.locked.reduce((n, x) => n + x.optUndone, 0);
          if (reqSecs) log(`🔒 锁定必修未完成：${reqCourses} 门课程 / ${reqSecs} 个必修小节${optSecs ? `，另有 ${optSecs} 个选修小节` : ""}`);
          else log(`没有必修未完成的小节${optSecs ? `（选修 ${optSecs} 个）` : ""}`);
          if (scan.settled.length) log(`⏳ ${scan.settled.length} 门课程小节已全部学完，课程层尚未结算；照常复核`);
          if (scan.failed.length) log(`⚠ ${scan.failed.length} 门课程预扫描失败，仍会逐课尝试`);
          targets = [
            ...scan.locked.filter((x) => x.reqUndone > 0).map((x) => x.t),
            ...scan.locked.filter((x) => x.reqUndone === 0).map((x) => x.t),
            ...scan.settled.map((t) => t),
            ...scan.failed.map((t) => t),
          ];
          // 平台单日学时配额 24 学时：任务估时超过就提前提示，今天学不完的明天继续
          const estSec = targets.reduce((n, t) => n + (Number(t.duration) > 0 ? Number(t.duration) : 0), 0);
          if (estSec > 24 * 3600) {
            log(`⚠ 待学任务约 ${(estSec / 3600).toFixed(1)} 学时，超过平台每日 24 学时上限：今天学不完的明天继续`);
          }
          state2.prog.coursesTotal = targets.length;
          ui();
          log(`\u5F53\u524D\u4E0D\u662F\u8BFE\u7A0B/\u4E13\u9898\u9875 \u2192 \u6267\u884C\u4E2A\u4EBA\u5B66\u4E60\u4EFB\u52A1: \u672A\u5B8C\u6210 ${targets.length} \u95E8`);
          if (!targets.length) log("没有待学任务");
          for (const t of targets) {
            if (state2.stopFlag) {
              log("\u5DF2\u505C\u6B62");
              break;
            }
            try {
              const [ok, total, confirmed] = await runCourse(t.businessId, 0, t._scanDet);
              if (ok < total) {
                failCount += 1;
                log(`⚠ ${String(t.name || "").slice(0, 20)}：完成 ${ok}/${total}`);
              }
              else if (confirmed === false) {
                pendingCount += 1;
                log(`\u23F3 ${String(t.name || "").slice(0, 20)}\uFF1A\u5C0F\u8282\u5DF2\u5B8C\u6210\uFF0C\u8BFE\u7A0B\u5C42\u5C1A\u672A\u6C47\u603B\uFF08\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\uFF0C\u5C5E\u6B63\u5E38\uFF09`);
              }
            } catch (e) {
              if (e instanceof QuotaExhausted) {
                quotaHit = true;
                break;
              }
              if (e.auth) throw e;
              failCount += 1;
              log(`\u2717 \u8BFE\u7A0B\u5931\u8D25: ${e.message}`);
            }
            state2.prog.coursesDone += 1;
            if (state2.prog.coursesTotal > 1 && state2.prog.coursesDone < state2.prog.coursesTotal) {
              state2.prog.secDone = 0;
              state2.prog.secTotal = 0;
              state2.prog.curFrac = 0;
              state2.prog.sectionSec = 0;
              state2.prog.sectionTotalSec = 0;
              state2.prog.etaMs = null;
            }
            ui();
            await sleep(config2.taskGapMs());
          }
        }
        if (quotaHit) log("⚠ 今日 24 学时已到上限，已停止；明天再试");
        else if (pendingCount) log(`\u23F3 ${pendingCount} \u95E8\u8BFE\u7A0B\u5C0F\u8282\u5DF2\u5B8C\u6210\uFF0C\u5E73\u53F0\u5C1A\u672A\u6C47\u603B\uFF1B\u7A0D\u540E\u5237\u65B0\u590D\u6838\uFF0C\u4E0D\u5FC5\u91CD\u65B0\u5B66\u4E60\uFF08\u5E73\u53F0\u5EF6\u65F6\u6C47\u603B\uFF0C\u5C5E\u6B63\u5E38\uFF09`);
        else if (!state2.stopFlag) {
          if (mode === "course") log(failCount ? `\u26A0 \u672C\u8BFE\u7A0B/\u4E13\u9898\u5904\u7406\u5B8C\u6BD5 (\u5931\u8D25 ${failCount} \u5904)` : "\u2705 \u672C\u8BFE\u7A0B/\u4E13\u9898\u5904\u7406\u5B8C\u6BD5");
          else log(failCount ? `\u26A0 \u5168\u90E8\u4EFB\u52A1\u5904\u7406\u5B8C\u6BD5 (\u5931\u8D25 ${failCount} \u95E8)` : "\u2705 \u5168\u90E8\u4EFB\u52A1\u5904\u7406\u5B8C\u6BD5");
        }
        return { quotaHit, pending: pendingCount > 0, ok: !quotaHit && !state2.stopFlag && failCount === 0 && pendingCount === 0, authFailed: false };
      } catch (e) {
        log(`\u2717 ${e.message}`);
        return { quotaHit, pending: false, ok: false, authFailed: !!(e && e.auth) };
      } finally {
        state2.running = false;
        state2.failed = failCount;
        state2.course = "";
        state2.section = "";
        if (lock2) lock2.release();
        ui();
      }
    }
    return { undoneTasks, sections, openCourse, startProgress, settleNested, doSection, runCourse, runAll };
  }

  // src/lock.js
  function createLock(kind, win = globalThis) {
    const MY = `${kind}#${Math.random().toString(36).slice(2, 8)}`;
    const other = kind === "fast" ? "realtime" : "fast";
    const lockOwner = () => {
      const cur = win.__MOOC_US_LOCK;
      if (!cur || cur === MY) return "";
      return String(cur).startsWith(other) ? "\u53E6\u4E00\u4E2A\u811A\u672C" : "\u53E6\u4E00\u6761\u4EFB\u52A1";
    };
    const acquire = () => {
      win.__MOOC_US_LOCK = MY;
    };
    const release = () => {
      if (win.__MOOC_US_LOCK === MY) win.__MOOC_US_LOCK = null;
    };
    return { MY, lockOwner, acquire, release };
  }

  // src/guard.js
  var KEY2 = "__MOOC_US_SESSION__";
  var mem = /* @__PURE__ */ new Map();
  function createSessionGuard(gm2, { ttlMs = 45e3, now = () => Date.now() } = {}) {
    const read = () => {
      if (!gm2) return mem.get(KEY2) || null;
      try {
        return JSON.parse(gm2.getValue(KEY2) || "null");
      } catch {
        return null;
      }
    };
    const write = (v) => {
      if (!gm2) {
        if (v) mem.set(KEY2, v);
        else mem.delete(KEY2);
        return;
      }
      if (v) gm2.setValue(KEY2, JSON.stringify(v));
      else gm2.deleteValue(KEY2);
    };
    return {
      // 占住会话; 已被其他 owner 占用且未过期时返回 false
      hold(owner) {
        const cur = read();
        if (cur && cur.owner !== owner && now() - cur.ts < ttlMs) return false;
        write({ owner, ts: now() });
        const back = read();
        return !!(back && back.owner === owner);
      },
      held(owner) {
        const cur = read();
        return !!(cur && now() - cur.ts < ttlMs && (owner ? cur.owner !== owner : true));
      },
      release(owner) {
        const cur = read();
        if (cur && cur.owner === owner) write(null);
      }
    };
  }

  // src/panel.js
  const FONT_UI = '-apple-system,BlinkMacSystemFont,"Segoe UI","Microsoft YaHei",sans-serif';
  const FONT_MONO = 'ui-monospace,SFMono-Regular,Menlo,Consolas,"Courier New",monospace';
  function panelCss(prefix) {
    const P = `#${prefix}-box`;
    return `
${P},${P} *{box-sizing:border-box}
${P}{--p-bg:#fbf8f3;--p-fg:#2a2521;--p-dim:#6e645a;--p-line:#e5ddd3;--p-header:#f2ece3;--p-log:#f6f1e9;--p-accent:#1a7f37;--p-accent-hover:#166f31;--p-accent-active:#14602b;--p-on-accent:#fff;--p-font:${FONT_UI};background:var(--p-bg);border:1px solid var(--p-line);border-radius:12px;overflow:hidden;font:13px/1.55 var(--p-font);color:var(--p-fg);caret-color:var(--p-accent);-webkit-font-smoothing:antialiased}
${P} ::selection{background:rgba(66,102,102,.18)}
${P} .${prefix}-head{padding:9px 12px;display:flex;justify-content:space-between;align-items:center;gap:8px;cursor:pointer;user-select:none;background:var(--p-header);color:var(--p-fg);border-bottom:1px solid var(--p-line)}
${P} .${prefix}-head:focus-visible{outline:2px solid var(--p-accent);outline-offset:-2px}
${P} .${prefix}-title{font-size:14px;font-weight:650;line-height:1.4;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
${P} .${prefix}-headright{display:flex;align-items:center;gap:8px;flex:0 0 auto}
${P} .${prefix}-headpct{font:600 12px/1 ${FONT_MONO};font-variant-numeric:tabular-nums;color:var(--p-accent)}
${P} .${prefix}-headstatus{display:none;max-width:150px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;font-size:12px;line-height:1.4;color:var(--p-dim);font-variant-numeric:tabular-nums}
${P}[data-collapsed="1"] .${prefix}-headstatus{display:block}
${P} .${prefix}-chev{display:block;color:var(--p-dim);transition:transform .18s ease}
${P} .${prefix}-prog{padding:12px 12px 0}
${P} .${prefix}-course{font-size:13px;font-weight:650;line-height:1.45;overflow-wrap:anywhere}
${P} .${prefix}-meta{margin-top:4px;font-size:12px;line-height:1.45;color:var(--p-dim);font-variant-numeric:tabular-nums;overflow-wrap:anywhere}
${P} #${prefix}-status{margin-top:8px;font-size:13px;line-height:1.5;color:var(--p-fg);overflow-wrap:anywhere}
${P} .${prefix}-sub{margin-top:4px;font-size:12px;line-height:1.5;color:var(--p-dim);font-variant-numeric:tabular-nums;overflow-wrap:anywhere}
${P} .${prefix}-btnwrap{padding:12px 12px 10px}
${P} #${prefix}-start{position:relative;overflow:hidden;display:flex;width:100%;align-items:center;justify-content:center;height:44px;padding:0 12px;border:0;border-radius:10px;background:var(--p-accent);color:var(--p-on-accent);font:600 13px/1 ${FONT_UI};cursor:pointer;transition:background-color .15s ease}
${P} #${prefix}-start:hover{background:var(--p-accent-hover)}
${P} #${prefix}-start:active{background:var(--p-accent-active)}
${P} #${prefix}-start:focus-visible{outline:2px solid var(--p-accent);outline-offset:2px}
${P} #${prefix}-start:disabled{background:var(--p-line);color:var(--p-dim);cursor:default}
${P} #${prefix}-start:disabled .${prefix}-track,${P} #${prefix}-start:disabled .${prefix}-fill{display:none}
${P} .${prefix}-track{position:absolute;inset:0;background:rgba(0,0,0,.28);opacity:0;transition:opacity .2s ease;pointer-events:none}
${P} .${prefix}-fill{position:absolute;left:0;top:0;bottom:0;width:0;background:var(--p-accent);transition:width .35s cubic-bezier(.22,.61,.36,1);pointer-events:none}
${P} .${prefix}-label{position:relative;z-index:1;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
${P} .${prefix}-stoplabel{display:none;position:relative;z-index:1;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
${P} #${prefix}-start[data-running="1"]:hover .${prefix}-label,${P} #${prefix}-start[data-running="1"]:focus-visible .${prefix}-label{display:none}
${P} #${prefix}-start[data-running="1"]:hover .${prefix}-stoplabel,${P} #${prefix}-start[data-running="1"]:focus-visible .${prefix}-stoplabel{display:block}
@media (hover:none){${P} #${prefix}-start[data-running="1"] .${prefix}-label{display:none}${P} #${prefix}-start[data-running="1"] .${prefix}-stoplabel{display:block}}
${P} #${prefix}-log{min-height:96px;max-height:clamp(140px,26vh,180px);overflow-y:auto;overscroll-behavior:contain;padding:8px 12px 10px;border-top:1px solid var(--p-line);background:var(--p-log);font:11px/1.65 ${FONT_MONO};color:var(--p-fg);scrollbar-color:rgba(110,100,90,.32) transparent}
${P} #${prefix}-log .${prefix}-empty{font:12px/1.6 ${FONT_UI};color:var(--p-dim);padding:2px 0}
${P} #${prefix}-log>div{display:flex;gap:6px;align-items:baseline}
${P} .${prefix}-ts{color:var(--p-dim);flex:0 0 auto;font-variant-numeric:tabular-nums}
${P} .${prefix}-tx{flex:1 1 auto;min-width:0;white-space:pre-wrap;word-break:break-word}
${P} .${prefix}-tx.is-banner{font-weight:600}
${P} #${prefix}-log::-webkit-scrollbar{width:8px}
${P} #${prefix}-log::-webkit-scrollbar-thumb{background:rgba(110,100,90,.32);border-radius:4px}
${P} #${prefix}-log::-webkit-scrollbar-thumb:hover{background:rgba(110,100,90,.48)}
${P} #${prefix}-log::-webkit-scrollbar-track{background:transparent}
${P} .${prefix}-foot{padding:6px 12px 8px;border-top:1px solid var(--p-line);background:var(--p-header);color:var(--p-dim);font:11px/1.5 ${FONT_MONO}}
@media (prefers-reduced-motion:reduce){${P} #${prefix}-start,${P} .${prefix}-fill,${P} .${prefix}-chev{transition:none}}
`;
  }
  function createPanel({
    prefix,
    title,
    fallbackColor,
    consoleTag,
    submittedWord = "已上报",
    hasToken = () => true,
    onLogin = () => {},
    state: state2,
    lockOwner,
    currentBid: currentBid2,
    gm: gm2,
    onStart
  }) {
    let box, logEl, statusEl, btnStart, btnWrap, progEl, courseEl, fillEl, trackEl, labelEl, stopEl, metaEl, subEl, headStatus, headPct;
    const pendingLogs = [];
    function appendLine(t, msg) {
      const line = document.createElement("div");
      const ts = document.createElement("span");
      ts.className = `${prefix}-ts`;
      ts.textContent = t;
      const tx = document.createElement("span");
      tx.className = `${prefix}-tx` + (/^={3,}/.test(msg) ? " is-banner" : "");
      tx.textContent = msg;
      line.appendChild(ts);
      line.appendChild(tx);
      const empty = logEl.querySelector(`.${prefix}-empty`);
      if (empty) empty.remove();
      logEl.appendChild(line);
      while (logEl.children.length > 60) logEl.removeChild(logEl.firstChild);
      logEl.scrollTop = logEl.scrollHeight;
    }
    function log(msg) {
      const t = (/* @__PURE__ */ new Date()).toLocaleTimeString("zh-CN", { hour12: false });
      if (logEl) appendLine(t, msg);
      else {
        // boot 先于 mount 时（如 tokenFromStorage 的「已捕获令牌」），暂存起来等面板挂上再补显
        pendingLogs.push([t, msg]);
        if (pendingLogs.length > 60) pendingLogs.shift();
      }
      console.log(`[${consoleTag}] ${msg}`);
    }
    function pctInfo() {
      const p = state2.prog || {};
      const secTotal = Math.max(0, Number(p.secTotal) || 0);
      const coursesTotal = Math.max(0, Number(p.coursesTotal) || 0);
      const courseFrac = secTotal ? Math.min(1, ((Number(p.secDone) || 0) + (Number(p.curFrac) || 0)) / secTotal) : 0;
      const overall = coursesTotal > 1 ? Math.min(1, ((Number(p.coursesDone) || 0) + courseFrac) / coursesTotal) : courseFrac;
      // 生活化参照按「总剩余」给：当前小节 ETA × 剩余小节数 ÷ 当前小节剩余比例。
      // 单小节时退化为原 etaMs；封顶 24h 防止无界外推。
      const eta = Math.max(0, Number(p.etaMs) || 0);
      const curFrac = Math.min(1, Math.max(0, Number(p.curFrac) || 0));
      const secLeft = Math.max(0, secTotal - (Number(p.secDone) || 0) - curFrac);
      const coursesLeft = Math.max(0, coursesTotal - (Number(p.coursesDone) || 0) - 1);
      const sectionsLeft = secLeft + coursesLeft * secTotal;
      const totalEtaMs = eta > 0
        ? Math.min(24 * 3600e3, curFrac < 1 ? eta * Math.max(1, sectionsLeft) / Math.max(0.01, 1 - curFrac) : eta)
        : 0;
      return { pct: Math.round(overall * 100), secTotal, coursesTotal, totalEtaMs };
    }
    // 生活化档位：阈值(ms) → 文案。etaSense 与迟滞共用同一张表，避免两处漂移。
    const LIFE_BANDS = [
      [0.15 * 6e4, "⚡️ 一眨眼"],
      [1 * 6e4, "💧 喝口水的功夫"],
      [5 * 6e4, "🎵 一首歌"],
      [15 * 6e4, "☕️ 一杯咖啡"],
      [45 * 6e4, "📺 一集短剧"],
      [100 * 6e4, "📺 一集电视剧"],
      [180 * 6e4, "🎬 一场电影"],
      [480 * 6e4, "🌤️ 大半天"],
      [Infinity, "😴 睡一觉"],
    ];
    function etaSense(ms) {
      const v = Math.max(0, Number(ms) || 0);
      for (const [limit, text] of LIFE_BANDS) if (v < limit) return text;
      return "睡一觉";
    }
    // 播放 ETA 每秒更新，档位在边界会来回跳；新档需连续稳定 3 秒才采纳。
    let lifeIdx = -1, lifeWant = -1, lifeWantAt = 0;
    function stableLife(ms, now = Date.now()) {
      const v = Math.max(0, Number(ms) || 0);
      const idx = v > 0 ? LIFE_BANDS.findIndex(([limit]) => v < limit) : -1;
      if (idx < 0) { lifeIdx = -1; lifeWant = -1; lifeWantAt = 0; return ""; }
      if (idx === lifeIdx) { lifeWant = -1; return LIFE_BANDS[lifeIdx][1]; }
      if (lifeIdx < 0) { lifeIdx = idx; lifeWant = -1; return etaSense(v); }
      if (idx !== lifeWant) { lifeWant = idx; lifeWantAt = now; }
      else if (now - lifeWantAt >= 3e3) { lifeIdx = idx; lifeWant = -1; return LIFE_BANDS[idx][1]; }
      return LIFE_BANDS[lifeIdx][1];
    }
    function fmtEta(ms) {
      if (!(ms > 1e3)) return "";
      const s = Math.round(ms / 1e3);
      let exact;
      if (s < 60) exact = `约 ${s} 秒`;
      else {
        const m = Math.round(s / 60);
        if (m < 60) exact = `约 ${m} 分钟`;
        else {
          const h = Math.floor(m / 60), rm = m % 60;
          exact = rm ? `约 ${h} 小时 ${rm} 分钟` : `约 ${h} 小时`;
        }
      }
      return exact;
    }
    function fmtDuration(value) {
      const s = Math.max(0, Math.trunc(Number(value) || 0));
      if (s < 60) return `${s} 秒`;
      const m = Math.floor(s / 60), r = s % 60;
      if (m < 60) return r ? `${m} 分 ${r} 秒` : `${m} 分钟`;
      const h = Math.floor(m / 60), rm = m % 60;
      return rm ? `${h} 小时 ${rm} 分钟` : `${h} 小时`;
    }
    function ui() {
      if (!statusEl) return;
      const p = state2.prog || {};
      const { pct, secTotal, coursesTotal, totalEtaMs } = pctInfo();
      const hasProg = !!(secTotal || coursesTotal);
      const loggedIn = !hasToken || hasToken();
      const otherTask = !state2.running && !!lockOwner();
      const stopping = state2.running && state2.stopFlag;
      const complete = !state2.running && pct >= 100;
      const pctText = hasProg ? ` ${pct}%` : "";
      if (progEl) progEl.style.display = hasProg ? "" : "none";
      if (fillEl) {
        fillEl.style.width = hasProg ? pct + "%" : "0";
        fillEl.style.opacity = loggedIn ? "1" : "0";
      }
      if (trackEl) trackEl.style.opacity = hasProg && pct > 0 && loggedIn ? "1" : "0";
      if (courseEl) {
        courseEl.textContent = state2.course || "";
        courseEl.style.display = state2.course ? "" : "none";
      }
      if (metaEl) {
        const bits = [];
        if (secTotal) bits.push(`小节 ${Math.min(Number(p.secDone) || 0, secTotal)}/${secTotal}`);
        if (coursesTotal > 1) bits.push(`课程 ${Math.min((Number(p.coursesDone) || 0) + (state2.running ? 1 : 0), coursesTotal)}/${coursesTotal}`);
        metaEl.textContent = bits.join("，");
      }
      let statusText = "尚未开始";
      if (state2.running) statusText = state2.section || "准备中";
      else if (otherTask) statusText = "另一个标签页正在学习";
      else if (!loggedIn) statusText = "登录后可开始";
      else if (complete) statusText = "已完成";
      else if (pct > 0) statusText = "已暂停";
      statusEl.textContent = statusText;
      if (subEl) {
        const bits = [];
        if (state2.running) {
          if (state2.round) bits.push(`第 ${state2.round} 次上报`);
          const tot = Math.trunc(Number(p.sectionTotalSec) || 0);
          const sub = Math.trunc(Number(state2.submitted) || 0);
          if (tot) bits.push(`${submittedWord} ${fmtDuration(p.sectionSec)} / 共 ${fmtDuration(tot)}`);
          else if (sub) bits.push(`${submittedWord} ${fmtDuration(sub)}`);
          const eta = fmtEta(p.etaMs);
          if (eta) bits.push(eta);
        } else if (state2.failed) {
          bits.push(`上次失败 ${state2.failed} 处, 见日志`);
        }
        subEl.textContent = bits.join("，");
        subEl.style.display = bits.length ? "" : "none";
      }
      if (headStatus) {
        const compact = stopping ? "正在停止" : state2.running ? "学习中" : otherTask ? "另一标签页" : !loggedIn ? "未登录" : complete ? "已完成" : pct > 0 ? "已暂停" : "尚未开始";
        headStatus.textContent = state2.collapsed ? compact : "";
      }
      if (headPct) headPct.textContent = state2.collapsed && hasProg ? pct + "%" : "";
      if (btnWrap) btnWrap.style.display = complete && loggedIn ? "none" : "";
      if (btnStart) {
        let label = "点击开始全部任务";
        let disabled = false;
        if (stopping) {
          label = "正在停止…";
          disabled = true;
        } else if (state2.running) {
          // 配额临界：今天刷不完的明天继续，别用时间类比误导；该状态优先于 ETA 档位。
          const quotaSoon = !!state2.dayQuotaNotified || Number(state2.daySubmitted) > 22 * 3600;
          const quotaText = state2.dayQuotaNotified ? "🌙 今天已到上限，明天继续" : "⏳ 今天快到上限，明天继续";
          const life = quotaSoon ? quotaText : stableLife(totalEtaMs);
          label = `学习中${pctText}${life ? ` · ${quotaSoon ? life : `预计还需约 ${life}`}` : ""}`;
        } else if (otherTask) {
          label = "另一个标签页学习中";
          disabled = true;
        } else if (!loggedIn) {
          label = "点击登录";
        } else if (complete) {
          label = currentBid2() ? "本课程已完成" : "没有待学内容";
          disabled = true;
        } else if (pct > 0) {
          label = `点击继续学习${pctText}`;
        } else if (currentBid2()) {
          label = "点击开始本课程";
        }
        btnStart.disabled = disabled;
        btnStart.dataset.running = state2.running && !state2.stopFlag ? "1" : "0";
        if (labelEl) labelEl.textContent = label;
        const stopText = `点击停止${pctText}`;
        btnStart.setAttribute("aria-label", state2.running && !state2.stopFlag ? `${label}，${stopText}` : label);
        if (stopEl) stopEl.textContent = state2.running && !state2.stopFlag ? stopText : "";
      }
    }
    function makeDraggable(head, panel2, onToggle) {
      let sx = 0, sy = 0, px = 0, py = 0, moved = false;
      head.addEventListener("mousedown", (e) => {
        if (e.button !== 0) return;
        e.preventDefault();
        const r = panel2.getBoundingClientRect();
        sx = e.clientX;
        sy = e.clientY;
        px = r.left;
        py = r.top;
        moved = false;
        const mv = (ev) => {
          const dx = ev.clientX - sx, dy = ev.clientY - sy;
          if (!moved && Math.hypot(dx, dy) < 4) return;
          moved = true;
          state2.pinned = true;
          const w = panel2.offsetWidth, h = panel2.offsetHeight;
          const left = Math.min(Math.max(0, px + dx), window.innerWidth - w);
          const top = Math.min(Math.max(0, py + dy), window.innerHeight - h);
          panel2.style.left = left + "px";
          panel2.style.top = top + "px";
          panel2.style.right = "auto";
          panel2.style.bottom = "auto";
        };
        const up = () => {
          document.removeEventListener("mousemove", mv);
          document.removeEventListener("mouseup", up);
          if (moved) {
            state2.pinned = true;
            gm2.setValue("pos", { left: parseFloat(panel2.style.left), top: parseFloat(panel2.style.top), v: 2 });
          } else onToggle();
        };
        document.addEventListener("mousemove", mv);
        document.addEventListener("mouseup", up);
      });
      head.addEventListener("click", (e) => e.preventDefault());
    }
    function setCollapsed(c) {
      state2.collapsed = c;
      gm2.setValue("collapsed", c);
      if (!box) return;
      const body = box.querySelector(`.${prefix}-body`);
      body.style.display = c ? "none" : "";
      box.style.width = c ? "auto" : "min(360px, calc(100vw - 24px))";
      box.dataset.collapsed = c ? "1" : "0";
      const head = box.querySelector(`.${prefix}-head`);
      if (head) head.setAttribute("aria-expanded", c ? "false" : "true");
      ui();
    }
    function make(tag, cls, text) {
      const node = document.createElement(tag);
      if (cls) node.className = cls;
      if (text !== void 0 && text !== null) node.textContent = String(text);
      return node;
    }
    function mount() {
      if (box && (!document.contains || document.contains(box))) return;
      const buddy = document.querySelector(".um-head, .uf-head");
      if (buddy) state2.stacked = true;
      const posCss = state2.stacked ? `top:${Math.round(buddy.parentElement.getBoundingClientRect().bottom + 12)}px` : "bottom:max(16px, env(safe-area-inset-bottom))";
      box = document.createElement("div");
      box.id = `${prefix}-box`;
      box.style.cssText = `position:fixed;${posCss};right:12px;z-index:999999;width:min(360px, calc(100vw - 24px));max-width:calc(100vw - 24px);`;
      const style = document.createElement("style");
      style.textContent = panelCss(prefix);
      box.appendChild(style);
      const head = make("div", `${prefix}-head`);
      head.setAttribute("role", "button");
      head.tabIndex = 0;
      head.setAttribute("aria-expanded", "true");
      head.appendChild(make("span", `${prefix}-title`, title));
      const headRight = make("span", `${prefix}-headright`);
      headRight.appendChild(make("span", `${prefix}-headstatus`));
      headRight.appendChild(make("span", `${prefix}-headpct`));
      headRight.appendChild(make("span", `${prefix}-chev`, "▾"));
      head.appendChild(headRight);
      box.appendChild(head);
      const body = make("div", `${prefix}-body`);
      const prog = make("div", `${prefix}-prog`);
      const pwrap = make("div", `${prefix}-pwrap`);
      pwrap.appendChild(make("div", `${prefix}-course`));
      pwrap.appendChild(make("div", `${prefix}-meta`));
      prog.appendChild(pwrap);
      const statusEl0 = make("div");
      statusEl0.id = `${prefix}-status`;
      prog.appendChild(statusEl0);
      prog.appendChild(make("div", `${prefix}-sub`));
      body.appendChild(prog);
      const btnWrap0 = make("div", `${prefix}-btnwrap`);
      const btnStart0 = make("button");
      btnStart0.id = `${prefix}-start`;
      btnStart0.type = "button";
      btnStart0.appendChild(make("i", `${prefix}-track`));
      btnStart0.appendChild(make("i", `${prefix}-fill`));
      btnStart0.appendChild(make("span", `${prefix}-label`));
      btnStart0.appendChild(make("span", `${prefix}-stoplabel`));
      btnWrap0.appendChild(btnStart0);
      body.appendChild(btnWrap0);
      const log0 = make("div");
      log0.id = `${prefix}-log`;
      log0.appendChild(make("div", `${prefix}-empty`, "点击开始后会显示学习记录"));
      body.appendChild(log0);
      const foot = make("div", `${prefix}-foot`);
      foot.appendChild(make("span", "", `油猴脚本 v${SCRIPT_VERSION}`));
      foot.appendChild(make("span", "", "\u975E\u5B98\u65B9\u5DE5\u5177 \u00B7 \u98CE\u9669\u81EA\u62C5\uFF0C\u8BF7\u52FF\u7528\u4E8E\u8003\u8BD5/\u95EE\u5377"));
      body.appendChild(foot);
      box.appendChild(body);
      const root = document.documentElement || document.body;
      if (!root) return;
      root.appendChild(box);
      const pos = gm2.getValue("pos");
      if (pos && pos.v === 2) {
        box.style.left = Math.min(Math.max(0, pos.left), Math.max(0, window.innerWidth - box.offsetWidth)) + "px";
        box.style.top = Math.min(Math.max(0, pos.top), Math.max(0, window.innerHeight - box.offsetHeight)) + "px";
        box.style.right = "auto";
        box.style.bottom = "auto";
        state2.pinned = true;
      }
      logEl = box.querySelector(`#${prefix}-log`);
      statusEl = box.querySelector(`#${prefix}-status`);
      btnStart = box.querySelector(`#${prefix}-start`);
      btnWrap = box.querySelector(`.${prefix}-btnwrap`);
      progEl = box.querySelector(`.${prefix}-pwrap`);
      courseEl = box.querySelector(`.${prefix}-course`);
      fillEl = box.querySelector(`.${prefix}-fill`);
      trackEl = box.querySelector(`.${prefix}-track`);
      labelEl = box.querySelector(`.${prefix}-label`);
      stopEl = box.querySelector(`.${prefix}-stoplabel`);
      metaEl = box.querySelector(`.${prefix}-meta`);
      subEl = box.querySelector(`.${prefix}-sub`);
      headStatus = box.querySelector(`.${prefix}-headstatus`);
      headPct = box.querySelector(`.${prefix}-headpct`);
      if (pendingLogs.length) {
        for (const [t, msg] of pendingLogs.splice(0)) appendLine(t, msg);
      }
      // \u4E3B\u52A8\u98CE\u9669\u63D0\u9192\uFF1A\u5F00\u533A\u5373\u53EF\u89C1\uFF0C\u4E0D\u7B49\u5230\u70B9\u5F00\u59CB
      log("\u26A0 \u98CE\u9669\u63D0\u793A\uFF1A\u672C\u811A\u672C\u4E3A\u975E\u5B98\u65B9\u5DE5\u5177\uFF0C\u5B66\u65F6\u8BB0\u5F55\u5C5E\u5355\u4F4D\u5C5E\u804C\u57F9\u8BAD\u8BB0\u5F55\uFF1B\u8BF7\u5148\u786E\u8BA4\u5355\u4F4D\u89C4\u5B9A\uFF0C\u98CE\u9669\u81EA\u62C5\u3002\u8003\u8BD5/\u95EE\u5377\u7B49\u771F\u5B9E\u4F5C\u7B54\u7C7B\u4E00\u5F8B\u8DF3\u8FC7\u3002");
      makeDraggable(head, box, () => setCollapsed(!state2.collapsed));
      head.addEventListener("keydown", (e) => {
        if (e.key !== "Enter" && e.key !== " ") return;
        e.preventDefault();
        setCollapsed(!state2.collapsed);
      });
      btnStart.onclick = (e) => {
        e.stopPropagation();
        if (hasToken && !hasToken()) {
          onLogin();
          return;
        }
        onStart();
      };
      setCollapsed(!!gm2.getValue("collapsed", false));
      ui();
      watchTheme();
    }
    function headerColor(fallback) {
      try {
        const els = document.elementsFromPoint(1, 1);
        const top = els.find((el) => {
          if (el === document.documentElement || el === document.body) return false;
          const cs = getComputedStyle(el);
          return (cs.position === "fixed" || cs.position === "sticky") && el.offsetHeight > 0 && el.offsetHeight < 200;
        });
        if (top) {
          for (const el of [top, ...top.querySelectorAll("*")]) {
            const bg = getComputedStyle(el).backgroundColor;
            const m = bg.match(/^rgba?\(([\d.]+)[,\s]+([\d.]+)[,\s]+([\d.]+)(?:[,\s\/]+([\d.]+))?\)$/);
            if (!m) continue;
            if (m[4] !== void 0 && parseFloat(m[4]) < 1) continue;
            const [r, g, b] = [+m[1], +m[2], +m[3]];
            if (r > 246 && g > 246 && b > 246) continue;
            return { bg, light: 0.299 * r + 0.587 * g + 0.114 * b < 160 };
          }
        }
      } catch {
      }
      return { bg: fallback, light: true };
    }
    function platformAccent() {
      // 平台主色：全量扫描可见元素，出现最多的不透明非中性色（主按钮底色或链接/标题的文字色）
      try {
        const counts = new Map();
        const els = document.querySelectorAll("body *");
        const cap = Math.min(els.length, 2000);
        for (let i = 0; i < cap; i++) {
          const el = els[i];
          if (!(el instanceof HTMLElement) || !el.offsetWidth) continue;
          const cs = getComputedStyle(el);
          for (const v of [cs.backgroundColor, cs.color]) {
            const m = v.match(/^rgb\(([\d.]+)[,\s]+([\d.]+)[,\s]+([\d.]+)\)$/);
            if (!m) continue;
            const [r, g, b] = [+m[1], +m[2], +m[3]];
            const mx = Math.max(r, g, b), mn = Math.min(r, g, b);
            if (mx - mn < 24 || mx < 70 || mx > 248) continue;
            const c = `rgb(${r},${g},${b})`;
            counts.set(c, (counts.get(c) || 0) + 1);
          }
        }
        let best = "", n = 2;
        for (const [bg, c] of counts) if (c > n) { best = bg; n = c; }
        if (!best) return null;
        const [r, g, b] = best.match(/\d+/g).map(Number);
        return { bg: best, light: 0.299 * r + 0.587 * g + 0.114 * b < 160 };
      } catch {
        return null;
      }
    }
    function platformSurface() {
      // 页面底色/前景/字体：浅色中性底才启用，否则保留脚本自带的暖纸底
      try {
        const bodyCs = getComputedStyle(document.body);
        const htmlCs = getComputedStyle(document.documentElement);
        const rgb = (s) => {
          const m = String(s).match(/^rgba?\(([\d.]+)[,\s]+([\d.]+)[,\s]+([\d.]+)(?:[,\s\/]+([\d.]+))?\)$/);
          if (!m) return null;
          if (m[4] !== void 0 && parseFloat(m[4]) < 1) return null;
          return [+m[1], +m[2], +m[3]];
        };
        const neutralLight = ([r, g, b]) => Math.min(r, g, b) > 232 && Math.max(r, g, b) - Math.min(r, g, b) < 14;
        const bg = [rgb(htmlCs.backgroundColor), rgb(bodyCs.backgroundColor)].find((v) => v && neutralLight(v));
        const fgRaw = rgb(bodyCs.color);
        const fg = fgRaw && 0.299 * fgRaw[0] + 0.587 * fgRaw[1] + 0.114 * fgRaw[2] < 130 ? bodyCs.color : "";
        const font = (bodyCs.fontFamily || "").trim();
        return { bg: bg ? `rgb(${bg.join(",")})` : "", fg, font };
      } catch {
        return { bg: "", fg: "", font: "" };
      }
    }
    function shade(rgbStr, delta) {
      const m = String(rgbStr).match(/\d+/g);
      if (!m) return rgbStr;
      const [r, g, b] = m.slice(0, 3).map((v) => Math.max(0, Math.min(255, +v + delta)));
      return `rgb(${r},${g},${b})`;
    }
    function mixRgb(a, b, t) {
      const A = String(a).match(/\d+/g).slice(0, 3).map(Number);
      const B = String(b).match(/\d+/g).slice(0, 3).map(Number);
      return `rgb(${A.map((v, i) => Math.round(v + (B[i] - v) * t)).join(",")})`;
    }
    function watchTheme() {
      let last = "";
      let slowTick = 4; // 首个 tick 即做一次慢采样
      let cachedPlat = null;
      let cachedPage = { bg: "", fg: "", font: "" };
      const tick = () => {
        if (!box) return;
        ui();
        if (state2.stacked && !state2.pinned) {
          const buddy = Array.from(document.querySelectorAll(".um-head, .uf-head")).find((el) => el.parentElement !== box);
          const rect = buddy && buddy.parentElement.getBoundingClientRect();
          if (rect && rect.height > 0) {
            const top = Math.min(Math.round(rect.bottom + 12), Math.max(0, window.innerHeight - box.offsetHeight));
            box.style.top = top + "px";
          }
        }
        if (!state2.pinned && !state2.stacked) {
          box.style.top = "auto";
          box.style.bottom = "max(16px, env(safe-area-inset-bottom))";
        }
        slowTick = (slowTick + 1) % 5;
        if (slowTick === 0) {
          cachedPlat = platformAccent();
          cachedPage = platformSurface();
        }
        let theme = headerColor(fallbackColor);
        if (theme.bg === fallbackColor && cachedPlat) theme = cachedPlat;
        const page = cachedPage;
        const key = `${theme.bg}|${theme.light ? "L" : "D"}|${page.bg}|${page.fg}|${page.font}`;
        if (key === last) return;
        last = key;
        box.style.setProperty("--p-accent", theme.bg);
        // hover/active 跟随主题色派生，不再写死绿色（主题为红/橙时悬浮裂色）
        box.style.setProperty("--p-accent-hover", shade(theme.bg, -12));
        box.style.setProperty("--p-accent-active", shade(theme.bg, -20));
        box.style.setProperty("--p-on-accent", theme.light ? "#fff" : "#1f2328");
        if (page.bg) {
          box.style.setProperty("--p-bg", page.bg);
          box.style.setProperty("--p-header", shade(page.bg, -6));
          box.style.setProperty("--p-log", shade(page.bg, -10));
          box.style.setProperty("--p-line", shade(page.bg, -20));
          if (page.fg) {
            box.style.setProperty("--p-fg", page.fg);
            box.style.setProperty("--p-dim", mixRgb(page.fg, page.bg, 0.5));
          }
        }
        if (page.font) box.style.setProperty("--p-font", page.font);
      };
      tick();
      setInterval(tick, 2e3);
      window.addEventListener("hashchange", tick);
    }
    function destroy() {
      if (box && box.remove) box.remove();
      box = null;
    }
    return { log, ui, mount, setCollapsed, destroy, getBox: () => box };
  }

  // src/player.js
  function startPlayerPrefs({ isRunning, log, quality = "\u666E\u6E05", intervalMs = 3e3 }) {
    const qualityTried = /* @__PURE__ */ new Map();
    function applyPlayerPrefs() {
      if (!isRunning()) return;
      let video = null;
      document.querySelectorAll("video").forEach((v) => {
        video = v;
        if (!v.muted) v.muted = true;
        if (v.volume !== 0) {
          try {
            v.volume = 0;
          } catch {
          }
        }
      });
      const box = document.querySelector(".vjs-subs-caps-button");
      if (!box || !video) return;
      const cur = ((box.querySelector(".vjs-control-text") || {}).textContent || "").trim();
      if (!cur || cur === quality) return;
      const key = video.currentSrc || location.hash;
      const tried = qualityTried.get(key) || 0;
      if (tried >= 2) return;
      const item = Array.from(box.querySelectorAll(".vjs-menu-item")).find((el) => (el.textContent || "").trim() === quality);
      if (!item) return;
      qualityTried.set(key, tried + 1);
      item.click();
      log(`\u753B\u8D28 \u2192 ${quality}`);
    }
    return setInterval(applyPlayerPrefs, intervalMs);
  }

  // src/routes.js
  function currentBidFromHash(hash) {
    try {
      const h = decodeURIComponent(hash || "");
      const m = h.match(/course\/detail\/\d+&([^&/]+)/) || h.match(/subject\/detail\/([^&/?#]+)/) || h.match(/subject\/link-pc\/([^&/?#]+)/) || h.match(/course\/detail\/([0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})/i);
      return m ? m[1] : "";
    } catch {
      return "";
    }
  }
  function currentClassFromHash(hash) {
    try {
      const h = decodeURIComponent(hash || "");
      const m = h.match(/train-new\/class-detail\/([^&/?#]+)/);
      return m ? m[1] : "";
    } catch {
      return "";
    }
  }
  var AUTH_PAGE_RE = /#\/(?:login|register|forget|auth)\b/i;
  var STUDY_PAGE_RE = /#\/study\/(?:course\/detail\/\d|subject\/detail\/[0-9a-zA-Z-]{8,})/;
  var isAuthPage = (hash) => AUTH_PAGE_RE.test(hash || "");
  var isStudyPage = (hash) => STUDY_PAGE_RE.test(hash || "");

  // src/entry-unattended.js
  var gm = {
    getValue: (k, d) => {
      try {
        const v = GM_getValue(k);
        return v === void 0 ? d : v;
      } catch {
        return d;
      }
    },
    setValue: (k, v) => {
      try {
        GM_setValue(k, v);
      } catch {
      }
    },
    deleteValue: (k) => {
      try {
        GM_deleteValue(k);
      } catch {
      }
    }
  };
  var state = { running: false, stopFlag: false, course: "", section: "", round: 0, submitted: 0, failed: 0, collapsed: false, pinned: false, stacked: false, libraryUuid: null, prog: { secDone: 0, secTotal: 0, curFrac: 0, coursesDone: 0, coursesTotal: 0, sectionSec: 0, sectionTotalSec: 0, nestedDone: 0, nestedTotal: 0, etaMs: null } };
  var hunter = createTokenHunter({ log: (m) => panel.log(m) }); // panel.log lazy ref: panel exists by boot time, so storage-restored token shows in panel too
  var api = createApi({ hunter, log: (m) => panel.log(m) });
  // 旧版本把明文账密存进了 GM；脚本已不再使用，启动即清除
  gm.deleteValue("account");
  gm.deleteValue("companyName");
  var config = {
    getStep: () => 30,
    // 每轮上报 30s
    backdateS: (step) => step,
    // createTime 回填 = 上报秒数
    roundSleepMs: (step) => step * 1e3,
    // 轮间真实等待: 上报秒数 == 真实流逝秒数, 平台风控看不出
    roundsSlack: 10,
    taskGapMs: () => 3e3 + Math.trunc(Math.random() * 3e3),
    waitFinishMs: () => Math.max(0, Number(gm.getValue("finishWaitMs", localStorage.getItem("MOOC_US_FINISH_WAIT_MS"))) || 12e5),
    waitFinishIntervalMs: () => Math.max(1e3, Number(gm.getValue("finishWaitIntervalMs", localStorage.getItem("MOOC_US_FINISH_WAIT_INTERVAL_MS"))) || 1e4),
    coursePageLabel: "开始学习本课程/专题"
  };
  var TAB = (() => { try { const k = "__MOOC_US_TAB__"; let v = sessionStorage.getItem(k); if (!v) { v = Math.random().toString(36).slice(2, 10); sessionStorage.setItem(k, v); } return v; } catch { return Math.random().toString(36).slice(2, 10); } })();
  var lock = createLock("realtime");
  var INSTANCE = "realtime#" + TAB;
  var guard = createSessionGuard(gm);
  config.canStart = () => guard.hold(INSTANCE);
  var currentBid = () => currentBidFromHash(location.hash);
  var currentClass = () => currentClassFromHash(location.hash);
  var wakeLock = null;
  async function reqWakeLock() {
    try {
      wakeLock = await navigator.wakeLock.request("screen");
      wakeLock.addEventListener("release", () => {
        wakeLock = null;
      });
    } catch {
    }
  }
  document.addEventListener("visibilitychange", () => {
    if (document.visibilityState === "visible" && state.running) reqWakeLock();
  });
  var waitFor = async (fn, timeoutMs, intervalMs = 500) => {
    const end = Date.now() + timeoutMs;
    while (Date.now() < end) {
      if (state.stopFlag) return null;
      const v = fn();
      if (v) return v;
      await new Promise((r) => setTimeout(r, intervalMs));
    }
    return null;
  };
  async function chapterProgress(courseId, secId) {
    const [code, body] = await api.req("GET", API.CHAPTERS, { params: { courseId, versionId: state.versionId || "", isRegister: !!state.isRegister } });
    if (code !== 200 || !Array.isArray(body)) return null;
    for (const ch of body) for (const s of ch.courseChapterSections || []) {
      if (s.referenceId === secId || s.id === secId || s.resourceId === secId) return s.progress || {};
    }
    return null;
  }
  function onStudyPage(courseId) {
    return /\/study\/course\/detail\//.test(location.hash) && location.hash.includes(courseId);
  }
  async function playSection(sec, { courseId, depth }) {
    panel.log(`\u25B6 \u64AD\u653E: ${sec.name}`);
    if (!onStudyPage(courseId)) location.hash = `#/study/course/detail/1&${courseId}`;
    const pickMedia = () => Array.from(document.querySelectorAll("video, audio"))
      .filter((x) => x.isConnected)
      .sort((a, b) => ((b.videoWidth || b.offsetWidth || 0) * (b.videoHeight || b.offsetHeight || 0)) - ((a.videoWidth || a.offsetWidth || 0) * (a.videoHeight || a.offsetHeight || 0)))[0] || null;
    const media = await waitFor(pickMedia, 2e4);
    if (!media) return [false, "\u64AD\u653E\u9875\u672A\u51FA\u73B0\u64AD\u653E\u5668"];
    const item = findSectionItem(sec.name);
    if (item) item.click();
    // 续播定位：跳到服务端已记录的播放位置（平台不一定会自动续位）
    const resumeAt = Number(sec.studied) || 0;
    if (resumeAt > 30) {
      const m2 = await waitFor(pickMedia, 8e3);
      if (m2 && m2.duration && resumeAt < m2.duration - 5 && m2.currentTime < resumeAt - 5) {
        m2.currentTime = resumeAt;
        panel.log(`\u21A9 \u7EED\u64AD: \u8DF3\u5230\u5DF2\u5B66\u4F4D\u7F6E ${Math.round(resumeAt)}s`);
      }
    }
    reqWakeLock();
    reqWakeLock();
    const deadline = Date.now() + (media.duration || 3600) * 1e3 * 2 + 3e5;
    let lastPct = 0, lastLoc = -1, stalls = 0;
    function syncProgress(depth2) {
      const mm = pickMedia();
      if (!mm) return;
      const d = mm.duration, c = mm.currentTime;
      if (!d || !isFinite(d) || !isFinite(c)) return;
      const frac = Math.min(1, c / d);
      const nt = Math.max(0, Number(state.prog.nestedTotal) || 0);
      state.prog.sectionSec = Math.trunc(c);
      state.prog.sectionTotalSec = Math.trunc(d);
      state.prog.curFrac = depth2 > 0 && nt ? Math.min(1, ((Number(state.prog.nestedDone) || 0) + frac) / nt) : frac;
      // 1:1 真实播放，剩余时间就是播放器剩余秒数
      state.prog.etaMs = c > 0 ? Math.max(0, (d - c) * 1e3) : null;
      panel.ui();
      const pct = Math.trunc(c / d * 100 / 20) * 20;
      if (pct > lastPct) {
        lastPct = pct;
        panel.log(`\u23F3 ${sec.name} ${pct}%`);
      }
    }
    while (Date.now() < deadline) {
      if (state.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
      // 每秒刷一次面板：用播放器真实位置，不等平台间歇写入的 lessonLocation
      for (let t = 0; t < 10; t++) {
        if (state.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
        await new Promise((r) => setTimeout(r, 1e3));
        syncProgress(depth);
      }
      const p = await chapterProgress(courseId, sec.id).catch(() => null);
      if (p && DONE.has(p.finishStatus)) return [true, "\u64AD\u653E\u5B8C\u6210"];
      const m = pickMedia();
      const dur = m && m.duration || sec.totalTime || 0;
      const loc = Number(p && p.lessonLocation) || 0;
      const cur = m && isFinite(m.currentTime) ? m.currentTime : loc;
      if (dur && (loc >= dur - 5 || cur >= dur - 5)) {
        // \u64AD\u653E\u5230\u5E95 \u4E0D\u7B49\u4E8E\u5E73\u53F0\u8BB0\u4E0A\u4E86: \u5B83\u81EA\u5DF1\u5199\u5E93\u6709\u5EF6\u8FDF, \u591A\u7B49\u51E0\u5341\u79D2
        panel.log("\u64AD\u653E\u5230\u5E95, \u7B49\u5E73\u53F0\u7ED3\u7B97\u2026");
        for (let i = 0; i < 8; i++) {
          if (state.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
          await new Promise((r) => setTimeout(r, 5e3));
          const q = await chapterProgress(courseId, sec.id).catch(() => null);
          if (q && DONE.has(q.finishStatus)) return [true, "\u64AD\u653E\u5B8C\u6210"];
        }
        return [false, "\u5E73\u53F0\u672A\u8BB0\u5F55\u5B8C\u6210"];
      }
      if (cur === lastLoc) stalls++;
      else stalls = 0;
      if (state.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
      if (stalls >= 2 && m && m.paused && !m.ended) {
        stalls = 0;
        const kick = m.play();
        if (kick && kick.catch) kick.catch(() => {
        });
        panel.log("\u21BB \u64AD\u653E\u5DF2\u6682\u505C, \u7EE7\u7EED\u64AD\u653E");
      }
      lastLoc = cur;
      if (m && m.ended) {
        continue;
      } else if (!m) {
        const it = findSectionItem(sec.name);
        if (it) it.click();
      }
    }
    return [false, "\u64AD\u653E\u8D85\u65F6"];
  }
  function findSectionItem(name) {
    const norm = (s) => (s || "").replace(/\s+/g, "");
    const target = norm(name);
    const hits = Array.from(document.querySelectorAll("li, dl, a, [class*=section], [class*=chapter]")).filter((el) => norm(el.textContent).includes(target) && norm(el.textContent).length <= target.length + 20);
    return hits.sort((a, b) => norm(a.textContent).length - norm(b.textContent).length)[0] || null;
  }
  var DOC_WAIT_MS = 120e3;
  async function openSectionItem(sec, courseId) {
    if (!onStudyPage(courseId)) location.hash = `#/study/course/detail/1&${courseId}`;
    const ok = await waitFor(() => document.querySelector("video, audio") || findSectionItem(sec.name), 2e4);
    if (!ok) return false;
    const item = findSectionItem(sec.name);
    if (item) item.click();
    return true;
  }
  async function playDoc(sec, { courseId }) {
    panel.log(`\u25B6 \u6253\u5F00: ${sec.name}`);
    if (!(await openSectionItem(sec, courseId))) return [false, "\u5B66\u4E60\u9875\u672A\u51FA\u73B0\u8BE5\u5C0F\u8282"];
    reqWakeLock();
    const deadline = Date.now() + DOC_WAIT_MS;
    let last = -1;
    while (Date.now() < deadline) {
      if (state.stopFlag) return [false, "\u5DF2\u505C\u6B62"];
      await new Promise((r) => setTimeout(r, 1e4));
      const p = await chapterProgress(courseId, sec.id).catch(() => null);
      if (p && DONE.has(p.finishStatus)) return [true, "\u5E73\u53F0\u5DF2\u8BB0\u5F55\u5B8C\u6210"];
      const studied = Number(p && p.studyTotalTime) || 0;
      if (studied > last) {
        if (last >= 0) panel.log(`\u23F3 ${sec.name} \u5DF2\u8BB0\u5F55 ${studied}s`);
        last = studied;
      }
    }
    return [false, "\u5E73\u53F0\u672A\u8BB0\u5F55\u5B8C\u6210, \u5DF2\u653E\u5F03"];
  }
  async function settleWith(parentId, _childId, sectionId) {
    panel.log("\u21BB \u6253\u5F00\u7236\u8BFE\u7A0B\u9875, \u7B49\u5E73\u53F0\u81EA\u884C\u7ED3\u7B97");
    if (!onStudyPage(parentId)) location.hash = `#/study/course/detail/1&${parentId}`;
    for (let i = 0; i < 6; i++) {
      if (state.stopFlag) return false;
      await new Promise((r) => setTimeout(r, 5e3));
      const p = await chapterProgress(parentId, sectionId).catch(() => null);
      if (p && DONE.has(p.finishStatus)) return true;
    }
    return false;
  }
  var engine;
  var panel = createPanel({
    prefix: "um",
    title: "自动学习助手",
    fallbackColor: "#1a7f37",
    consoleTag: "无人值守",
    submittedWord: "已播放",
    hasToken: () => !!hunter.getToken(),
    onLogin: () => { location.hash = "#/login"; },
    state,
    lockOwner: lock.lockOwner,
    currentBid,
    gm,
    onStart: () => {
      if (!hunter.getToken()) {
        panel.log("请先登录烟草网络学院");
        return;
      }
      if (state.running) {
        state.stopFlag = true;
        try {
          document.querySelectorAll("video, audio").forEach((x) => {
            if (!x.paused && !x.ended) x.pause();
          });
        } catch {
        }
        panel.log("\u6B63\u5728\u505C\u6B62\u5E76\u6682\u505C\u64AD\u653E\u2026");
        panel.ui();
      } else if (guard.held(INSTANCE)) {
        panel.log("\u26D4 \u53E6\u4E00\u4E2A\u6807\u7B7E\u9875\u7684\u5B66\u4E60\u811A\u672C\u6B63\u5728\u8FD0\u884C, \u4E0D\u542F\u52A8(\u9632\u591A\u5F00)");
      } else {
        panel.setCollapsed(false);
        reqWakeLock();
        guard.hold(INSTANCE);
        engine.runAll().then((r) => {
          if (r && r.ok && !state.stopFlag) {
            panel.log("↻ 2 秒后自动刷新，更新进度…");
            setTimeout(() => location.reload(), 2e3);
          } else if (r && r.pending && !r.quotaHit && !r.creditHit && !state.stopFlag) {
            // 小节已跑完但课程/专题/班级层尚未汇总（runAll 返回 pending）。
            // 之前只 promise“稍后刷新复核”却从不安排刷新，页面停在 100%。
            panel.log("↻ 30 秒后自动刷新复核（平台课程/专题层汇总有约 15–20 分钟延迟，属正常）");
            setTimeout(() => location.reload(), 3e4);
          } else if (r && r.authFailed) {
            panel.log("✗ 登录已过期，已停止（请手动刷新）");
          }
        }).catch((e) => panel.log(`\u2717 ${e && e.message || e}`)).finally(() => guard.release(INSTANCE));
      }
    }
  });
  engine = createEngine({ api, state, config, log: panel.log, ui: panel.ui, lock, currentBid, currentClass, playSection, playDoc, settleWith });
  setInterval(() => {
    if (state.running) guard.hold(INSTANCE);
  }, 15e3);
  window.addEventListener("pagehide", () => guard.release(INSTANCE));
  hunter.installHooks({});
  startPlayerPrefs({ isRunning: () => state.running, log: panel.log });
  setInterval(() => {
    if (!state.running || state.stopFlag) return;
    try {
      document.querySelectorAll("video, audio").forEach((x) => {
        if (x.paused && !x.ended) x.play().catch(() => {
        });
      });
    } catch {
    }
  }, 12e3);
  async function verifyStoredLogin() {
    if (!hunter.getToken() || isAuthPage(location.hash)) return;
    const verifier = createApi({ hunter, log: () => {
    } });
    // 只清掉校验时用的那枚令牌：校验期间 hook 可能已捕获新令牌，不能误清
    const checked = hunter.getToken();
    try {
      // 平台对缺参数的任务请求一律回 422 "Invalid input"（与登录态无关），
      // 所以探测必须带上真实参数：否则永远拿不到 401，未登录也照样报「已验证」（Bug1 根因）。
      const [status, body] = await verifier.req("GET", API.TASKS, { params: { page: 1, pageSize: 1, status: "", filterAuthExam: 1 } });
      // 能拉到学习任务才算可用登录态；仅捕获到令牌不足以说明已登录。
      // 非 200（422/5xx/网关拦截）同样不算已验证，否则面板会在读不到任务时谎报已登录（Bug1 同源）。
      if (status !== 200 || !body || typeof body !== "object") {
        panel.log(`登录校验未通过（HTTP ${status}）—— 读不到学习任务，请刷新页面重试`);
        return;
      }
      panel.log("登录已验证（能读取学习任务）");
      // Bug1 自愈：页面登录态与令牌不一致（登出残留/换号）时，把已验证令牌写入
      // localStorage.token 并刷新一次，页面即可恢复登录，面板承诺与页面状态一致。
      if (hunter.pageLoginDiff(checked) === "stale") {
        const shape = hunter.pageTokenShape(checked);
        try {
          localStorage.setItem("token", JSON.stringify(shape));
          panel.log("↻ 页面登录态与令牌不一致，已同步，1 秒后刷新");
          setTimeout(() => location.reload(), 1e3);
        } catch {
        }
      }
    } catch (e) {
      if (e && e.auth && hunter.getToken() === checked) {
        hunter.clearToken("登录不可用（读不到学习任务），请重新登录");
        // 页面若残留同一枚死令牌，顺带清掉，避免 SPA 下次 boot 又拿它起跳后整体 401。
        const dead = hunter.pageTokenShape(checked);
        try {
          const cur = JSON.parse(localStorage.getItem("token") || "null");
          if (dead && cur && cur.access_token === dead.access_token) {
            localStorage.removeItem("token");
            panel.log("已清理页面残留的失效令牌");
          }
        } catch {
        }
        panel.ui();
      } else if (!(e && e.auth)) {
        // 非鉴权类错误（网络/协议/网关）不要静默吞掉：面板一句话说明，别让人以为登录正常。
        panel.log(`登录校验出错（${e && e.message ? e.message : e}）—— 未改动当前登录态`);
      }
    }
  }
  (function boot() {
    hunter.tokenFromStorage();
    verifyStoredLogin();
    const mountPanel = () => { if (!isAuthPage(location.hash)) panel.mount(); };
    if (document.documentElement) mountPanel();
    else document.addEventListener("DOMContentLoaded", mountPanel, { once: true });
    window.addEventListener("hashchange", () => {
      if (!isAuthPage(location.hash)) {
        if (!panel.getBox()) panel.mount();
      } else if (panel.getBox()) {
        panel.destroy();
      }
    });
    window.__MOOC_US_DEBUG__ = Object.assign(window.__MOOC_US_DEBUG__ || {}, {
      realtime: {
        state,
        runCourse: (id) => engine.runCourse(id),
        runAll: () => engine.runAll(),
        currentBidFromHash: () => currentBid(),
        log: panel.log,
        ui: panel.ui,
        core: {
          pystr,
          toParams,
          qs,
          form,
          createTokenHunter,
          createApi,
          createEngine,
          createLock,
          createSessionGuard,
          QuotaExhausted,
          buildStartParams,
          parseRemaining,
          normalizeReport,
          computeMaxRounds,
          currentBidFromHash: (hash) => currentBidFromHash(hash),
          isAuthPage,
          isStudyPage,
          taskFilter,
          sectionSkipped,
          getStep: () => config.getStep(),
          roundsSlack: config.roundsSlack,
          engine,
          constants: { API, MEDIA, NESTED, SKIP, DONE, TYPE_NAME }
        }
      }
    });
  })();
  function autoContinue() {
    if (!gm.getValue("autoContinue")) return;
    if (!isStudyPage(location.hash) || state.running) return;
    let fails = 0;
    try {
      // 重新登录后令牌会变：旧计数不该把「自动续跑」永久锁死
      const tok = typeof hunter !== "undefined" && hunter && hunter.getToken ? (hunter.getToken() || "") : "";
      const seen = sessionStorage.getItem("__MOOC_US_AUTO_TOKEN__") || "";
      if (tok && seen !== tok) {
        sessionStorage.setItem("__MOOC_US_AUTO_TOKEN__", tok);
        sessionStorage.removeItem("__MOOC_US_AUTO_FAILS__");
      }
      fails = Number(sessionStorage.getItem("__MOOC_US_AUTO_FAILS__")) || 0;
    } catch {
    }
    if (fails >= 3) {
      panel.log("\u81EA\u52A8\u7EED\u8DD1\u5DF2\u6682\u505C: \u8FDE\u7EED 3 \u6B21\u672A\u6210\u529F, \u8BF7\u624B\u52A8\u68C0\u67E5\u540E\u5237\u65B0");
      return;
    }
    panel.log("\u81EA\u52A8\u7EED\u8DD1\u4E2D (\u83DC\u5355\u53EF\u5173\u95ED)\u2026");
    setTimeout(async () => {
      if (state.running || !isStudyPage(location.hash)) return;
      let r = null;
      try {
        r = await engine.runAll();
      } catch (e) {
        panel.log(`\u2717 ${e && e.message || e}`);
      }
      try {
        if (r && r.ok) sessionStorage.removeItem("__MOOC_US_AUTO_FAILS__");
        else sessionStorage.setItem("__MOOC_US_AUTO_FAILS__", String(fails + 1));
      } catch {
      }
    }, 3e3);
  }
  autoContinue();
  window.addEventListener("hashchange", autoContinue);
  GM_registerMenuCommand("\u663E\u793A/\u9690\u85CF\u9762\u677F", () => {
    if (!panel.getBox()) {
      panel.mount();
      return;
    }
    const b = panel.getBox();
    b.style.display = b.style.display === "none" ? "" : "none";
  });
  GM_registerMenuCommand("\u81EA\u52A8\u7EED\u8DD1: \u5F00/\u5173(\u5F53\u524D" + (gm.getValue("autoContinue") ? "\u5F00" : "\u5173") + ")", () => {
    const on = !gm.getValue("autoContinue");
    gm.setValue("autoContinue", on);
    panel.log(`\u81EA\u52A8\u7EED\u8DD1 \u2192 ${on ? "\u5F00" : "\u5173"}`);
    if (on) location.reload();
  });
})();
