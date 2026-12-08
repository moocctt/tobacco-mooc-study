// 班级详情页回归：必须识别 class-detail 路由，展开班级课程，并回读班级完成态。
const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const scripts = ["fast", "unattended"].map((kind) => [kind, path.join(root, "userscript", `tobacco-mooc-${kind}.user.js`)]);

function loadEngine(file, fakeDate) {
  const src = fs.readFileSync(file, "utf8");
  const a = src.indexOf("  // src/token.js");
  const b = src.indexOf("  // src/panel.js");
  if (a < 0 || b < 0) throw new Error("engine block not found");
  const factory = new Function(
    "document", "window", "console", "location", "localStorage", "XMLHttpRequest", "fetch", "navigator", "setTimeout", "clearTimeout", "Date",
    src.slice(a, b) + "\n; return { createEngine };"
  );
  const noop = () => {};
  return {
    src,
    createEngine: factory(
      { addEventListener: noop, querySelector: () => null, querySelectorAll: [], documentElement: null, body: null, elementsFromPoint: () => [] },
      { addEventListener: noop, innerWidth: 1200, innerHeight: 800 },
      { log: noop, warn: noop, error: noop },
      { hash: "", reload: noop },
      { getItem: () => null },
      function () { this.setRequestHeader = noop; this.open = noop; this.send = noop; this.addEventListener = noop; },
      async () => ({ ok: false }),
      { userAgent: "node" },
      setTimeout, clearTimeout,
      fakeDate
    ).createEngine
  };
}

function makeEngine(file, { statusAt = () => 4, waitFinishMs = 1200 } = {}) {
  const logs = [];
  let clock = 0;
  const { src, createEngine } = loadEngine(file, { now: () => clock });
  let reportCalls = 0;
  let statusCalls = 0;
  let classCourseCalls = 0;
  const state = {
    running: false, stopFlag: false, course: "", section: "", round: 0, submitted: 0,
    prog: { secDone: 0, secTotal: 1, curFrac: 0, coursesDone: 0, coursesTotal: 1, sectionSec: 0, sectionTotalSec: 0, nestedDone: 0, nestedTotal: 0, etaMs: null }
  };
  const api = {
    req: async (method, p, _opts) => {
      if (p.endsWith("/course-front/register")) return [200, { name: "课一", versionId: "v1", register: true }];
      if (p.endsWith("/subject/chapter-progress")) {
        return [200, [{ courseChapterSections: [{
          referenceId: "s1", resourceId: "s1", sectionName: "视频一", sectionType: 6,
          progress: { finishStatus: reportCalls >= 2 ? 2 : 0, studyTotalTime: reportCalls >= 2 ? 180 : 0 }
        }] }]];
      }
      if (p.includes("/start-progress/")) return [200, { id: `log-${reportCalls}`, remainingTime: reportCalls < 2 ? 180 : 0 }];
      if (p.endsWith("/video-progress")) { reportCalls += 1; return [200, { finishStatus: reportCalls >= 2 ? 2 : 0 }]; }
      if (p.endsWith("/course-progress-update") || p.endsWith("/course-section-progress")) return [200, {}];
      if (p.endsWith("/course-info-progress")) return [200, [{ finishStatus: 2 }]];
      if (p.endsWith("/class-course/activity-list")) {
        classCourseCalls += 1;
        return [200, { items: [{ courseId: "c1", finishStatus: 0 }], recordCount: 1 }];
      }
      if (p.endsWith("/class-activity/activity-list")) return [200, { items: [], recordCount: 0 }];
      if (p.endsWith("/class-student/front/center-page")) {
        statusCalls += 1;
        return [200, { items: [{ classId: "class1", graduateStatus: statusAt(statusCalls) }], recordCount: 1 }];
      }
      throw new Error("unexpected path " + p);
    }
  };
  const engine = createEngine({
    api, state,
    config: {
      getStep: () => 90, backdateS: (s) => s, roundSleepMs: () => 0, roundsSlack: 5,
      roundHardCap: 5000, taskGapMs: () => 0, coursePageLabel: "本课程",
      waitFinishMs, waitFinishIntervalMs: 300
    },
    log: (m) => logs.push(m),
    ui: () => {},
    sleep: async (ms) => { clock += Math.max(0, Number(ms) || 0); },
    lock: null,
    currentBid: () => "",
    currentClass: () => "class1"
  });
  return { src, engine, counts: () => ({ reportCalls, statusCalls, classCourseCalls }), logs };
}

const results = [];
const check = (name, cond, extra) => results.push([name, !!cond, extra]);

(async () => {
  for (const [kind, file] of scripts) {
    const source = fs.readFileSync(file, "utf8");
    const routeFn = source.match(/function currentClassFromHash\(hash\) \{[\s\S]*?\n  \}/);
    check(`${kind}: 识别班级详情路由`, !!routeFn && new Function(routeFn[0] + "\n; return currentClassFromHash;")()("#/train-new/class-detail/class1") === "class1");

    {
      const { engine, counts, logs } = makeEngine(file, { statusAt: () => 4 });
      const r = await engine.runAll();
      check(`${kind}: 班级课程展开`, counts().classCourseCalls >= 1 && counts().reportCalls >= 2, JSON.stringify(counts()));
      check(`${kind}: 班级完成后确认`, r.ok === true && r.pending !== true, JSON.stringify(r));
      check(`${kind}: 回读班级完成态`, counts().statusCalls >= 1, JSON.stringify(counts()));
      check(`${kind}: 日志显示班级模式`, logs.some((m) => /班级详情页|班级/.test(m)), logs.join(" | "));
    }

    {
      const { engine, counts, logs } = makeEngine(file, { statusAt: () => 1, waitFinishMs: 600 });
      const r = await engine.runAll();
      check(`${kind}: 班级未结业不报完成`, r.ok === false && r.pending === true, JSON.stringify(r));
      check(`${kind}: 班级回读持续轮询`, counts().statusCalls >= 2, JSON.stringify(counts()));
      check(`${kind}: 提示班级待复核`, logs.some((m) => /尚未汇总|待复核|未结业/.test(m)), logs.join(" | "));
    }
  }

  for (const [name, ok, extra] of results) {
    console.log(`${ok ? "PASS" : "FAIL"} ${name}${ok ? "" : "  " + JSON.stringify(extra)}`);
  }
  const failed = results.filter((r) => !r[1]).length;
  console.log(`\n${results.length - failed}/${results.length} passed  class-finish.test.js`);
  process.exit(failed ? 1 : 0);
})().catch((e) => {
  console.error("THROW", e && (e.stack || e.message));
  process.exit(1);
});
