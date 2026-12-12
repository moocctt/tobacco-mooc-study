// 强调色恢复为宿主导航栏取色，并保留暖纸底/平面层级。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node theme-color.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const has = (s) => src.includes(s);
const isFast = path.basename(file).includes("fast");

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

const scriptVersion = (src.match(/^\/\/\s*@version\s+(\S+)/m) || [])[1] || "";
const versionNum = (v) => v.split(".").map((n) => parseInt(n, 10));
const verOk = (() => {
  const [a1, b1, c1] = versionNum(scriptVersion);
  const [a0, b0, c0] = versionNum("0.0.30");
  return Number.isFinite(a1) && (a1 > a0 || (a1 === a0 && (b1 > b0 || (b1 === b0 && c1 >= c0))));
})();
check(`版本号已升到含本功能的 0.0.30 以上（当前 ${scriptVersion}）`, verOk && has(`var SCRIPT_VERSION = "${scriptVersion}"`));
check("底部显示脚本版本", has('make("div", `${prefix}-foot`)') && has("油猴脚本 v${SCRIPT_VERSION}"));
check("快刷主动风险提醒", !isFast || (has("\\u98CE\\u9669\\u63D0\\u793A") && has("\\u98CE\\u9669\\u81EA\\u62C5")));
check("按钮悬浮/按下跟随主题色", has("--p-accent-hover") && has("background:var(--p-accent-hover)") && has("background:var(--p-accent-active)"));
check("无写死绿色 hover", !has("#395b5b") && !has("#325151"));
check("保留暖纸底", has("--p-bg:#fbf8f3"));
check("保留平面面板", !has("backdrop-filter:blur"));
check("存在导航栏取色函数", has("function headerColor(fallback)"));
check("从页面左上角取元素", has("document.elementsFromPoint(1, 1)"));
check("读取固定/粘性元素背景", has('cs.position === "fixed" || cs.position === "sticky"'));
check("读取计算后的背景色", has("getComputedStyle(el).backgroundColor"));
check("跳过近白背景", has("r > 246 && g > 246 && b > 246"));
check("watchTheme 调用 headerColor", has("let theme = headerColor(fallbackColor);"));
check("导航栏落空时采样平台主按钮色", has("if (theme.bg === fallbackColor && cachedPlat) theme = cachedPlat;") && has("cachedPlat = platformAccent();"));
check("慢采样节流（5 tick 一次全量扫描）", has("let slowTick = 4;") && has("cachedPage = platformSurface();"));
check("存在页面底色/字体采样函数", has("function platformSurface()"));
check("浅色中性底才启用页面底色", has("Math.min(r, g, b) > 232 && Math.max(r, g, b) - Math.min(r, g, b) < 14"));
check("页面底色派生顶栏/日志/边框", has('setProperty("--p-header", shade(page.bg, -6))'));
check("面板字体动态对齐平台", has('box.style.setProperty("--p-font", page.font)'));
check("动态写入强调色", has('box.style.setProperty("--p-accent", theme.bg)'));
check("动态写入前景色", has('box.style.setProperty("--p-on-accent", theme.light ? "#fff" : "#1f2328")'));
check(
  "保留脚本回退色",
  has(isFast ? 'fallbackColor: "#b35900"' : 'fallbackColor: "#1a7f37"'),
);

const failed = results.filter(([, ok]) => !ok);
for (const [name, ok, extra] of results) console.log(`${ok ? "PASS" : "FAIL"} ${name}${extra ? ` ${extra}` : ""}`);
console.log(`\n${results.length - failed.length}/${results.length} passed  ${path.basename(file)}`);
process.exit(failed.length ? 1 : 0);
