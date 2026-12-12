// 双脚本一致性闸门：fast 与 unattended 是两个独立脚本（不合并），但共享层必须逐字相同。
// 起因：同一次修复要改两遍，改动漏写一份时没有任何测试会红（预扫描三元组 bug 就是这样漏的）。
// 这条测试把「共享层不许漂移」变成可执行契约：不同步 -> 失败并指出哪个块、第几行。
const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const FAST = path.join(root, "userscript", "tobacco-mooc-fast.user.js");
const UNATT = path.join(root, "userscript", "tobacco-mooc-unattended.user.js");

// 允许两份不同的块：引擎/面板/路由有真实差异，入口与 player 各自独有
const VARIANT_BLOCKS = new Set(["engine.js", "panel.js", "routes.js", "entry-fast.js", "player.js", "entry-unattended.js"]);

function blocks(file) {
  const lines = fs.readFileSync(file, "utf8").split("\n");
  const out = [];
  let current = null;
  for (let i = 0; i < lines.length; i++) {
    const m = lines[i].match(/^\s*\/\/ src\/(.+)$/);
    if (m) {
      current = { name: m[1], from: i + 2, body: [] }; // 1-based 起始行
      out.push(current);
      continue;
    }
    if (current) current.body.push(lines[i]);
  }
  for (const b of out) b.text = b.body.join("\n").trim();
  return out;
}

const fast = blocks(FAST);
const unatt = blocks(UNATT);
let failed = 0;
const check = (name, got, want) => {
  const ok = JSON.stringify(got) === JSON.stringify(want);
  console.log(`${ok ? "ok" : "not ok"} - ${name}${ok ? "" : `\n  got:  ${JSON.stringify(got)}\n  want: ${JSON.stringify(want)}`}`);
  if (!ok) failed++;
};

// 1) 两份脚本的块顺序必须稳定：块被删/改名时立刻暴露，而不是让后面的断言静默跳过
check("fast 块序列", fast.map((b) => b.name), [
  "token.js", "constants.js", "util.js", "aes.js", "api.js", "engine.js",
  "lock.js", "guard.js", "panel.js", "routes.js", "entry-fast.js",
]);
check("unattended 块序列", unatt.map((b) => b.name), [
  "token.js", "constants.js", "util.js", "aes.js", "api.js", "engine.js",
  "lock.js", "guard.js", "panel.js", "player.js", "routes.js", "entry-unattended.js",
]);

// 2) 两块必须都存在，否则「共享层一致」会退化成空集合比较（恒真）
const shared = fast.map((b) => b.name).filter((n) => unatt.some((u) => u.name === n) && !VARIANT_BLOCKS.has(n));
check("共享块数量", shared.length, 7);

// 3) 逐块逐字比对：不同步时给出块名与行号，直接指到要改的位置
const unattByName = new Map(unatt.map((b) => [b.name, b]));
for (const name of shared) {
  const a = fast.find((b) => b.name === name);
  const b = unattByName.get(name);
  if (a.text !== b.text) {
    const al = a.text.split("\n");
    const bl = b.text.split("\n");
    let first = -1;
    for (let i = 0; i < Math.max(al.length, bl.length); i++) {
      if (al[i] !== bl[i]) { first = i; break; }
    }
    const where = first < 0 ? "行数不同" : `首次差异在块内第 ${first + 1} 行（fast ${a.from + first} / unatt ${b.from + first}）`;
    check(`共享块一致：${name}`, where, "两份逐字相同");
    continue;
  }
  check(`共享块一致：${name}`, true, true);
}

// 4) 反向护栏：新增的「本该共享却各写一份」的块必须走显式登记，不能默默漂移
const unknown = fast
  .map((b) => b.name)
  .filter((n) => !VARIANT_BLOCKS.has(n) && !unatt.some((u) => u.name === n));
check("fast 独有块（应登记为变体）", unknown, []);


// 5) engine 块内部：两份有真实差异，但**大部分函数必须逐字相同**。
//    今天的预扫描 bug 正落在 engine 的调用点：整块被列为「变体」后就没有任何东西拦得住漂移。
//    约定：同名函数默认必须一致；有真实差异的函数在此显式登记，新增差异必须登记才能通过。
const ENGINE_VARIANT_FNS = new Set(["openCourse", "doSection", "runCourseInner", "runAll"]);
const ENGINE_FAST_ONLY = new Set(["sectionSnapshot", "verifyStudyCredited"]);

function engineFns(blockText) {
  const out = [];
  let cur = null;
  for (const line of blockText.split("\n")) {
    const m = line.match(/^    (?:async )?function ([A-Za-z0-9_]+)\s*\(/); // 仅 engine 块内一层缩进的顶层函数
    if (m) {
      if (cur) cur.text = cur.body.join("\n").trim();
      cur = { name: m[1], body: [] };
      out.push(cur);
      continue;
    }
    if (cur) cur.body.push(line);
  }
  if (cur) cur.text = cur.body.join("\n").trim();
  return out;
}

const fastEngine = fast.find((b) => b.name === "engine.js");
const unattEngine = unattByName.get("engine.js");
const aFns = engineFns(fastEngine.text);
const bFns = engineFns(unattEngine.text);
const bByName = new Map(bFns.map((f) => [f.name, f]));

const drifted = [];
for (const f of aFns) {
  const g = bByName.get(f.name);
  if (!g) {
    if (!ENGINE_FAST_ONLY.has(f.name)) drifted.push(`${f.name}（仅 fast 有，未登记）`);
    continue;
  }
  if (f.text === g.text) continue;
  if (!ENGINE_VARIANT_FNS.has(f.name)) drifted.push(`${f.name}（同名函数已分叉，未登记为变体）`);
}
for (const g of bFns) {
  if (!aFns.some((f) => f.name === g.name)) drifted.push(`${g.name}（仅 unattended 有，未登记）`);
}
check("engine 内同名函数未登记分叉", drifted, []);

// 反向：登记过的变体函数若被改成一致（例如把两份手工合并回去），也要提醒更新登记表，
// 否则白名单会越攒越多、逐渐失效。
const staleVariants = [...ENGINE_VARIANT_FNS].filter((n) => {
  const a = aFns.find((f) => f.name === n);
  const b = bByName.get(n);
  return a && b && a.text === b.text;
});
check("变体登记表无失效项", staleVariants, []);

const engineShared = aFns.filter((f) => bByName.has(f.name) && !ENGINE_VARIANT_FNS.has(f.name)).length;
console.log(`engine 共享函数 ${engineShared} 个逐字一致，${ENGINE_VARIANT_FNS.size} 个已登记变体`);

if (failed) throw new Error(`${failed} 项双脚本一致性检查失败`);
console.log(`共享层 ${shared.length} 块逐字一致`);
