#!/usr/bin/env node
// 版本发布自动化：一条命令完成发布惯例的全部步骤。
//
//   node scripts/release.mjs 0.0.26 [--changelog "说明"] [--push]
//   node scripts/release.mjs --bump patch|minor|major [--changelog "…"]
//
// 步骤（发布惯例）：
//   ① 双脚本 @version 同步升版
//   ② assets/badges/version-*.json 同步（README 徽章数据源）
//   ③ git add + commit（chore(release) 提交）
//   ④ --push 时推送 main（凭据取自当前环境：GIT_ASKPASS / credential helper）
//   ⑤ SCRIPTCAT_PAT 存在时直调脚本猫 API 立即更新（不等 jsDelivr 缓存）
//
// 幂等：目标版本与当前相同时不做任何事。

import { readFileSync, writeFileSync } from "node:fs";
import { fileURLToPath, pathToFileURL } from "node:url";
import { dirname, join } from "node:path";
import { execFileSync } from "node:child_process";

const __dirname = dirname(fileURLToPath(import.meta.url));
const ROOT = join(__dirname, "..");

export const SCRIPTS = [
  "userscript/tobacco-mooc-fast.user.js",
  "userscript/tobacco-mooc-unattended.user.js",
];
export const BADGES = [
  "assets/badges/version-fast.json",
  "assets/badges/version-unattended.json",
];

export function parseVersion(code) {
  const m = code.match(/^\/\/\s*@version\s+(\S+)/m);
  if (!m) throw new Error("脚本缺少 @version");
  return m[1];
}

export function bumpVersion(version, part) {
  const [maj, min, pat] = version.split(".").map((n) => parseInt(n, 10));
  if ([maj, min, pat].some((n) => !Number.isFinite(n))) throw new Error(`非法版本号: ${version}`);
  if (part === "major") return `${maj + 1}.0.0`;
  if (part === "minor") return `${maj}.${min + 1}.0`;
  return `${maj}.${min}.${pat + 1}`;
}

export function applyVersion(code, version) {
  return code
    .replace(/^\/\/\s*@version\s+\S+/m, `// @version      ${version}`)
    .replace(/var SCRIPT_VERSION = "[^"]+";/, `var SCRIPT_VERSION = "${version}";`);
}

export function applyBadge(json, version) {
  const obj = JSON.parse(json);
  obj.message = `v${version}`;
  return JSON.stringify(obj);
}

export function computeRelease({ fastCode, unaCode, fastBadge, unaBadge, target }) {
  const current = parseVersion(fastCode);
  const unaVersion = parseVersion(unaCode);
  if (current !== unaVersion) throw new Error(`两脚本版本不一致: ${current} vs ${unaVersion}`);
  const version = target.startsWith("bump:") ? bumpVersion(current, target.slice(5)) : target;
  if (!/^\d+\.\d+\.\d+$/.test(version)) throw new Error(`非法目标版本: ${version}`);
  if (version === current) return { changed: false, version: current };
  return {
    changed: true,
    version,
    files: {
      [SCRIPTS[0]]: applyVersion(fastCode, version),
      [SCRIPTS[1]]: applyVersion(unaCode, version),
      [BADGES[0]]: applyBadge(fastBadge, version),
      [BADGES[1]]: applyBadge(unaBadge, version),
    },
  };
}

async function scriptcatSync({ uid, version, code, changelog, pat, fetchImpl = fetch }) {
  const cur = await (async () => {
    const res = await fetchImpl(`https://scriptcat.org/api/v2/scripts/${uid}/code`, {
      headers: { Authorization: `Bearer ${pat}` },
    });
    return (await res.json())?.data ?? {};
  })();
  if (cur.script?.version === version) return "skip";
  const res = await fetchImpl(`https://scriptcat.org/api/v2/scripts/${uid}/code`, {
    method: "PUT",
    headers: { Authorization: `Bearer ${pat}`, "Content-Type": "application/json" },
    body: JSON.stringify({ version, content: cur.content || "", code, changelog: changelog || `release ${version}` }),
  });
  const body = await res.json();
  if (body.code !== 0) throw new Error(`ScriptCat ${uid} 更新失败: ${JSON.stringify(body).slice(0, 200)}`);
  return "updated";
}

export async function runRelease({ target, changelog, push, pat, cwd = ROOT, exec = (...a) => execFileSync(...a, { encoding: "utf8" }), fetchImpl = fetch, write = (p, c) => writeFileSync(join(cwd, p), c) } = {}) {
  if (!target) throw new Error("缺少目标版本（显式版本号或 --bump part）");
  const fastCode = readFileSync(join(cwd, SCRIPTS[0]), "utf8");
  const unaCode = readFileSync(join(cwd, SCRIPTS[1]), "utf8");
  const fastBadge = readFileSync(join(cwd, BADGES[0]), "utf8");
  const unaBadge = readFileSync(join(cwd, BADGES[1]), "utf8");
  const rel = computeRelease({ fastCode, unaCode, fastBadge, unaBadge, target });
  if (!rel.changed) {
    console.log(`[SKIP] 已是 v${rel.version}，无版本变化`);
    return { changed: false, version: rel.version };
  }
  for (const [p, c] of Object.entries(rel.files)) write(p, c);
  console.log(`[OK] 版本 -> v${rel.version}（双脚本 + 徽章）`);
  const msg = `chore(release): v${rel.version}${changelog ? `\n\n${changelog}` : ""}`;
  exec("git", ["add", ...SCRIPTS, ...BADGES], { cwd });
  exec("git", ["commit", "-m", msg], { cwd });
  console.log(`[OK] 已提交: ${msg.split("\n")[0]}`);
  if (push) {
    exec("git", ["push", "origin", "main"], { cwd });
    console.log("[OK] 已推送 main");
  }
  if (pat) {
    for (const [uid, p] of [[9059, SCRIPTS[0]], [9058, SCRIPTS[1]]]) {
      const r = await scriptcatSync({ uid, version: rel.version, code: rel.files[p], changelog, pat, fetchImpl });
      console.log(`[OK] ScriptCat ${uid}: ${r}`);
    }
  } else {
    console.log("[NOTE] 未设置 SCRIPTCAT_PAT，跳过脚本猫即时同步（等 webhook + jsDelivr，最长约 12h）");
  }
  return { changed: true, version: rel.version };
}

async function main(argv) {
  const args = argv.slice(2);
  const flags = args.filter((a) => a.startsWith("--"));
  const rest = args.filter((a) => !a.startsWith("--"));
  let target = rest[0];
  const bumpIdx = flags.indexOf("--bump");
  if (bumpIdx !== -1 && flags[bumpIdx + 1] && !flags[bumpIdx + 1].startsWith("--")) {
    target = `bump:${flags[bumpIdx + 1]}`;
  } else if (flags.includes("--bump")) {
    target = "bump:patch";
  }
  const changelogIdx = flags.indexOf("--changelog");
  const changelog = changelogIdx !== -1 && flags[changelogIdx + 1] ? flags[changelogIdx + 1] : undefined;
  const push = flags.includes("--push");
  const pat = process.env.SCRIPTCAT_PAT;
  const rel = await runRelease({ target, changelog, push, pat });
  console.log(`[RELEASE] v${rel.version}${rel.changed ? "" : "（无变化）"}`);
}

if (process.argv[1] && import.meta.url === pathToFileURL(process.argv[1]).href) {
  main(process.argv).catch((e) => {
    console.error(`[FAIL] ${e.message}`);
    process.exit(1);
  });
}
