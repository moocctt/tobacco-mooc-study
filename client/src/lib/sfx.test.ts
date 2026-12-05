import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

// sfx.ts 的静音开关：localStorage 持久化 + Safari 无痕等场景的降级（读写失败按默认不静音）
const MUTE_KEY = 'sfx-muted';

function makeStorage(opts: { throwing?: boolean } = {}): Storage {
  const map = new Map<string, string>();
  const guard = <T>(fn: () => T): T => {
    if (opts.throwing) throw new Error('SecurityError');
    return fn();
  };
  return {
    getItem: (k: string) => guard(() => map.get(k) ?? null),
    setItem: (k: string, v: string) => guard(() => void map.set(k, v)),
    removeItem: (k: string) => guard(() => void map.delete(k)),
    clear: () => guard(() => void map.clear()),
    key: (i: number) => guard(() => [...map.keys()][i] ?? null),
    get length() { return map.size; },
  };
}

describe('sfx mute switch', () => {
  let store: Storage;
  beforeEach(() => {
    store = makeStorage();
    vi.stubGlobal('localStorage', store);
  });
  afterEach(() => vi.unstubAllGlobals());

  it('默认不静音（无持久化值）', async () => {
    const { isMuted } = await import('./sfx');
    expect(isMuted()).toBe(false);
  });

  it('setMuted(true) 持久化 "1" 且 isMuted 读回 true', async () => {
    const { isMuted, setMuted } = await import('./sfx');
    setMuted(true);
    expect(store.getItem(MUTE_KEY)).toBe('1');
    expect(isMuted()).toBe(true);
  });

  it('setMuted(false) 覆盖为 "0"', async () => {
    const { isMuted, setMuted } = await import('./sfx');
    setMuted(true);
    setMuted(false);
    expect(store.getItem(MUTE_KEY)).toBe('0');
    expect(isMuted()).toBe(false);
  });

  it('localStorage 访问抛异常时降级：isMuted 返回 false 不炸', async () => {
    vi.stubGlobal('localStorage', makeStorage({ throwing: true }));
    const { isMuted, setMuted } = await import('./sfx');
    expect(() => setMuted(true)).not.toThrow();
    expect(isMuted()).toBe(false);
  });
});
