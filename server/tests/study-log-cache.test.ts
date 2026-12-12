// 学时日志缓存的回归：/hours、/heatmap、/history 共用一份全年分页拉取。
// 没有缓存时一次仪表盘访问会向上游拉 3 遍（每遍最多 20 页 × 100 条 × 2 源）。
import { beforeEach, describe, expect, it, vi } from 'vitest';

const mocks = vi.hoisted(() => ({ platformReq: vi.fn() }));

vi.mock('../src/platform/client.js', () => ({
  platformReq: mocks.platformReq,
  PlatformError: class PlatformError extends Error {
    auth = false;
  },
}));

import { invalidateStudyLogs, studyLogDaysCached, studyLogsCached } from '../src/platform/service.js';

const TOKEN = 'Bearer__token-a';

function logPage(n: number): { status: number; body: unknown } {
  return {
    status: 200,
    body: {
      recordCount: n,
      items: Array.from({ length: n }, (_, i) => ({
        studyTotalTime: 600,
        lastAccessTime: Date.UTC(2026, 11, 1 + (i % 5)),
        courseInfo: { name: `课程${i}` },
      })),
    },
  };
}

describe('学习日志 TTL 缓存', () => {
  beforeEach(() => {
    invalidateStudyLogs();
    mocks.platformReq.mockReset();
    mocks.platformReq.mockImplementation(async (_t: string, _m: string, path: string) =>
      path.includes('subject') ? logPage(0) : logPage(3));
  });

  it('三个接口（logs / days / 再次 logs）只向上游拉一轮', async () => {
    const [a, b, c] = await Promise.all([
      studyLogsCached(TOKEN),
      studyLogDaysCached(TOKEN),
      studyLogsCached(TOKEN),
    ]);
    expect(a.length).toBe(3);
    expect(b).toEqual(expect.objectContaining({ '2026-12-01': 600 }));
    expect(c.length).toBe(3);
    // 两源（课程 + 专题）各一次 = 2 次上游请求，而不是 6 次
    expect(mocks.platformReq).toHaveBeenCalledTimes(2);
  });

  it('不同 token 互不串用', async () => {
    await studyLogsCached(TOKEN);
    await studyLogsCached('Bearer__token-b');
    expect(mocks.platformReq).toHaveBeenCalledTimes(4);
  });

  it('invalidate 后重新拉取（学习结束主动失效）', async () => {
    await studyLogsCached(TOKEN);
    invalidateStudyLogs(TOKEN);
    await studyLogsCached(TOKEN);
    expect(mocks.platformReq).toHaveBeenCalledTimes(4);
  });

  it('recordCount 缺失时按页满续页，不只读第一页', async () => {
    mocks.platformReq.mockReset();
    let courseCalls = 0;
    mocks.platformReq.mockImplementation(async (_t: string, _m: string, path: string) => {
      if (path.includes('subject')) return { status: 200, body: { items: [] } };
      courseCalls += 1;
      // 第一页满 100 条且无 recordCount → 必须继续翻页；第二页只有 5 条 → 收尾
      const n = courseCalls === 1 ? 100 : 5;
      return { status: 200, body: { items: Array.from({ length: n }, (_, i) => ({
        studyTotalTime: 60, lastAccessTime: Date.UTC(2026, 11, 2), courseInfo: { name: `课${courseCalls}-${i}` },
      })) } };
    });
    const logs = await studyLogsCached('Bearer__token-page');
    expect(courseCalls).toBe(2);          // 第一页满 → 再拉第二页
    expect(logs.length).toBe(105);
  });
});
