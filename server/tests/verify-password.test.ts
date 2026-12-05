import { beforeEach, describe, expect, it, vi } from 'vitest';

// session.ts 不允许测试触库：只测纯密码校验逻辑
vi.mock('../src/db.js', () => ({ prisma: {} }));

import { hashPassword, verifyPassword } from '../src/auth/session.js';

describe('verifyPassword（salt:hash 存储格式）', () => {
  beforeEach(() => vi.clearAllMocks());

  it('hashPassword 产物可被 verifyPassword 正确校验', async () => {
    const stored = await hashPassword('s3cret-密码');
    expect(stored).toMatch(/^[0-9a-f]{32}:[0-9a-f]{64}$/);
    await expect(verifyPassword('s3cret-密码', stored)).resolves.toBe(true);
  });

  it('密码错误返回 false', async () => {
    const stored = await hashPassword('right');
    await expect(verifyPassword('wrong', stored)).resolves.toBe(false);
  });

  it('哈希部分损坏（hex 长度不对）：返回 false 而不是抛错（timingSafeEqual 500 防护）', async () => {
    const stored = await hashPassword('right');
    const [salt] = stored.split(':');
    await expect(verifyPassword('right', `${salt}:deadbeef`)).resolves.toBe(false);
  });

  it('盐部分损坏（非 hex）：返回 false 而不是抛错', async () => {
    await expect(verifyPassword('right', 'zz-not-hex:0011223344556677889900112233445566778899001122334455667788990011')).resolves.toBe(false);
  });

  it('缺冒号/缺字段的存储行：直接 false', async () => {
    await expect(verifyPassword('right', '')).resolves.toBe(false);
    await expect(verifyPassword('right', 'only-salt-hex')).resolves.toBe(false);
    await expect(verifyPassword('right', ':')).resolves.toBe(false);
  });

  it('哈希部分非 hex（Buffer.from 得到短 buffer）：长度不等返回 false', async () => {
    const stored = await hashPassword('right');
    const [salt] = stored.split(':');
    await expect(verifyPassword('right', `${salt}:@@@@`)).resolves.toBe(false);
  });
});
