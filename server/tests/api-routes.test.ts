import type { AddressInfo } from 'node:net';
import type { NextFunction, Request, Response } from 'express';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

// routes/api.ts 的路由级单测：requireAuth 打桩为固定用户，prisma / 平台层全 mock
const mocks = vi.hoisted(() => ({
  engineRunFindMany: vi.fn(),
  scheduleFindUnique: vi.fn(),
  scheduleUpsert: vi.fn(),
  platformReq: vi.fn(),
  personCourses: vi.fn(),
  scheduleItems: vi.fn(),
}));

vi.mock('../src/db.js', () => ({
  prisma: {
    engineRun: { findMany: mocks.engineRunFindMany },
    engineSchedule: { findUnique: mocks.scheduleFindUnique, upsert: mocks.scheduleUpsert },
  },
}));
vi.mock('../src/auth/session.js', () => ({
  requireAuth: (req: Request, _res: Response, next: NextFunction) => {
    (req as Request & { user?: { id: string; username: string } }).user = { id: 'u1', username: 'tester' };
    next();
  },
}));
vi.mock('../src/auth/routes.js', () => ({
  platformToken: vi.fn(),
  withPlatform: (_userId: string, fn: (t: string) => unknown) => fn('tok'),
  setEngineRunningCheck: (_fn: (userId: string) => boolean) => {},   // S-13: runner 模块顶层注册
  setLogoutHook: (_fn: (userId: string) => void) => {},              // P2-8: runner 模块顶层注册
}));
vi.mock('../src/platform/client.js', () => ({
  platformReq: mocks.platformReq,
  PlatformError: class PlatformError extends Error { auth = false; },
}));
vi.mock('../src/platform/service.js', () => ({
  hoursSelf: vi.fn(),
  librarySearch: vi.fn(),
  personCourses: mocks.personCourses,
  search: vi.fn(),
  studyLogDays: vi.fn(),
  studyLogs: vi.fn(),
  scheduleItems: mocks.scheduleItems,
}));
import express from 'express';
import { apiRouter } from '../src/routes/api.js';

let app: ReturnType<typeof express>;
let baseUrl: string;

beforeEach(async () => {
  app = express();
  app.use('/api', apiRouter);
  const server = app.listen(0);
  await new Promise<void>((resolve) => server.once('listening', resolve));
  baseUrl = `http://127.0.0.1:${(server.address() as AddressInfo).port}`;
  mocks.engineRunFindMany.mockResolvedValue([]);
  mocks.scheduleFindUnique.mockResolvedValue(null);
  mocks.scheduleUpsert.mockResolvedValue({});
  mocks.platformReq.mockResolvedValue({ status: 200, body: { items: [], recordCount: 0 } });
  mocks.personCourses.mockResolvedValue([]);
  mocks.scheduleItems.mockResolvedValue([]);
});
afterEach(() => vi.clearAllMocks());

describe('GET /api/engine/runs 的 limit NaN 兜底', () => {
  const takeOf = () => mocks.engineRunFindMany.mock.calls.at(-1)?.[0]?.take;

  it('无 limit：默认 5', async () => {
    const res = await fetch(`${baseUrl}/api/engine/runs`);
    expect(res.status).toBe(200);
    expect(takeOf()).toBe(5);
  });

  it('limit=abc（NaN）：兜底 5，而不是传 NaN 给 prisma take', async () => {
    await fetch(`${baseUrl}/api/engine/runs?limit=abc`);
    expect(takeOf()).toBe(5);
  });

  it('limit=0：夹到下限 1', async () => {
    await fetch(`${baseUrl}/api/engine/runs?limit=0`);
    expect(takeOf()).toBe(1);
  });

  it('limit=-3：夹到下限 1', async () => {
    await fetch(`${baseUrl}/api/engine/runs?limit=-3`);
    expect(takeOf()).toBe(1);
  });

  it('limit=999：夹到上限 20', async () => {
    await fetch(`${baseUrl}/api/engine/runs?limit=999`);
    expect(takeOf()).toBe(20);
  });

  it('limit=7：原样透传', async () => {
    await fetch(`${baseUrl}/api/engine/runs?limit=7`);
    expect(takeOf()).toBe(7);
  });
});
