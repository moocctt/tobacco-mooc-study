// @ts-nocheck —— 测试桩动态结构, 类型检查豁免
/**
 * 轮询快照缓存：驱动每 2s 一次的 tick 不再每次跨进程读 storage。
 * 关键不变量：TTL 内只读一次、invalidate 立即生效（接 storage.onChanged）、读失败不缓存。
 */
import assert from 'node:assert/strict';
import { test } from 'vitest';
import { createSnapshotCache } from '../../extension/lib/pollCache.js';
import { createWallProbe } from '../../extension/lib/needLogin.js';

function clock(start = 0) {
  const c = { t: start };
  return { now: () => c.t, advance: (ms) => { c.t += ms; } };
}

test('createSnapshotCache: TTL 内只读一次', async () => {
  const { now, advance } = clock(1000);
  let reads = 0;
  const cache = createSnapshotCache({ read: async () => ({ n: ++reads }), ttlMs: 1e4, now });
  assert.deepEqual(await cache.get(), { n: 1 });
  advance(2000);
  assert.deepEqual(await cache.get(), { n: 1 });
  advance(7000);
  assert.deepEqual(await cache.get(), { n: 1 });
  assert.equal(reads, 1, 'TTL 内（1000→10000ms）不该重读');
});

test('createSnapshotCache: 超过 TTL 重读', async () => {
  const { now, advance } = clock(0);
  let reads = 0;
  const cache = createSnapshotCache({ read: async () => ({ n: ++reads }), ttlMs: 1e4, now });
  await cache.get();
  advance(1e4 + 1);
  assert.deepEqual(await cache.get(), { n: 2 });
  assert.equal(reads, 2);
});

test('createSnapshotCache: invalidate 之后下一 tick 立即重读（开关变更立刻生效）', async () => {
  const { now } = clock(0);
  let on = false;
  const cache = createSnapshotCache({ read: async () => ({ ap: on }), ttlMs: 6e4, now });
  assert.deepEqual(await cache.get(), { ap: false });
  on = true;
  cache.invalidate();
  assert.deepEqual(await cache.get(), { ap: true });
});

test('createSnapshotCache: 读失败不缓存，下一次立刻重试', async () => {
  const { now } = clock(0);
  let calls = 0;
  const cache = createSnapshotCache({
    read: async () => {
      calls++;
      if (calls === 1) throw new Error('storage 抖动');
      return { ok: true };
    },
    ttlMs: 6e4,
    now,
  });
  await assert.rejects(() => cache.get(), /抖动/);
  assert.deepEqual(await cache.get(), { ok: true });
  assert.equal(calls, 2);
});

test('createWallProbe: 同 URL 在 TTL 内不重算（省掉 innerText 强制 layout）', () => {
  const { now, advance } = clock(0);
  let calls = 0;
  let href = 'https://mooc.ctt.cn/#/home';
  const probe = createWallProbe({
    key: () => href,
    read: () => { calls++; return ''; },
    ttlMs: 15e3,
    now,
  });
  assert.equal(probe(), '');
  advance(1e4);
  assert.equal(probe(), '');
  assert.equal(calls, 1);
  advance(5001);
  assert.equal(probe(), '');
  assert.equal(calls, 2, 'TTL 到期后重算');
});

test('createWallProbe: URL 变化立即重算（SPA 跳登录页不能等 TTL）', () => {
  const { now } = clock(0);
  let href = 'https://mooc.ctt.cn/#/home';
  const probe = createWallProbe({
    key: () => href,
    read: () => (/oauth|login/i.test(href) ? '平台跳转到登录页' : ''),
    ttlMs: 15e3,
    now,
  });
  assert.equal(probe(), '');
  href = 'https://mooc.ctt.cn/oauth/#login/abc';
  assert.equal(probe(), '平台跳转到登录页');
});

test('createWallProbe: read 只在未命中时调用，命中缓存不碰 DOM', () => {
  const { now } = clock(0);
  let domReads = 0;
  const probe = createWallProbe({
    key: () => 'same',
    read: () => { domReads++; return '页面出现登录表单'; },
    ttlMs: 15e3,
    now,
  });
  probe();
  probe();
  probe();
  assert.equal(domReads, 1);
});

test('createWallProbe / createSnapshotCache: 缺依赖直接报错（别静默退化成每 tick 读一次）', () => {
  assert.throws(() => createWallProbe({ key: () => 'x' }), /需要 read/);
  assert.throws(() => createWallProbe({ read: () => '' }), /需要 key/);
  assert.throws(() => createSnapshotCache({}), /需要 read/);
});
