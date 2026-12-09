import { readFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';
import { beforeEach, describe, expect, it, vi } from 'vitest';

const here = dirname(fileURLToPath(import.meta.url));
const root = join(here, '../..');

describe('P0-1/P0-2 nginx 转发头配置', () => {
  const configs = ['nginx/default.conf', 'nginx/nginx.conf'];

  it('server 块内没有 map 指令（map 只允许 http 上下文）', () => {
    for (const rel of configs) {
      const text = readFileSync(join(root, rel), 'utf8');
      const lines = text.split('\n');
      let inServer = false, depth = 0;
      for (const line of lines) {
        const trimmed = line.trim();
        if (/^server\s*\{/.test(trimmed) && !inServer) { inServer = true; depth = 1; continue; }
        if (inServer) {
          expect(trimmed.startsWith('map '), `${rel}: map 指令不得位于 server 块内`).toBe(false);
          depth += (line.match(/\{/g) ?? []).length - (line.match(/\}/g) ?? []).length;
          if (depth <= 0) inServer = false;
        }
      }
    }
  });

  it('XFF 用 $remote_addr 覆盖写入，不再追加客户端可控值', () => {
    for (const rel of configs) {
      const text = readFileSync(join(root, rel), 'utf8');
      expect(text, `${rel}: 不得使用 $proxy_add_x_forwarded_for`).not.toContain('$proxy_add_x_forwarded_for');
      expect(text.match(/proxy_set_header X-Forwarded-For \$remote_addr;/g)?.length,
        `${rel}: 两处 location 都要覆盖 XFF`).toBe(2);
      expect(text, `${rel}: 不得透传客户端 XFP`).not.toContain('$http_x_forwarded_proto');
      expect(text.match(/proxy_set_header X-Forwarded-Proto \$scheme;/g)?.length).toBe(2);
    }
  });
});

// P0-3: withPlatform 在引擎运行期遇到 401 不得重登（单会话顶号）
const mocks = vi.hoisted(() => ({
  findUnique: vi.fn(),
  sessionFindUnique: vi.fn(),
  platformLogin: vi.fn(),
  openSecret: vi.fn(),
}));

vi.mock('../src/db.js', () => ({ prisma: {
  user: { findUnique: mocks.findUnique },
  session: { findUnique: mocks.sessionFindUnique },
} }));
vi.mock('../src/env.js', () => ({ env: { platformEncKey: 'k'.repeat(64), isProd: false } }));
vi.mock('../src/platform/crypto.js', () => ({ sealSecret: vi.fn(), openSecret: mocks.openSecret, sha256: vi.fn() }));
vi.mock('../src/platform/client.js', () => ({
  PlatformError: class PlatformError extends Error {
    auth: boolean;
    constructor(msg: string, auth = false) { super(msg); this.auth = auth; }
  },
  platformLogin: mocks.platformLogin,
}));
vi.mock('../src/auth/session.js', () => ({
  createSession: vi.fn(), destroySession: vi.fn(), hashPassword: vi.fn(),
  requireAuth: vi.fn(), verifyPassword: vi.fn(),
}));

import { PlatformError } from '../src/platform/client.js';
import { setEngineRunningCheck, withPlatform } from '../src/auth/routes.js';

describe('P0-3 引擎运行期 401 不重登', () => {
  beforeEach(() => {
    vi.clearAllMocks();
    mocks.findUnique.mockResolvedValue({ platformUsername: 'u', platformPasswordEnc: 'enc', platformCompany: '全行业' });
    mocks.openSecret.mockReturnValue('pwd');
    mocks.platformLogin.mockResolvedValue('tok');
  });

  it('引擎运行中：401 直接抛出，不发起第二次平台登录', async () => {
    setEngineRunningCheck(() => true);
    const fn = vi.fn(async (_token: string) => { throw new PlatformError('unauthorized', true); });
    await expect(withPlatform('u1', fn)).rejects.toThrow('unauthorized');
    expect(mocks.platformLogin).toHaveBeenCalledTimes(1);
    expect(fn).toHaveBeenCalledTimes(1);
  });

  it('引擎未运行：401 重登后用新 token 重试成功', async () => {
    setEngineRunningCheck(() => false);
    mocks.platformLogin.mockReset().mockResolvedValueOnce('tok').mockResolvedValueOnce('tok2');
    const fn = vi.fn(async (token: string) => {
      if (token === 'tok') throw new PlatformError('unauthorized', true);
      return token;
    });
    // 用独立 userId，避开上一测试残留的进程内 token 缓存
    await expect(withPlatform('u2', fn)).resolves.toBe('tok2');
    expect(mocks.platformLogin).toHaveBeenCalledTimes(2);
    expect(fn).toHaveBeenCalledTimes(2);
  });
});

// P2-8: 登出时停引擎 + 丢弃平台 token 缓存
describe('P2-8 登出清理', () => {
  it('logoutCleanup 命中会话时调用 stopRun 注入并删除 token 缓存', async () => {
    const { logoutCleanup, setLogoutHook } = await import('../src/auth/routes.js');
    const stopped: string[] = [];
    setLogoutHook((uid) => stopped.push(uid));
    mocks.sessionFindUnique.mockResolvedValue({ id: 'sid', userId: 'u-logout' });
    // sha256 在 mock 里是 vi.fn() 返回 undefined；findUnique 已被 stub，不依赖具体 id
    await logoutCleanup('session-token');
    expect(stopped).toEqual(['u-logout']);
    setLogoutHook(() => {});   // 复位，避免污染 P0-3 测试
  });

  it('无 cookie 时不触发清理', async () => {
    const { logoutCleanup, setLogoutHook } = await import('../src/auth/routes.js');
    const stopped: string[] = [];
    setLogoutHook((uid) => stopped.push(uid));
    await logoutCleanup(undefined);
    expect(stopped).toEqual([]);
    setLogoutHook(() => {});
  });
});
