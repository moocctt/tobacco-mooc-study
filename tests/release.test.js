// 发布自动化回归：版本解析/升版、双脚本与徽章同步、幂等（同版本跳过）。
const fs = require("fs");
const path = require("path");
const { pathToFileURL } = require("url");

const file = path.join(__dirname, "..", "scripts", "release.mjs");
const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  const m = await import(pathToFileURL(file).href);
  const { parseVersion, bumpVersion, applyVersion, applyBadge, computeRelease } = m;

  check("解析 @version", parseVersion("// @version      0.0.25\n// x") === "0.0.25");
  check("applyVersion 重写 @version", applyVersion("// @version      0.0.25\n// x", "0.0.26").includes("@version      0.0.26"));
  check("applyVersion 同步面板版本常量", applyVersion('var SCRIPT_VERSION = "0.0.25";', "0.0.26").includes('var SCRIPT_VERSION = "0.0.26";'));
  check("applyBadge 重写 message", JSON.parse(applyBadge('{"label":"L","message":"v0.0.25"}', "0.0.26")).message === "v0.0.26");
  check("patch 升版", bumpVersion("0.0.25", "patch") === "0.0.26");
  check("minor 升版", bumpVersion("0.0.25", "minor") === "0.1.0");
  check("major 升版", bumpVersion("0.0.25", "major") === "1.0.0");

  const rel = computeRelease({
    fastCode: "// @version      0.0.25\n// fast",
    unaCode: "// @version      0.0.25\n// una",
    fastBadge: JSON.stringify({ label: "⚡ 快速刷课", message: "v0.0.25", color: "B35900" }),
    unaBadge: JSON.stringify({ label: "▶ 无人值守", message: "v0.0.25", color: "1a7f37" }),
    target: "0.0.26",
  });
  check("发布标记 changed", rel.changed === true);
  check("目标版本正确", rel.version === "0.0.26");
  check("双脚本版本同步", rel.files[m.SCRIPTS[0]].includes("@version      0.0.26") && rel.files[m.SCRIPTS[1]].includes("@version      0.0.26"));
  check("徽章版本同步", JSON.parse(rel.files[m.BADGES[0]]).message === "v0.0.26" && JSON.parse(rel.files[m.BADGES[1]]).message === "v0.0.26");
  check("徽章颜色保留", JSON.parse(rel.files[m.BADGES[0]]).color === "B35900");
  const relSame = computeRelease({
    fastCode: "// @version      0.0.26\n// fast",
    unaCode: "// @version      0.0.26\n// una",
    fastBadge: "{}", unaBadge: "{}",
    target: "0.0.26",
  });
  check("同版本幂等跳过", relSame.changed === false && relSame.version === "0.0.26");

  check("支持 --bump 写法", computeRelease({ fastCode: "// @version      0.0.25", unaCode: "// @version      0.0.25", fastBadge: "{}", unaBadge: "{}", target: "bump:minor" }).version === "0.1.0");

  // CI 集成契约：runner 已注册、workflow 存在性不在此验证（发布为本机操作）
  const runnerSrc = fs.readFileSync(path.join(__dirname, "runner.js"), "utf8");
  check("runner 注册 release 测试", runnerSrc.includes("release.test.js"));


  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  release.test.js`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && e.stack || e);
  process.exit(1);
});
