// ETA 断言按脚本分流：两个脚本都保留可感知 ETA（快刷按实测上报速率外推，带 1100ms 下限）。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node eta.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const isFast = /fast/.test(path.basename(file));

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

if (isFast) {
  check("快刷不定义 etaSense（生活化参照已移除）", !/function etaSense\(/.test(src));
  check("快刷定义 fmtEta", /function fmtEta\(/.test(src));
  check("快刷状态与进度携带 etaMs", /etaMs/.test(src));
  check("快刷副行插入 ETA", /fmtEta\(p\.etaMs\)/.test(src));
  check("快刷副行仍显示轮次", /if \(state2\.round\) bits\.push/.test(src));
  check("快刷副行仍显示已报秒数", /bits\.push\(`\$\{submittedWord\} \$\{/.test(src));
  check("进度更新接收计时起点", /setSectionProgress\(submitted, total, secT0/.test(src));
  check("首轮快速提交也给出 ETA 下限", /Math\.max\(1100, remaining \/ \(p\.sectionSec \/ elapsed\)\)/.test(src));
  check("不再用 title 兜底完整副行", !/subEl\.title =/.test(src));
} else {
  const a = src.indexOf("    function fmtEta(ms) {");
  const b = src.indexOf("    function ui() {", a);
  if (a < 0 || b < 0) throw new Error("eta functions not found");
  const snippet = src.slice(a, b);
  const { fmtEta } = new Function(snippet + "\n; return { fmtEta };")();

  check("47 分钟显示精确预估", fmtEta(47 * 60e3) === "约 47 分钟", fmtEta(47 * 60e3));
  check("8 秒显示精确预估", fmtEta(8e3) === "约 8 秒", fmtEta(8e3));
  check("不足 1 秒仍不显示", fmtEta(500) === "", fmtEta(500));
  check("不再用 title 兜底完整副行", !/subEl\.title =/.test(src));
  check("首轮快速提交也给出 ETA 下限", /Math\.max\(1100, remaining \/ \(p\.sectionSec \/ elapsed\)\)/.test(src));
}

for (const [name, ok, extra] of results) {
  console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
}
const failed = results.filter((r) => !r[1]).length;
console.log(`\n${results.length - failed}/${results.length} passed  ${path.basename(file)}`);
process.exit(failed ? 1 : 0);
