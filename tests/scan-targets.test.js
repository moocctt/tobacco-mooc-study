// 预扫描回归：任务模式先逐课扫描章节，快速锁定必修未完成的课程/小节并排到最前先学；
// 已学完待结算的课程单独提示。扫描本身只读（register + chapter-progress），不产生上报。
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

// 任务顺序故意打乱：c3（仅选修未完成）在前，c2（全学完待结算）居中，c1（必修未完成）在后。
// 预扫描后应按 c1 → c3 → c2 的顺序处理。
const secs = {
  c1: [{ id: "c1v1", rid: "c1v1", type: 6, name: "必修视频", total: 60, required: 1 }],
  c2: [{ id: "c2v1", rid: "c2v1", type: 6, name: "已完成视频", total: 60, required: 1 }],
  c3: [{ id: "c3v1", rid: "c3v1", type: 6, name: "选修视频", total: 60, required: 0 }]
};
const done = { c2v1: true };   // c2 小节平台已记完成（课程层待结算）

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
    if (path.endsWith("/human/task")) {
      return [200, { items: [
        { id: "t3", businessId: "c3", name: "选修课", status: 1, businessType: 1, sourceForm: 1, finishStatus: 0, duration: 60 },
        { id: "t2", businessId: "c2", name: "待结算课", status: 1, businessType: 1, sourceForm: 1, finishStatus: 0, duration: 0 },
        { id: "t1", businessId: "c1", name: "必修课", status: 1, businessType: 1, sourceForm: 1, finishStatus: 0, duration: 60 }
      ] }];
    }
    if (path.endsWith("/course-front/register")) {
      const c = secs[opts.data.courseId];
      return [200, { name: c && "ok", versionId: "v1", register: true }];
    }
    if (path.endsWith("/subject/chapter-progress")) {
      if (opts.params.versionId !== "v1" || opts.params.isRegister !== true) throw new Error("chapter-progress 缺 versionId/isRegister: " + JSON.stringify(opts.params));
      const list = secs[opts.params.courseId] || [];
      return [200, [{ courseChapterSections: list.map((s) => ({
        referenceId: s.id, resourceId: s.rid, sectionName: s.name, sectionType: s.type,
        required: s.required,
        progress: { finishStatus: done[s.id] ? 2 : 0, studyTotalTime: done[s.id] ? s.total : 0, lessonLocation: done[s.id] ? s.total : 0 }
      })) }]];
    }
    if (path.endsWith("/course-info-progress")) return [200, [{ finishStatus: 2 }]];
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
  check("预扫描日志", /🔍 预扫描 3 门课程，锁定必修未完成…/.test(joined), true);
  check("锁定必修统计", /🔒 锁定必修未完成：1 门课程 \/ 1 个必修小节，另有 1 个选修小节/.test(joined), true);
  check("待结算课程提示", /⏳ 1 门课程小节已全部学完/.test(joined), true);
  check("必修课先学", played[0] === "c1v1", true);
  check("选修课次之", played[1] === "c3v1", true);
  check("全学完课程不再播放", !played.includes("c2v1"), true);

  // 扫描期间只应有 register + chapter-progress（逐课一次），没有上报类请求在扫描阶段先行
  const reportish = calls.filter((p) => /video-progress|doc-progress|start-progress|course-section-progress|course-progress-update/.test(p));
  check("零上报请求", reportish, []);
  check("扫描逐课开课（学习复用注册结果，不再二次 register）", calls.filter((p) => p.endsWith("/course-front/register")).length, 3);
  check("章节拉取 6 次（扫描 3 + 学习/复核 3，全部带 versionId/isRegister）", calls.filter((p) => p.endsWith("/subject/chapter-progress")).length, 6);

  console.log(out.join("\n"));
  const failed = out.filter((l) => l.startsWith("FAIL")).length;
  console.log(`\n${out.length - failed}/${out.length} passed`);
  process.exit(failed ? 1 : 0);
})().catch((e) => { console.error("THROW", e && e.message); process.exit(1); });
