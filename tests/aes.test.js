// AES-128-ECB 回归：课程库课程（clientType=0）上报必须全字段 AES（无 encrypt 字段），
// 我的课程（clientType=1）保持 encrypt=false 明文。密钥硬编码于 app.js 统一加解密拦截器。
const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const file = path.join(root, "userscript", "tobacco-mooc-fast.user.js");
const src = fs.readFileSync(file, "utf8");
const a = src.indexOf("  // src/aes.js");
const b = src.indexOf("  // src/api.js");
if (a < 0 || b < 0) throw new Error("aes markers not found");
const block = src.slice(a, b);
const body = `"use strict";\nreturn (() => {\n${block}\nreturn { aesEncrypt, buildReportData, AES_KEY };\n})();`;
const { aesEncrypt, buildReportData, AES_KEY } = new Function(body)();

let failed = 0;
const check = (name, cond, extra) => {
  if (!cond) failed++;
  console.log(`${cond ? "PASS" : "FAIL"} ${name}${cond ? "" : extra ? " -> " + extra : ""}`);
};

// 已知明文-密文对（AES-128-ECB，key=d8cg8gVakEq9Agup，由 Python pycryptodome 生成）
const vectors = [
  ["hello-world", "7srQl4peTcO+wZ6uxahpgg=="],
  ["test-section-1", "YDW0980wbRDjaKUI1AAJkg=="],
  ["9876543210", "770pNBNIE9fEaeDN3uPTKg=="],
  ["studyTime", "L0ibix/3X/Q29XKO3Z2atg=="],
  ["lessonLocation", "BlW7B+uAtpgGqyud8JPmWA=="],
  ["15", "9WmtFI3crVRw/Z9szlnI/A=="],
  ["17", "H2gqYntH0MGiWNX27t9smQ=="],
];
for (const [plain, want] of vectors) {
  const got = aesEncrypt(plain, AES_KEY);
  check(`aesEncrypt(${JSON.stringify(plain)})`, got === want, `${got} want ${want}`);
}
check("空值返回空串", aesEncrypt("", AES_KEY) === "" && aesEncrypt(null, AES_KEY) === "");

// buildReportData 明文分支（我的课程 clientType=1）
const plain = buildReportData(false, { logId: "abc", studyTime: 90, flush: "true" }, "some-uuid");
check("我的课程带 encrypt=false", plain.encrypt === "false");
check("我的课程字段原样透传", plain.logId === "abc" && plain.studyTime === 90 && plain.flush === "true");
check("我的课程无 organizationId", !("organizationId" in plain));
check("我的课程无 singleMark", !("singleMark" in plain));

// buildReportData 加密分支（课程库 clientType=0）
const enc = buildReportData(true, { logId: "abc", studyTime: 90, lessonLocation: 90, resourceTotalTime: 100 }, "some-uuid");
check("课程库无 encrypt 字段", !("encrypt" in enc));
check("课程库 logId 加密", enc.logId === aesEncrypt("abc", AES_KEY), enc.logId);
check("课程库 studyTime 加密", enc.studyTime === aesEncrypt("90", AES_KEY), enc.studyTime);
check("课程库 resourceTotalTime 加密", enc.resourceTotalTime === aesEncrypt("100", AES_KEY), enc.resourceTotalTime);
check("课程库 organizationId=1 加密", enc.organizationId === aesEncrypt("1", AES_KEY), enc.organizationId);
check("课程库 singleMark 加密", enc.singleMark === aesEncrypt("some-uuid", AES_KEY), enc.singleMark);
check("课程库空值字段被跳过", !("flush" in enc));

// 双脚本 AES 实现一致
const srcU = fs.readFileSync(path.join(root, "userscript", "tobacco-mooc-unattended.user.js"), "utf8");
const aU = srcU.indexOf("  // src/aes.js");
const bU = srcU.indexOf("  // src/api.js");
if (aU < 0 || bU < 0) throw new Error("unattended aes markers not found");
const blockU = srcU.slice(aU, bU);
check("双脚本 AES 实现一致", blockU.replace(/\s+/g, "") === block.replace(/\s+/g, ""));

console.log(`\n${failed ? failed + " 个失败" : "全部通过"}`);
process.exit(failed ? 1 : 0);
