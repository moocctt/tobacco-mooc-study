// 恢复连续性回归：暂停后继续学习，面板进度应从上次位置接续（分母=全部可完成小节，
// 分子预置已完成数），而不是对「剩余工作」从 0% 重算。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node resume-progress.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const a = src.indexOf("  // src/token.js");
const b = src.indexOf("  // src/panel.js");
if (a < 0 || b < 0) throw new Error("engine block not found");

function makeEngine() {
  let clock = 0;
  const FakeDate = { now: () => clock };
  const factory = new Function(
    "document", "window", "console", "location", "localStorage", "XMLHttpRequest", "fetch", "navigator", "setTimeout", "clearTimeout", "Date",
    src.slice(a, b) + "\n; return { createEngine };"
  );
  const noop = () => {};
  const logs = [];
  const snaps = [];
  const state = {
    running: false, stopFlag: false, course: "", section: "", round: 0, submitted: 0, failed: 0,
    prog: { secDone: 0, secTotal: 0, curFrac: 0, coursesDone: 0, coursesTotal: 1, sectionSec: 0, sectionTotalSec: 0, nestedDone: 0, nestedTotal: 0, etaMs: null }
  };
  // s1 已完成（fin=2），s2 未学（total 180）
  const studied = { s1: 180, s2: 0 };
  let logIdSeq = 1;
  let currentSec = null;
  const api = {
    req: async (method, p, opts) => {
      if (p.endsWith("/human/task")) return [200, { items: [{ id: "t1", businessId: "c1", name: "课程一", status: 1, businessType: 1, sourceForm: 1, finishStatus: 0 }], total: 1 }];
      if (p.endsWith("/course-front/register")) return [200, { name: "课程一", versionId: "v1", register: true }];
      if (p.endsWith("/subject/chapter-progress")) {
        return [200, [{ courseChapterSections: [
          { referenceId: "s1", resourceId: "s1", sectionName: "视频一", sectionType: 6, progress: { finishStatus: 2, studyTotalTime: 180 } },
          { referenceId: "s2", resourceId: "s2", sectionName: "视频二", sectionType: 6, progress: { finishStatus: studied.s2 >= 180 ? 2 : 0, studyTotalTime: studied.s2 } }
        ] }]];
      }
      if (p.includes("/start-progress/")) {
        const id = p.split("/").pop();
        const rem = id === "s1" ? 0 : Math.max(0, 180 - studied.s2);
        return [200, { id: "log-" + logIdSeq++, remainingTime: rem }];
      }
      if (p.endsWith("/video-progress")) {
        studied[currentSec] = (studied[currentSec] || 0) + opts.data.studyTime;
        return [200, { finishStatus: studied[currentSec] >= 180 ? 2 : 0 }];
      }
      if (p.endsWith("/course-progress-update") || p.endsWith("/course-section-progress")) return [200, {}];
      throw new Error("unexpected path " + p);
    }
  };
  const wrapped = {
    req: async (method, p, opts) => {
      if (p.includes("/start-progress/")) currentSec = p.split("/").pop().split("?")[0];
      return api.req(method, p, opts);
    }
  };
  const createEngine = factory(
    { addEventListener: noop, querySelector: () => null, querySelectorAll: [], documentElement: null, body: null, elementsFromPoint: () => [] },
    { addEventListener: noop, innerWidth: 1200, innerHeight: 800 },
    { log: noop, warn: noop, error: noop },
    { hash: "", reload: noop },
    { getItem: () => null },
    function () { this.setRequestHeader = noop; this.open = noop; this.send = noop; this.addEventListener = noop; },
    async () => ({ ok: false }),
    { userAgent: "node" },
    setTimeout, clearTimeout,
    FakeDate
  ).createEngine;
  const engine = createEngine({
    api: wrapped, state,
    config: { getStep: () => 90, backdateS: (s) => s, roundSleepMs: () => 0, roundsSlack: 5, taskGapMs: () => 0, coursePageLabel: "本课程" },
    log: (m) => logs.push(m),
    ui: () => {
      const p = state.prog;
      const cf = p.secTotal ? Math.min(1, (p.secDone + p.curFrac) / p.secTotal) : 0;
      const ov = p.coursesTotal > 1 ? Math.min(1, (p.coursesDone + cf) / p.coursesTotal) : cf;
      snaps.push(Math.round(ov * 100));
    },
    sleep: async () => { clock += 1000; },
    lock: null, currentBid: () => "", playSection: null
  });
  return { engine, state, logs, snaps, studied: () => ({ ...studied }) };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  const { engine, state, logs, snaps, studied } = makeEngine();
  const r = await engine.runAll();
  check("续跑完成", r.ok === true, JSON.stringify(r));
  // 进度连续性：分母是全部可完成小节（2），首轮 UI 快照即从 50% 起步（s1 已完成占一半）
  check("课程发现后首个快照从接续位置起步（≥50%）", (() => { const nz = snaps.find((v) => v > 0); return nz !== undefined && nz >= 50; })(), JSON.stringify(snaps.slice(0, 4)));
  check("分母为全部可完成小节", state.prog.secTotal === 2, String(state.prog.secTotal));
  check("完成后分子分母归位", state.prog.secDone === 2 && snaps[snaps.length - 1] === 100, JSON.stringify({ secDone: state.prog.secDone, last: snaps[snaps.length - 1] }));
  check("未完成小节被真实上报", studied().s2 === 180, JSON.stringify(studied()));

  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r2) => !r2[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  ${path.basename(file)}`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && e.stack || e);
  process.exit(1);
});
