// 班级结业缺口回归：课程全部完成后，班级仍可能因必修考试/活动未通过而不结业
// （“视频显示复习但专题未完成”的真机根因）。面板应直接点名缺口，而不是只等刷新复核。
const fs = require("fs");

const file = process.argv[2] || "tobacco-mooc-fast.user.js";
const src = fs.readFileSync(file, "utf8");
const start = src.indexOf("  // src/token.js");
const end = src.indexOf("  // src/panel.js");
if (start < 0 || end < 0) throw new Error("engine block not found");
const engineSrc = src.slice(start, end);

const factory = new Function(
  "document", "window", "console", "location", "localStorage", "XMLHttpRequest", "fetch", "navigator", "setTimeout", "clearTimeout",
  engineSrc + "\n; return { createEngine, API, DONE, SKIP, MEDIA, NESTED };"
);

const noop = () => {};
const createEngine = factory(
  { addEventListener: noop, querySelector: () => null, querySelectorAll: () => [], documentElement: null, body: null, elementsFromPoint: () => [] },
  { addEventListener: noop, innerWidth: 1200, innerHeight: 800 },
  { log: noop, warn: noop, error: noop },
  { hash: "", reload: noop },
  null,
  function () { this.setRequestHeader = noop; this.open = noop; this.send = noop; this.addEventListener = noop; },
  async () => ({ ok: false, status: 0 }),
  { wakeLock: { request: async () => ({ addEventListener: noop }) } },
  setTimeout, clearTimeout
).createEngine;

const done = { cdv1: true };   // 唯一小节平台已记完成
const secs = {
  cd: [{ id: "cdv1", rid: "cdv1", type: 6, name: "已完成视频", total: 60, required: 1 }]
};

const state = {
  running: false, stopFlag: false, course: "", section: "", round: 0, submitted: 0,
  collapsed: false, pinned: false, stacked: false,
  prog: { secDone: 0, secTotal: 0, curFrac: 0, coursesDone: 0, coursesTotal: 0, sectionSec: 0, sectionTotalSec: 0, etaMs: null, nestedDone: 0, nestedTotal: 0 }
};
const calls = [];
const logs = [];
const played = [];

const api = {
  req: async (method, path, opts) => {
    calls.push(path);
    const params = (opts && opts.params) || {};
    if (path.endsWith("/class-course/activity-list")) {
      return [200, { items: [{ courseId: "cd", courseFinishStatus: 1, required: 1 }], recordCount: 1 }];
    }
    if (path.endsWith("/class-activity/activity-list")) {
      if (Number(params.flag) === 1) return [200, { items: [{ businessId: "exam9", id: "a9" }, { businessId: "exam8", id: "a8" }], recordCount: 2 }];
      return [200, { items: [{ activitySections: [{ name: "廉政知识测试", businessType: 1, required: 1, businessId: "examX", classStudentSectionProgress: { finishStatus: 1, status: 4 } }] }] }];
    }
    if (path.endsWith("/count-course-info")) {
      return [200, { requiredCompleteCount: 11, requiredCount: 11 }];
    }
    if (path.endsWith("/basic-by-ids")) {
      return [200, [{ id: "exam9", name: "期末考试", examRecord: false }, { id: "exam8", name: "历年补考", examRecord: true }]];
    }
    if (path.endsWith("/course-front/register")) {
      if (!secs[params.courseId]) throw new Error("未知课程 " + params.courseId);
      return [200, { versionId: "v1", register: true }];
    }
    if (path.endsWith("/subject/chapter-progress")) {
      const list = secs[params.courseId] || [];
      return [200, [{ courseChapterSections: list.map((s) => ({
        referenceId: s.id, resourceId: s.rid, sectionName: s.name, sectionType: s.type,
        required: s.required,
        progress: { finishStatus: done[s.id] ? 2 : 0, studyTotalTime: done[s.id] ? s.total : 0, lessonLocation: done[s.id] ? s.total : 0 }
      })) }]];
    }
    if (path.endsWith("/course-info-progress")) return [200, [{ finishStatus: 2 }]];
    if (path.endsWith("/center-page")) {
      return [200, { items: [{ classId: "cls1", graduateStatus: 1 }] }];
    }
    throw new Error("引擎不应调用 " + path);
  }
};

const config = {
  getStep: () => 30,
  backdateS: (s) => s,
  roundSleepMs: () => 0,
  roundsSlack: 10,
  taskGapMs: () => 0,
  coursePageLabel: "本课程"
};

const engine = createEngine({
  api, state, config,
  log: (m) => logs.push(m),
  ui: noop,
  sleep: async () => {},
  lock: null,
  currentBid: () => "",
  currentClass: () => "cls1",
  playSection: async (sec) => { played.push(sec.id); done[sec.id] = true; return [true, "播放完成"]; },
  playDoc: async (sec) => { played.push(sec.id); done[sec.id] = true; return [true, "平台已记录完成"]; },
  settleWith: async () => true
});

const out = [];
const check = (label, got, want) => {
  const ok = JSON.stringify(got) === JSON.stringify(want);
  out.push(`${ok ? "PASS" : "FAIL"} ${label}: got ${JSON.stringify(got)}${ok ? "" : ` want ${JSON.stringify(want)}`}`);
};

(async () => {
  await engine.runAll();

  const joined = logs.join("\n");
  check("课程完成统计", /🎯 班级必修课程 11\/11 已全部完成/.test(joined), true);
  check("结业缺口点名", /🔒 结业还差 2 项考试\/活动：考试《廉政知识测试》、考试《期末考试》；不代处理，需本人完成/.test(joined), true);
  check("已通过考试不点名", !joined.includes("历年补考"), true);
  check("缺口查询只读", calls.every((p) => !/video-progress|doc-progress|start-progress|course-section-progress/.test(p)), true);
  check("不重复播放已完成课程", played, []);
  check("查询结业考试详情", calls.filter((p) => p.endsWith("/basic-by-ids")).length, 1);

  console.log(out.join("\n"));
  const failed = out.filter((l) => l.startsWith("FAIL")).length;
  console.log(`\n${out.length - failed}/${out.length} passed`);
  process.exit(failed ? 1 : 0);
})().catch((e) => { console.error("THROW", e && e.message); process.exit(1); });
