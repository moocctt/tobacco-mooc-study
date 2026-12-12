const COURSE_ENTRY_RE = /course\/detail\/\d+&([^&]+)/;
const SUBJECT_ENTRY_RE = /subject\/detail\/([^&/?#]+)/;
const SUBJECT_SECTION_RE = /\/study\/course\/detail\/\d+&[0-9a-zA-Z-]+\/\d+\/\d+\/([0-9a-zA-Z-]+)/;
function courseIdOf(url) {
  const u = decodeURIComponent(url);
  const m = u.match(COURSE_ENTRY_RE) || u.match(SUBJECT_ENTRY_RE);
  return m ? m[1] : "";
}
function freshUrl(url) {
  try {
    const u = new URL(url);
    u.searchParams.set("ap", String(Date.now()));
    return u.toString();
  } catch {
    return url;
  }
}
const PLATFORM_HOST = "mooc.ctt.cn";
const DETAIL_PATH_RE = /\/study\/(course\/detail\/\d+&|subject\/detail\/)/;
/**
 * AUTOPILOT_OPEN 的 url 来自页面内容脚本（不可信）：只放行平台自身 https 下的课程/专题详情页。
 * 否则任意 mooc 页面（被 XSS 或恶意渲染进程）都能驱动扩展打开钓鱼/SSO 页面。
 */
function isSafeOpenUrl(url) {
  try {
    const u = new URL(String(url || ""));
    if (u.protocol !== "https:" || u.hostname !== PLATFORM_HOST) return false;
    return DETAIL_PATH_RE.test(decodeURIComponent(u.hash || ""));
  } catch {
    return false;
  }
}
function landedUrlOk(url, targetId) {
  const u = decodeURIComponent(String(url || ""));
  return !!targetId && u.includes(targetId) && !u.includes("access_token=") && /\/study\/(course\/detail\/\d+&|subject\/detail\/)/.test(u);
}
function courseEntryHash(type, rid) {
  return `#/study/course/detail/${type}&${rid}`;
}
function subjectHash(subjectId) {
  return `#/study/subject/detail/${subjectId}`;
}
export {
  isSafeOpenUrl,
  COURSE_ENTRY_RE,
  SUBJECT_ENTRY_RE,
  SUBJECT_SECTION_RE,
  courseEntryHash,
  courseIdOf,
  freshUrl,
  landedUrlOk,
  subjectHash
};
