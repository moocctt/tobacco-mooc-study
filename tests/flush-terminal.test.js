// 终报补发回归：学时已被旧版本刷满（rem=0）但缺 flush 终报时，
// 重跑必须补发 flush=true 终报并结算，而不是误报「未入账」停止整批。
const fs = require("fs");
const path = require("path");

const file = process.argv[2];
if (!file) throw new Error("usage: node flush-terminal.test.js <userscript>");
const src = fs.readFileSync(file, "utf8");
const a = src.indexOf("  // src/token.js");
const b = src.indexOf("  // src/panel.js");
if (a < 0 || b < 0) throw new Error("engine block not found");

function makeEngine({ remAt, studyAt, flushFlipsFinish = true, finishAt = () => 0 }) {
  let clock = 0;
  let reportCalls = 0;
  let flushCalls = 0;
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
  let finishState = 0;
  let lastFlushData = null;
  const api = {
    req: async (method, p, opts) => {
      if (p.endsWith("/course-front/register")) return [200, { name: "课程一", versionId: "v1", register: true }];
      if (p.endsWith("/subject/chapter-progress")) {
        return [200, [{ courseChapterSections: [{
          referenceId: "s1", resourceId: "s1", sectionName: "视频一", sectionType: 6,
          progress: { finishStatus: finishState || finishAt(clock, reportCalls), studyTotalTime: studyAt(clock, reportCalls) }
        }] }]];
      }
      if (p.includes("/start-progress/")) return [200, { id: "log-" + String(reportCalls), remainingTime: remAt(clock, reportCalls) }];
      if (p.endsWith("/video-progress")) {
        reportCalls += 1;
        const flush = opts && opts.data && opts.data.flush;
        if (flush === "true") {
          flushCalls += 1;
          lastFlushData = opts.data;
          if (flushFlipsFinish) finishState = 2;
        }
        return [200, { finishStatus: finishState }];
      }
      if (p.endsWith("/course-progress-update") || p.endsWith("/course-section-progress")) return [200, {}];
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
      roundHardCap: 5000, taskGapMs: () => 0, coursePageLabel: "本课程"
    },
    log: (m) => logs.push(m),
    ui: noop,
    sleep: async (ms) => { clock += Math.max(0, Number(ms) || 0); },
    lock: null,
    currentBid: () => "c1",
    playSection: null
  });
  return { engine, state, logs, reportCalls: () => reportCalls, flushCalls: () => flushCalls, lastFlushData: () => lastFlushData };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  // 1) 旧版刷满（rem=0、服务端 fin=1、studied=360）：必须补发一次 flush=true 终报并完成
  {
    const { engine, logs, flushCalls, reportCalls, lastFlushData } = makeEngine({
      remAt: () => 0,
      studyAt: () => 360,
      flushFlipsFinish: true
    });
    const r = await engine.runAll();
    check("旧版刷满场景补发终报", flushCalls() === 1, JSON.stringify({ flush: flushCalls(), reports: reportCalls() }));
    check("补发后核验通过完成", r.ok === true && r.creditHit === false, JSON.stringify(r));
    check("日志说明补发原因", logs.some((m) => /终报/.test(m)), logs.join(" | "));
    check("零上报轮次（只补终报）", reportCalls() === 1, String(reportCalls()));
    check("补发参数正确（studyTime=0/全长/flush=true）", (() => { const d = lastFlushData(); return d && d.studyTime === 0 && d.lessonLocation === 360 && d.resourceTotalTime === 360 && d.flush === "true"; })(), JSON.stringify(lastFlushData()));
  }

  // 2) 终报补发了但平台仍未结算：如实报未入账（不谎报完成），且不无限重试
  {
    const { engine, flushCalls } = makeEngine({
      remAt: () => 0,
      studyAt: () => 360,
      flushFlipsFinish: false
    });
    const r = await engine.runAll();
    check("平台未结算时如实报未入账", r.creditHit === true && r.ok === false, JSON.stringify(r));
    check("终报只补发一次", flushCalls() === 1, String(flushCalls()));
  }

  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  ${path.basename(file)}`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && e.stack || e);
  process.exit(1);
});
