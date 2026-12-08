// 课程层结算回归：小节完成后必须对齐前端同步请求，并回读 course-info-progress；
// 课程层未确认前不能报告“全部完成”。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node course-finish.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const a = src.indexOf("  // src/token.js");
const b = src.indexOf("  // src/panel.js");
if (a < 0 || b < 0) throw new Error("engine block not found");

function makeEngine({ courseFinishAt = () => 2, remAt = (t, n) => (n < 2 ? 180 : 0), studyAt = (t, n) => (n < 2 ? 0 : 180), sectionFinishAt = (t, n) => (n < 2 ? 1 : 2), waitFinishMs = 1200 } = {}) {
  let clock = 0;
  let reportCalls = 0;
  let courseInfoCalls = 0;
  let progressUpdates = 0;
  const syncCalls = [];
  const FakeDate = { now: () => clock };
  const factory = new Function(
    "document", "window", "console", "location", "localStorage", "XMLHttpRequest", "fetch", "navigator", "setTimeout", "clearTimeout", "Date",
    src.slice(a, b) + "\n; return { createEngine };"
  );
  const noop = () => {};
  const logs = [];
  const state = {
    running: false, stopFlag: false, course: "", section: "", round: 0, submitted: 0,
    prog: { secDone: 0, secTotal: 1, curFrac: 0, coursesDone: 0, coursesTotal: 1, sectionSec: 0, sectionTotalSec: 0, nestedDone: 0, nestedTotal: 0, etaMs: null }
  };
  const api = {
    req: async (method, p, opts) => {
      if (p.endsWith("/course-front/register")) return [200, { name: "课程一", versionId: "v1", register: true }];
      if (p.endsWith("/subject/chapter-progress")) {
        return [200, [{ courseChapterSections: [{
          referenceId: "s1", resourceId: "r1", sectionName: "视频一", sectionType: 6,
          progress: { finishStatus: sectionFinishAt(clock, reportCalls), studyTotalTime: studyAt(clock, reportCalls) }
        }] }]];
      }
      if (p.includes("/start-progress/")) return [200, { id: "log-" + String(reportCalls), remainingTime: remAt(clock, reportCalls) }];
      if (p.endsWith("/video-progress")) {
        reportCalls += 1;
        return [200, { finishStatus: sectionFinishAt(clock, reportCalls) }];
      }
      if (p.endsWith("/course-progress-update")) { progressUpdates += 1; return [200, {}]; }
      if (p.endsWith("/course-section-progress")) { syncCalls.push(opts && opts.data); return [200, {}]; }
      if (p.endsWith("/course-info-progress")) {
        courseInfoCalls += 1;
        return [200, [{ finishStatus: courseFinishAt(clock, courseInfoCalls) }]];
      }
      throw new Error("unexpected path " + p);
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
    api, state,
    config: {
      getStep: () => 90, backdateS: (s) => s, roundSleepMs: () => 0, roundsSlack: 5,
      roundHardCap: 5000, taskGapMs: () => 0, coursePageLabel: "本课程",
      waitFinishMs, waitFinishIntervalMs: 300
    },
    log: (m) => logs.push(m),
    ui: noop,
    sleep: async (ms) => { clock += Math.max(0, Number(ms) || 0); },
    lock: null,
    currentBid: () => "c1",
    playSection: null
  });
  return { engine, logs, syncCalls, counts: () => ({ reportCalls, courseInfoCalls, progressUpdates }) };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  {
    const { engine, logs, syncCalls, counts } = makeEngine({
      courseFinishAt: (t, n) => (n < 3 ? 1 : 2)
    });
    const r = await engine.runAll();
    check("课程层滞后后确认完成", r.ok === true && r.pending !== true, JSON.stringify(r));
    check("批量同步全部小节", syncCalls.some((d) => d && d.courseId === "c1" && d.resourceIds === "r1"), JSON.stringify(syncCalls));
    check("回读课程完成态", counts().courseInfoCalls >= 3, JSON.stringify(counts()));
    check("确认完成后才写完成日志", logs.some((m) => /平台已完成汇总/.test(m)) && logs.some((m) => /本课程\/专题处理完毕/.test(m)), logs.join(" | "));
  }

  {
    const { engine, logs, syncCalls, counts } = makeEngine({
      courseFinishAt: () => 1,
      waitFinishMs: 600
    });
    const r = await engine.runAll();
    check("课程层未汇总时不报完成", r.ok === false && r.pending === true, JSON.stringify(r));
    check("超时前持续只读回读", counts().courseInfoCalls >= 2, JSON.stringify(counts()));
    check("仍发出批量同步", syncCalls.some((d) => d && d.resourceIds === "r1"), JSON.stringify(syncCalls));
    check("提示稍后复核而非重学", logs.some((m) => /尚未汇总/.test(m)) && logs.some((m) => /不需要重学|不必重新学习|稍后刷新复核/.test(m)), logs.join(" | "));
  }

  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  ${path.basename(file)}`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && (e.stack || e.message));
  process.exit(1);
});
