import { describe, expect, it } from 'vitest';
import { asRow, dayKey, num, toBool } from '../src/util/coerce.js';

describe('toBool：平台/前端把布尔序列化成字符串时的收窄', () => {
  it('真布尔与数字', () => {
    expect(toBool(true)).toBe(true);
    expect(toBool(false)).toBe(false);
    expect(toBool(1)).toBe(true);
    expect(toBool(0)).toBe(false);
    expect(toBool(NaN)).toBeUndefined();
  });

  it('字符串（含大小写与空格）', () => {
    for (const v of ['true', ' TRUE ', '1', 'yes', 'on']) expect(toBool(v)).toBe(true);
    for (const v of ['false', 'False', '0', '', 'no', 'off', '  ']) expect(toBool(v)).toBe(false);
  });

  it('认不得的值给 undefined，由调用方决定报错还是沿用旧值', () => {
    for (const v of ['maybe', '2', 'null', undefined, null, {}, []]) expect(toBool(v)).toBeUndefined();
  });
});

describe('num / asRow：平台缺字段兜底', () => {
  it('num 非数字一律 0', () => {
    expect(num('42')).toBe(42);
    expect(num(null)).toBe(0);
    expect(num(undefined)).toBe(0);
    expect(num('abc')).toBe(0);
  });

  it('asRow 非对象一律 {}', () => {
    expect(asRow({ a: 1 })).toEqual({ a: 1 });
    expect(asRow(null)).toEqual({});
    expect(asRow([])).toEqual({});
    expect(asRow('x')).toEqual({});
  });
});

describe('dayKey：本地日，不是 UTC 日', () => {
  it('按本地时区补零', () => {
    expect(dayKey(new Date(2026, 0, 5, 23, 30))).toBe('2026-01-05');
    expect(dayKey(new Date(2026, 11, 31, 0, 5))).toBe('2026-12-31');
  });

  it('本地日与 UTC 日不同时以本地为准（东八区 0 点后仍是当天）', () => {
    const local = new Date(2026, 5, 1, 0, 30); // 本地 6/1 00:30
    expect(dayKey(local)).toBe('2026-06-01');
  });
});
