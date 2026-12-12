// 轮询型读取的短时快照：每 2s 一次的 tick 不必每次跨进程读存储。
// 失效有两条路：显式 invalidate()（接到 storage.onChanged 上，改开关/切账号立即生效）与 TTL 硬顶
// （万一事件没送到，最迟 ttlMs 后仍然读到新值）。读失败不缓存，下一次 tick 会立刻重试。
export function createSnapshotCache({ read, ttlMs = 1e4, now = Date.now }) {
  if (typeof read !== 'function') throw new Error('createSnapshotCache 需要 read');
  let snap = null;
  let at = 0;
  return {
    invalidate() {
      snap = null;
      at = 0;
    },
    /** 返回快照；未命中（或过期）时 await read() 刷新。 */
    async get() {
      if (snap === null || now() - at > ttlMs) {
        const val = await read();
        snap = val || {};
        at = now();
      }
      return snap;
    },
  };
}
