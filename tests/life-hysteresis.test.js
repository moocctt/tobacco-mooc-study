// 按钮生活化参照：总剩余口径不变，档位需连续稳定 3 秒；配额临界优先于时间类比。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node life-hysteresis.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

// 抽出 LIFE_BANDS + etaSense + stableLife 做行为级验证
const a = src.indexOf("    // 生活化档位：");
const b = src.indexOf("    function fmtEta(ms) {", a);
if (a < 0 || b < 0) throw new Error("life band block not found");
const snippet = src.slice(a, b);
const { etaSense, stableLife, LIFE_BANDS } = new Function(snippet + "\n; return { etaSense, stableLife, LIFE_BANDS };")();

check("档位表含完整九档", LIFE_BANDS.length === 9 && etaSense(0).includes("一眨眼") && etaSense(6e4).includes("一首歌") && etaSense(24 * 3600e3).includes("睡一觉"));
check("档位边界单调递增", LIFE_BANDS.every(([v], i) => i === 0 || v > LIFE_BANDS[i - 1][0]));
check("首档立即采纳", stableLife(30e3, 1000).includes("喝口水的功夫"));
check("单轮抖动不换档", stableLife(4 * 60e3, 1200).includes("喝口水的功夫"));
check("候选未稳 3 秒不换档", stableLife(4 * 60e3, 4100).includes("喝口水的功夫"));
check("连续稳定 3 秒换档", stableLife(4 * 60e3, 4200).includes("一首歌"));
check("候选被打断后重新计时", stableLife(30e3, 5000).includes("一首歌") && stableLife(4 * 60e3, 7000).includes("一首歌") && stableLife(4 * 60e3, 10001).includes("一首歌"));
check("ETA 缺失立即清空", stableLife(0, 11000) === "");

check("按钮文案带「预计还需」前缀", src.includes("`预计还需约 ${life}`"));
check("配额临界优先于 ETA", src.includes('dayQuotaNotified ? "🌙 今天已到上限，明天继续" : "⏳ 今天快到上限，明天继续"') && src.includes("quotaSoon ? quotaText : stableLife("));
check("副行仍保留精确 ETA", src.includes("fmtEta(p.etaMs)"));

for (const [name, ok, extra] of results) {
  console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
}
const failed = results.filter((r) => !r[1]).length;
console.log(`\n${results.length - failed}/${results.length} passed  ${path.basename(file)}`);
process.exit(failed ? 1 : 0);
