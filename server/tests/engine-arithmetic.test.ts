// P2-6 回归：run 级累计 state.totalSubmitted 必须按本轮增量 step 累加，
// 不能累加小节累计值 submitted（否则 3 轮 90s 会被记成 90+180+270=540s，平方膨胀）。
// engine 直连 platformReq，这里 mock 掉 platform 层（client + crypto），只考算术与轮数。
import { beforeEach, describe, expect, it, vi } from 'vitest';

const mocks = vi.hoisted(() => ({ platformReq: vi.fn() }));

vi.mock('../src/platform/client.js', () => ({
  platformReq: mocks.platformReq,
  PlatformError: class PlatformError extends Error {},
}));
vi.mock('../src/platform/crypto.js', () => ({
  encField: (v: string) => `enc(${v})`,
  ORG_ID_ENC: 'enc-org',
}));

import { createEngine } from '../src/engine/engine.js';

type Row = Record<string, unknown>;

let rem = 0;
const calls: Array<{ path: string; data?: Row }> = [];

function route(method: string, path: string, opts: { params?: Row; data?: Row } = {}): [number, unknown] {
  calls.push({ path, data: opts.data });
  if (path.endsWith('personCourse-list')) {
    return [200, { recordCount: 1, items: [{
      courseId: 'c1',
      courseInfo: { courseId: 'c1', name: '算术课', businessType: 0, duration: 270 },
      finishStatus: 0,
    }] }];
  }
  if (path.endsWith('/register')) return [200, { name: '算术课', versionId: 'v1', register: true }];
  if (path.endsWith('chapter-progress')) {
    return [200, [{ courseChapterSections: [{
      referenceId: 's1', resourceId: 's1', sectionName: '视频一', sectionType: 6,
      required: 1, progress: { finishStatus: 0, studyTotalTime: 0, lessonLocation: 0 },
    }] }]];
  }
  if (path.includes('/start-progress/')) {
    rem = Math.max(0, rem - (rt.lastStep ?? 0));
    return [200, { id: 'log-1', remainingTime: rem === 0 && rt.started ? null : rem }];
  }
  if (path.endsWith('/video-progress')) return [200, {}];
  if (path.endsWith('/course-progress-update')) return [200, {}];
  if (path.endsWith('course-info-progress')) return [200, [{ finishStatus: 0 }]];
  return [404, { errorCode: 0, message: `unexpected ${method} ${path}` }];
}

// start-progress 的剩余时长按已上报步长递减：video-progress 每次上报 step，下一轮 start-progress 返回剩余
const rt = { lastStep: 0, started: false };

describe('P2-6 run 级学时累计按增量累加', () => {
  beforeEach(() => {
    calls.length = 0;
    rem = 270; // 270s 小节：90+90+90 三轮
    rt.lastStep = 0;
    rt.started = false;
    mocks.platformReq.mockImplementation(async (_t: string, method: string, path: string, opts: { params?: Row; data?: Row } = {}) => {
      const r = route(method, path, opts);
      if (path.endsWith('/video-progress')) {
        const step = Number(opts.data?.studyTime ?? 0);
        rt.lastStep = step;
        rt.started = true;
      }
      return { status: r[0], body: r[1] };
    });
  });

  it('3 轮 × 90s → totalSubmitted = 270（而非 90+180+270=540）', async () => {
    const engine = createEngine({ token: 'Bearer__at', log: () => {}, config: {
      getStep: () => 90, backdateS: (x) => x, roundSleepMs: () => 0, roundsSlack: 5, taskGapMs: () => 0,
    } });
    await engine.runAll();
    const s = engine.getState();
    expect(s.totalSubmitted).toBe(270); // submitted 是小节内累计、每小节清零，不在此断言
    const rounds = calls.filter((c) => c.path.endsWith('/video-progress'));
    expect(rounds.length).toBe(3);
    expect(rounds.map((c) => c.data?.flush)).toEqual(['false', 'false', 'true']);
  });
});
