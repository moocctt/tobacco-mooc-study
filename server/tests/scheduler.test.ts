import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

// scheduler 的 due/GRACE/dayKey 逻辑：只测 tick 决策，不真跑引擎
const mocks = vi.hoisted(() => ({
  findMany: vi.fn(),
  update: vi.fn(),
  findUser: vi.fn(),
  runStatus: vi.fn(),
  startRun: vi.fn(),
}));
vi.mock('../src/db.js', () => ({
  prisma: {
    engineSchedule: { findMany: mocks.findMany, update: mocks.update },
    user: { findUnique: mocks.findUser },
  },
}));
vi.mock('../src/engine/runner.js', () => ({
  runStatus: mocks.runStatus,
  startRun: mocks.startRun,
}));

const SCHED = { userId: 'u1', enabled: true, hour: 9, minute: 0, lastRunDay: null as string | null };
const USER = { id: 'u1', platformUsername: 'worker' };

async function bootScheduler(now: Date): Promise<void> {
  // advanceTimersByTimeAsync 会同步推进 fake clock 的 Date：先把系统时间回拨 60s，
  // 让第一个 tick（TICK_MS=60s）恰好落在 now
  vi.setSystemTime(new Date(now.getTime() - 60_000));
  vi.resetModules();
  const { startScheduler } = await import('../src/engine/scheduler.js');
  startScheduler();
  await vi.advanceTimersByTimeAsync(60_000);
}

beforeEach(() => {
  vi.useFakeTimers();
  vi.resetAllMocks();
  mocks.findMany.mockResolvedValue([SCHED]);
  mocks.findUser.mockResolvedValue(USER);
  mocks.update.mockResolvedValue({});
  mocks.runStatus.mockReturnValue({ running: false });
  mocks.startRun.mockResolvedValue({ ok: true });
});
afterEach(() => vi.useRealTimers());

describe('定时引擎 tick（GRACE_MIN=30 + dayKey）', () => {
  it('宽限窗口内（计划点后 20 分钟）触发，先落 lastRunDay 再启动', async () => {
    await bootScheduler(new Date(2026, 2, 5, 9, 20));
    expect(mocks.startRun).toHaveBeenCalledTimes(1);
    expect(mocks.startRun).toHaveBeenCalledWith('u1', '', 'schedule');
    expect(mocks.update).toHaveBeenCalledWith({ where: { userId: 'u1' }, data: { lastRunDay: '2026-03-05' } });
  });

  it('宽限边界（计划点后恰好 30 分钟）仍补跑', async () => {
    await bootScheduler(new Date(2026, 2, 5, 9, 30));
    expect(mocks.startRun).toHaveBeenCalledTimes(1);
  });

  it('超过宽限（计划点后 31 分钟）不再补跑', async () => {
    await bootScheduler(new Date(2026, 2, 5, 9, 31));
    expect(mocks.startRun).not.toHaveBeenCalled();
    expect(mocks.update).not.toHaveBeenCalled();
  });

  it('未到计划点不触发', async () => {
    await bootScheduler(new Date(2026, 2, 5, 8, 59));
    expect(mocks.startRun).not.toHaveBeenCalled();
  });

  it('当天已跑过（lastRunDay === dayKey）不重复触发', async () => {
    mocks.findMany.mockResolvedValue([{ ...SCHED, lastRunDay: '2026-03-05' }]);
    await bootScheduler(new Date(2026, 2, 5, 9, 20));
    expect(mocks.startRun).not.toHaveBeenCalled();
    expect(mocks.update).not.toHaveBeenCalled();
  });

  it('手动运行中：只落 lastRunDay，不再补发定时运行', async () => {
    mocks.runStatus.mockReturnValue({ running: true });
    await bootScheduler(new Date(2026, 2, 5, 9, 20));
    expect(mocks.startRun).not.toHaveBeenCalled();
    expect(mocks.update).toHaveBeenCalledWith({ where: { userId: 'u1' }, data: { lastRunDay: '2026-03-05' } });
  });

  it('未绑定平台账号：跳过，不落 lastRunDay（明天再试）', async () => {
    mocks.findUser.mockResolvedValue({ id: 'u1', platformUsername: '' });
    await bootScheduler(new Date(2026, 2, 5, 9, 20));
    expect(mocks.startRun).not.toHaveBeenCalled();
    expect(mocks.update).not.toHaveBeenCalled();
  });

  it('dayKey 月份/日期补零（12 月 9 日 → 2026-12-09）', async () => {
    await bootScheduler(new Date(2026, 11, 9, 9, 10));
    expect(mocks.update).toHaveBeenCalledWith({ where: { userId: 'u1' }, data: { lastRunDay: '2026-12-09' } });
  });

  it('disabled 的排程不被扫描（findMany 过滤 enabled）', async () => {
    await bootScheduler(new Date(2026, 2, 5, 9, 20));
    expect(mocks.findMany).toHaveBeenCalledWith({ where: { enabled: true } });
  });
});
