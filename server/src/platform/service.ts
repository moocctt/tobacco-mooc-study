// 平台数据服务：在 platformReq 之上提供业务查询（与 v0.1 lib/api.js 对齐）。
import { PlatformError, platformReq } from './client.js';
import { API, LIBRARY_TYPES, SEARCH_TYPE, type LibrarySpec } from './endpoints.js';

type Row = Record<string, unknown>;
const num = (v: unknown) => Number(v) || 0;
const asRow = (v: unknown): Row => (v && typeof v === 'object' && !Array.isArray(v) ? (v as Row) : {});

export async function search(token: string, keyword: string, kind = 'course', page = 1) {
  const kw = keyword.trim();
  if (!kw) return { items: [] as Row[], total: 0 };
  const type = SEARCH_TYPE[kind] ?? 0;
  const { status, body } = await platformReq(token, 'GET', API.SEARCH, { params: { type, publishClient: 1, searchContent: kw, page, pageSize: 20 } });
  if (status !== 200 || !body || Array.isArray(body)) throw new PlatformError(`搜索失败（HTTP ${status}）`);
  const data = asRow((body as Row).data !== undefined && !Array.isArray((body as Row).data) ? (body as Row).data : body);
  const items = (data.items ?? []) as Row[];
  return { items, total: num(data.total) || items.length };
}

const rawTypeOf = (it: Row): number | null => {
  for (const k of ['type', 'courseType', 'businessType', 'kindType']) {
    const v = it[k];
    if (v === undefined || v === null || v === '') continue;
    const n = Number(v);
    if (Number.isFinite(n)) return n;
  }
  return null;
};
const coverOf = (it: Row): string => {
  const path = (it.coverPath ?? it.coverImage ?? it.coverUrl ?? it.img ?? it.pic ?? it.cover ?? '') as string;
  if (!path) return '';
  return /^https?:\/\//.test(path) ? path : `https://mooc.ctt.cn/${path}`;
};
const nameOf = (it: Row): string =>
  String(it.name ?? it.className ?? it.subject ?? it.title ?? it.newsName ?? it.interchangeName ?? it.fileName ?? '');

export interface LibraryItem {
  id: string; name: string; kind: string; courseHour: number; credit: number;
  startTime: number | null; endTime: number | null; cover: string; linkable: boolean; joined?: boolean;
}

export async function librarySearch(token: string, typeId: number, keyword: string, page = 1, joinedBids = new Set<string>()) {
  const spec = LIBRARY_TYPES.find((t) => t.id === typeId) ?? (LIBRARY_TYPES[0] as LibrarySpec);
  const kw = keyword.trim();
  if (!kw) return { items: [] as LibraryItem[], total: 0, spec };
  const { status, body } = await platformReq(token, 'GET', spec.path, { params: { ...spec.params(kw), page, pageSize: 20, _: Date.now() } });
  if (status !== 200 || !body || Array.isArray(body)) throw new PlatformError(`${spec.label}检索失败（HTTP ${status}）`);
  const items: LibraryItem[] = [];
  for (const raw of ((body as Row).items ?? []) as Row[]) {
    const id = raw.id as string | undefined;
    if (!id) continue;
    if (spec.id === 0 || spec.id === 2) {
      const rt = rawTypeOf(raw);
      if (rt !== null && rt !== spec.id) continue;
    }
    items.push({
      id, name: nameOf(raw), kind: spec.label,
      courseHour: num(raw.courseHour), credit: num(raw.credit),
      startTime: num(raw.startTime) || null, endTime: num(raw.endTime) || null,
      cover: coverOf(raw), linkable: !!spec.linkable,
      joined: joinedBids.has(id),
    });
  }
  return { items, total: num((body as Row).recordCount) || items.length, spec };
}

export async function hoursSelf(token: string): Promise<Row> {
  const { status, body } = await platformReq(token, 'GET', API.HOURS);
  if (status !== 200 || !body || Array.isArray(body)) throw new PlatformError(`学时账单获取失败（HTTP ${status}）`);
  return body as Row;
}

export interface PersonCourse {
  bid: string; name: string; required: boolean; finish: number; studiedSec: number;
  businessType: number; regTime: number | null; endTime: number | null; kind: string;
}

export async function personCourses(token: string, businessType: number, pageSize = 500): Promise<PersonCourse[]> {
  const out: PersonCourse[] = [];
  const seen = new Set<string>();
  // 翻页拉全：单页 500 截断会让必修截止/已加入标记/任务列表静默缺课
  for (let page = 1; page <= 10; page++) {
    const r = await platformReq(token, 'GET', API.PERSON_COURSE, {
      params: { page, pageSize, findStudy: 0, businessType, studyTimeOrder: 'desc', finishStatus: '', isRequired: '' },
    });
    if (r.status !== 200 || !r.body || Array.isArray(r.body)) {
      // 首页失败抛错走统一 502——数据缺失不能伪装成「没有任务」（审计 P2-8, 对齐 S-07 理由）
      if (page === 1) throw new PlatformError(`任务列表读取失败（HTTP ${r.status}）`, r.status === 401);
      break;
    }
    const body = r.body as Row;
    const items = ((body as Row).items ?? []) as Row[];
    for (const it of items) {
      const bid = it.courseId as string | undefined;
      if (!bid || seen.has(bid)) continue;
      seen.add(bid);
      out.push({
        bid,
        name: String(asRow(it.courseInfo).name ?? ''),
        required: it.isRequired === 1,
        finish: Number(it.finishStatus ?? 0),
        studiedSec: num(it.studyTotalTime),
        businessType,
        regTime: num(it.registerTime) || null,
        endTime: num(asRow(it.courseInfo).endTime) || null,
        kind: businessType === 0 ? '课程' : '专题',
      });
    }
    const total = num((body as Row).recordCount);
    // recordCount 缺失/为 0 时按页满续页, >500 门课不再静默截断（审计 P2-9）
    if (!items.length || items.length < pageSize || (total > 0 && seen.size >= total)) break;
  }
  return out;
}

/** 学习日志明细：每门课的学时归到 lastAccessTime 那天（docs/API-NOTES.md §3）。
   热力图聚合与「学习记录明细」共用同一份拉取。 */
export interface StudyLogEntry {
  day: string;          // YYYY-MM-DD
  name: string;
  kind: string;         // 课程 | 专题
  required: boolean;
  sec: number;
  last: number | null;  // lastAccessTime ms
}

export async function studyLogs(token: string): Promise<StudyLogEntry[]> {
  const y = new Date().getFullYear();
  const start = new Date(y, 0, 1).getTime();
  const end = new Date(y, 11, 31, 23, 59, 59, 999).getTime();
  const out: StudyLogEntry[] = [];
  const collect = async (path: string, businessType: number) => {
    for (let page = 1; page <= 20; page++) {
      let body: Row | null = null;
      try {
        const r = await platformReq(token, 'GET', path, { params: { businessType, startTime: start, endTime: end, page, pageSize: 100 } });
        if (r.status !== 200) throw new PlatformError(`学习日志请求失败（HTTP ${r.status}）`, r.status === 401);
        if (r.body && !Array.isArray(r.body)) body = r.body as Row;
      } catch (e) {
        if (e instanceof PlatformError && e.auth) throw e;   // 会话过期交 withPlatform 重登, 不静默降级（审计 P2-7）
        if (page === 1) throw new PlatformError(`学习日志读取失败：${e instanceof Error ? e.message : String(e)}`);
        console.error(`[service] 学习日志第 ${page} 页失败，降级截断:`, e);
        break;   // 后续页失败可降级，但不能伪装成"零学时"且无声无息
      }
      for (const it of ((body?.items ?? []) as Row[])) {
        const sec = num(it.studyTotalTime);
        const ts = it.lastAccessTime ?? it.finishTime ?? it.markTime;
        if (!sec || !ts) continue;
        const d = new Date(Number(ts));
        out.push({
          day: `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`,
          name: String(asRow(it.courseInfo).name ?? ''),
          kind: businessType === 0 ? '课程' : '专题',
          required: it.isRequired === 1,
          sec,
          last: num(it.lastAccessTime) || null,
        });
      }
      const want = num(body?.recordCount);
      const got = ((body?.items ?? []) as Row[]).length;
      // recordCount 缺失/为 0 时按「页满」续页，避免只读第一页（P2-9 同类缺陷）
      if (!got || got < 100 || (want > 0 && page * 100 >= want)) return;
    }
  };
  await collect(API.COURSE_LOG, 0);
  await collect(API.SUBJECT_LOG, 2);
  return out;
}

/** 按日学时秒聚合（热力图用） */
export async function studyLogDays(token: string): Promise<Record<string, number>> {
  return studyLogDaysOf(await studyLogsCached(token));
}

function studyLogDaysOf(logs: StudyLogEntry[]): Record<string, number> {
  const byDay: Record<string, number> = {};
  for (const e of logs) byDay[e.day] = (byDay[e.day] ?? 0) + e.sec;
  return byDay;
}

/** 进程内按 token 的 TTL 缓存：学时日志是全年分页拉取（每页 100 条 × 最多 20 页 × 2 源），
    /hours、/heatmap、/history 三个接口共用同一份数据，无缓存时一次仪表盘访问会拉 3 遍。 */
const TTL_MS = 120_000;
// 存的是 Promise 而不是结果：并发请求（仪表盘同时打 /hours 与 /heatmap）共用同一次上游拉取，
// 否则缓存只对「已完成之后」的调用生效，首屏仍会重复拉全年日志。
const memo = new Map<string, { at: number; val: Promise<unknown> }>();
async function cached<T>(key: string, fn: () => Promise<T>, ttlMs = TTL_MS): Promise<T> {
  const hit = memo.get(key);
  if (hit && Date.now() - hit.at < ttlMs) return hit.val as Promise<T>;
  const val = fn();
  memo.set(key, { at: Date.now(), val });
  if (memo.size > 500) for (const k of [...memo.keys()].slice(0, 250)) memo.delete(k); // 有界，防泄漏
  try {
    return await val;
  } catch (e) {
    if (memo.get(key)?.val === val) memo.delete(key); // 失败不缓存，下次重试
    throw e;
  }
}

export const studyLogsCached = (token: string): Promise<StudyLogEntry[]> => cached(`logs:${token}`, () => studyLogs(token));
export const studyLogDaysCached = (token: string): Promise<Record<string, number>> =>
  cached(`logdays:${token}`, async () => studyLogDaysOf(await studyLogsCached(token)));
/** 外部改数（学习结束）后可主动失效，保证面板立刻看到新学时 */
export function invalidateStudyLogs(token?: string): void {
  if (!token) { memo.clear(); return; }
  memo.delete(`logs:${token}`);
  memo.delete(`logdays:${token}`);
}

/** 日程：班级/考试/调研/直播全量列表（无关键词即可拉全量，2026-11-13 实测）。
   只保留有起止时间且在窗口内（过去 7 天 ～ 未来 365 天）的项，按开始时间升序。 */
export interface ScheduleItem {
  id: string; name: string; kind: string; start: number | null; end: number | null;
}

const SCHEDULE_SOURCES: Array<{ kind: string; slug: string; path: string; params: Record<string, unknown> }> = [
  { kind: '班级', slug: 'cls', path: '/api/v1/training/student/class-info/simple-activity-list', params: { name: '' } },
  { kind: '考试', slug: 'exam', path: '/api/v1/exam/exam/front/activity-list', params: { clientType: 1, name: '' } },
  { kind: '调研', slug: 'survey', path: '/api/v1/exam/research-activity/activity-list', params: { name: '' } },
  { kind: '直播', slug: 'live', path: '/api/v1/course-study/gensee/activity-list', params: { clientType: 1, name: '' } },
];

export async function scheduleItems(token: string, windowDays = 365): Promise<ScheduleItem[]> {
  const from = Date.now() - 7 * 86400_000;
  const to = Date.now() + windowDays * 86400_000;
  const out: ScheduleItem[] = [];
  for (const src of SCHEDULE_SOURCES) {
    for (let page = 1; page <= 4; page++) {
      let body: Row | null = null;
      try {
        const r = await platformReq(token, 'GET', src.path, { params: { ...src.params, page, pageSize: 50, _: Date.now() } });
        if (r.status !== 200) throw new PlatformError(`日程请求失败（${src.kind} HTTP ${r.status}）`, r.status === 401);
        if (r.body && !Array.isArray(r.body)) body = r.body as Row;
      } catch (e) {
        if (e instanceof PlatformError && e.auth) throw e;   // 同 P2-7: auth 错误穿透
        if (page === 1) throw new PlatformError(`日程读取失败（${src.kind}）：${e instanceof Error ? e.message : String(e)}`);
        console.error(`[service] 日程 ${src.kind} 第 ${page} 页失败，降级截断:`, e);
        break;
      }
      for (const it of ((body?.items ?? []) as Row[])) {
        const id = it.id as string | undefined;
        if (!id) continue;
        const s = num(it.startTime) || null;
        const e = num(it.endTime) || null;
        const latest = s ?? e;
        const name = String(it.className ?? it.name ?? it.genseeDesc ?? it.subject ?? '');
        if (!name || latest === null) continue;
        if (latest < from || (s && s > to)) continue;
        out.push({ id: `${src.slug}:${id}`, name, kind: src.kind, start: s, end: e });
      }
      const want = num(body?.recordCount);
      const got = ((body?.items ?? []) as Row[]).length;
      if (!got || got < 50 || (want > 0 && page * 50 >= want)) break;
    }
  }
  return out.sort((a, b) => (a.start ?? a.end ?? 0) - (b.start ?? b.end ?? 0));
}
