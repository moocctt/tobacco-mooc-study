import { beforeEach, describe, expect, it, vi } from 'vitest';
import { PlatformError } from '../src/platform/client.js';

// personCourses 翻页拉全的终止条件：单页不满 / recordCount 达到 / 首页失败 / 10 页上限
const mocks = vi.hoisted(() => ({ platformReq: vi.fn() }));
vi.mock('../src/platform/client.js', () => ({
  platformReq: mocks.platformReq,
  PlatformError: class PlatformError extends Error {},
}));

import { personCourses } from '../src/platform/service.js';

const row = (courseId: string) => ({
  courseId,
  courseInfo: { name: `课程 ${courseId}` },
  isRequired: 1,
  finishStatus: 0,
  studyTotalTime: 3600,
  registerTime: 0,
});

/** 生成第 page 页（pageSize 条/页）的 personCourse-list 响应 */
const page = (items: unknown[], recordCount: number) => ({ status: 200, body: { items, recordCount } });

describe('personCourses 翻页终止条件', () => {
  beforeEach(() => { mocks.platformReq.mockReset(); });

  it('整页 500 后继续翻页，不满页即停', async () => {
    const p1 = Array.from({ length: 500 }, (_, i) => row(`c${i}`));
    const p2 = Array.from({ length: 120 }, (_, i) => row(`d${i}`));
    mocks.platformReq
      .mockResolvedValueOnce(page(p1, 620))
      .mockResolvedValueOnce(page(p2, 620));
    const out = await personCourses('tok', 0);
    expect(mocks.platformReq).toHaveBeenCalledTimes(2);
    expect(mocks.platformReq.mock.calls[0]?.[3]?.params).toMatchObject({ page: 1, pageSize: 500, businessType: 0 });
    expect(mocks.platformReq.mock.calls[1]?.[3]?.params).toMatchObject({ page: 2 });
    expect(out).toHaveLength(620);
    expect(out[0]).toMatchObject({ bid: 'c0', required: true, kind: '课程' });
  });

  it('seen.size 达到 recordCount 即停（整页也会提前收手）', async () => {
    const p1 = Array.from({ length: 500 }, (_, i) => row(`c${i}`));
    mocks.platformReq.mockResolvedValueOnce(page(p1, 500));
    const out = await personCourses('tok', 2);
    expect(mocks.platformReq).toHaveBeenCalledTimes(1);
    expect(out).toHaveLength(500);
  });

  it('空页即停', async () => {
    mocks.platformReq.mockResolvedValueOnce(page([], 0));
    expect(await personCourses('tok', 0)).toHaveLength(0);
    expect(mocks.platformReq).toHaveBeenCalledTimes(1);
  });

  it('首页请求失败/非 200：抛 PlatformError（失败不伪装成「没有任务」，审计 P2-8）', async () => {
    mocks.platformReq.mockResolvedValueOnce({ status: 502, body: null });
    await expect(personCourses('tok', 0)).rejects.toThrow('任务列表读取失败');
  });

  it('后续页失败：保留已拉到的结果', async () => {
    const p1 = Array.from({ length: 500 }, (_, i) => row(`c${i}`));
    mocks.platformReq
      .mockResolvedValueOnce(page(p1, 1200))
      .mockResolvedValueOnce({ status: 500, body: null });
    const out = await personCourses('tok', 0);
    expect(mocks.platformReq).toHaveBeenCalledTimes(2);
    expect(out).toHaveLength(500);
  });

  it('平台一直给整页：10 页封顶，不死循环', async () => {
    mocks.platformReq.mockImplementation(async () => {
      const n = mocks.platformReq.mock.calls.length;
      return page(Array.from({ length: 500 }, (_, i) => row(`p${n}-${i}`)), 999999);
    });
    const out = await personCourses('tok', 0);
    expect(mocks.platformReq).toHaveBeenCalledTimes(10);
    expect(out).toHaveLength(5000);
  });

  it('按 courseId 去重', async () => {
    const p1 = [row('a'), row('a'), row('b')];
    mocks.platformReq.mockResolvedValueOnce(page(p1, 3));
    const out = await personCourses('tok', 0);
    expect(out.map((c) => c.bid)).toEqual(['a', 'b']);
  });

  it('businessType=2 映射为「专题」', async () => {
    mocks.platformReq.mockResolvedValueOnce(page([row('s1')], 1));
    const out = await personCourses('tok', 2);
    expect(out[0]?.kind).toBe('专题');
  });

  it('PlatformError 冒泡（首页抛错不吞掉）', async () => {
    mocks.platformReq.mockRejectedValueOnce(new PlatformError('平台请求超时'));
    await expect(personCourses('tok', 0)).rejects.toThrow('平台请求超时');
  });
});
