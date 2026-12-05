/** 从 Tasks.tsx 的 csv() 内抽出（原样搬移，行为不变）供单测：CSV 单元格转义 + 公式注入防护。 */
export function csvEsc(v: unknown): string {
  const s = String(v);
  // CSV 公式注入防护：以 =+-@ 或制表符开头的值前置单引号，防 Excel/WPS 当公式执行
  const guarded = /^[=+\-@\t]/.test(s) ? `'${s}` : s;
  return `"${guarded.replace(/"/g, '""')}"`;
}
