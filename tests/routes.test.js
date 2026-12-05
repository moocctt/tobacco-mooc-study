// 路由识别回归：三种课程/专题详情页路由都必须解析出 businessId（刷任意专题的入口）。
const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const file = path.join(root, "userscript", "tobacco-mooc-fast.user.js");
const src = fs.readFileSync(file, "utf8");
const m = src.match(/function currentBidFromHash\(hash\) \{[\s\S]*?\n  \}/);
if (!m) throw new Error("currentBidFromHash not found");
const fn = new Function(m[0] + "\n; return currentBidFromHash;")();

const cases = [
  ["#/study/course/detail/1&8a7c1075538e91720153acfd8a5134df", "8a7c1075538e91720153acfd8a5134df"],
  ["#/study/subject/detail/3126e031-7ef9-4385-9434-4f5d3a1fcb7b", "3126e031-7ef9-4385-9434-4f5d3a1fcb7b"],
  ["#/study/subject/link-pc/3126e031-7ef9-4385-9434-4f5d3a1fcb7b", "3126e031-7ef9-4385-9434-4f5d3a1fcb7b"],
  ["#/study/course/detail/8aaff899-67d0-1234-9abc-def012345678", "8aaff899-67d0-1234-9abc-def012345678"],
  ["#/home", ""],
  ["#/train-new/class-detail/62b9090a-1b12-478d-9aa2-f17bbe48286b", ""],
];

let failed = 0;
for (const [h, want] of cases) {
  const got = fn(h) || "";
  const ok = got === want;
  if (!ok) failed++;
  console.log(`${ok ? "PASS" : "FAIL"} ${h} -> ${got || "(空)"}${ok ? "" : " want " + want}`);
}
// 双脚本路由必须一致
const srcU = fs.readFileSync(path.join(root, "userscript", "tobacco-mooc-unattended.user.js"), "utf8");
const mU = srcU.match(/function currentBidFromHash\(hash\) \{[\s\S]*?\n  \}/);
const same = mU && mU[0].replace(/\s+/g, "") === m[0].replace(/\s+/g, "");
console.log(`${same ? "PASS" : "FAIL"} 双脚本路由函数一致`);
failed += same ? 0 : 1;
console.log(`\n${cases.length + 1 - failed}/${cases.length + 1} passed`);
process.exit(failed ? 1 : 0);
