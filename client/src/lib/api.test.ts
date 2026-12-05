import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { ApiError, api, setUnauthorizedHandler } from './api';

// api.ts 的 fetch 封装：401 AUTH 归一、钩子触发规则、非 JSON 容错
const jsonResponse = (status: number, body: unknown) =>
  new Response(JSON.stringify(body), { status, headers: { 'Content-Type': 'application/json' } });
const textResponse = (status: number, body: string) => new Response(body, { status });

describe('api client', () => {
  let unauthorized: ReturnType<typeof vi.fn>;
  beforeEach(() => {
    unauthorized = vi.fn();
    setUnauthorizedHandler(unauthorized);
  });
  afterEach(() => {
    setUnauthorizedHandler(null);
    vi.unstubAllGlobals();
  });

  it('200 + JSON：返回解析后的 body', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => jsonResponse(200, { ok: 1 })));
    await expect(api.get('/api/x')).resolves.toEqual({ ok: 1 });
  });

  it('200 + 非 JSON 文本：容错返回 null，不抛解析异常', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => textResponse(200, '<html>gateway error</html>')));
    await expect(api.get('/api/x')).resolves.toBeNull();
  });

  it('200 + 空 body：返回 null', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => textResponse(200, '')));
    await expect(api.get('/api/x')).resolves.toBeNull();
  });

  it('401：错误归一为 code=AUTH，且触发未登录钩子', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => jsonResponse(401, { message: '会话已过期', code: 'AUTH' })));
    const err = await api.get('/api/tasks').catch((e: unknown) => e);
    expect(err).toBeInstanceOf(ApiError);
    const e = err as ApiError;
    expect(e.status).toBe(401);
    expect(e.code).toBe('AUTH');
    expect(e.message).toBe('会话已过期');
    expect(unauthorized).toHaveBeenCalledTimes(1);
  });

  it('401 + body 为空：仍归一 code=AUTH，message 兜底 HTTP 401', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => textResponse(401, '')));
    const e = await api.get('/api/tasks').catch((e: unknown) => e as ApiError);
    expect((e as ApiError).status).toBe(401);
    expect((e as ApiError).code).toBe('AUTH');
    expect((e as ApiError).message).toBe('HTTP 401');
    expect(unauthorized).toHaveBeenCalledTimes(1);
  });

  it('401 打到 /api/auth/me 本身：归一 AUTH 但不触发钩子（避免失效循环）', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => jsonResponse(401, { message: '未登录' })));
    const e = await api.get('/api/auth/me').catch((e: unknown) => e as ApiError);
    expect((e as ApiError).status).toBe(401);
    expect((e as ApiError).code).toBe('AUTH');
    expect(unauthorized).not.toHaveBeenCalled();
  });

  it('非 401 错误：code 透传 body 的 code，不触发未登录钩子', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => jsonResponse(400, { message: '未绑定', code: 'UNBOUND' })));
    const e = await api.get('/api/hours').catch((e: unknown) => e as ApiError);
    expect((e as ApiError).status).toBe(400);
    expect((e as ApiError).code).toBe('UNBOUND');
    expect(unauthorized).not.toHaveBeenCalled();
  });

  it('非 401 + 空 body：message 兜底 HTTP 状态码', async () => {
    vi.stubGlobal('fetch', vi.fn(async () => textResponse(502, '')));
    const e = await api.get('/api/x').catch((e: unknown) => e as ApiError);
    expect((e as ApiError).message).toBe('HTTP 502');
    expect((e as ApiError).code).toBeUndefined();
  });

  it('post：无 data 时 body 为 {}', async () => {
    const fetchMock = vi.fn(async (_path: unknown, _init?: RequestInit) => jsonResponse(200, null));
    vi.stubGlobal('fetch', fetchMock);
    await api.post('/api/engine/start');
    expect(fetchMock.mock.calls[0]?.[1]?.body).toBe('{}');
  });
});
