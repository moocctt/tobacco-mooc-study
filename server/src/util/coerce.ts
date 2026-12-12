// 平台字段千奇百怪：数字常是字符串、布尔常是 "false"/0/"off"。这里集中做一次宽松收窄，
// 免得每个路由各写一份（此前 engine.ts 与 platform/service.ts 各有一份 num/asRow，api.ts 与
// scheduler.ts 各有一份 dayKey —— 改一处漏一处）。
export type Row = Record<string, unknown>;

/** 数字字段：无法解析一律 0（平台缺字段比 0 更常见）。 */
export const num = (v: unknown): number => Number(v) || 0;

/** 对象字段：非对象一律 {}。 */
export const asRow = (v: unknown): Row => (v && typeof v === 'object' && !Array.isArray(v) ? (v as Row) : {});

/**
 * 布尔字段：`Boolean("false") === true` 是经典坑（前端把开关序列化成字符串时，关变成开）。
 * 认得的字符串才给结论，认不得的返回 undefined 让调用方决定报错还是沿用旧值。
 */
export function toBool(v: unknown): boolean | undefined {
  if (typeof v === 'boolean') return v;
  if (typeof v === 'number') return Number.isFinite(v) ? v !== 0 : undefined;
  if (typeof v === 'string') {
    const s = v.trim().toLowerCase();
    if (s === '1' || s === 'true' || s === 'yes' || s === 'on') return true;
    if (s === '' || s === '0' || s === 'false' || s === 'no' || s === 'off') return false;
  }
  return undefined;
}

/** 本地时区的 YYYY-MM-DD（"今天"必须按用户本地日算，不能用 toISOString 的 UTC 日）。 */
export const dayKey = (d: Date): string =>
  `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;
