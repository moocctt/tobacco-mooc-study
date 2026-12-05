import { describe, expect, it } from 'vitest';
import { csvEsc } from './csv';

// 公式注入防护：以 =+-@ 或制表符开头的单元格前置单引号（防 Excel/WPS 当公式执行）
describe('csvEsc', () => {
  it('普通值加引号包裹，不改动内容', () => {
    expect(csvEsc('数据结构')).toBe('"数据结构"');
    expect(csvEsc('a,b')).toBe('"a,b"');
  });

  it('以 = 开头的值前置单引号（公式注入防护）', () => {
    expect(csvEsc('=1+1')).toEqual('"\'=1+1"');
    expect(csvEsc('=cmd|\' /C calc\'!A0')).toEqual('"\'=cmd|\' /C calc\'!A0"');
  });

  it('以 + - @ 开头的值同样前置单引号', () => {
    expect(csvEsc('+SUM(A1)')).toEqual('"\'+SUM(A1)"');
    expect(csvEsc('-2')).toEqual('"\'-2"');
    expect(csvEsc('@x')).toEqual('"\'@x"');
  });

  it('以制表符开头的值前置单引号', () => {
    expect(csvEsc('\t注入')).toEqual('"\'\t注入"');
  });

  it('中间出现的 =+-@ 不触发防护', () => {
    expect(csvEsc('a=b')).toBe('"a=b"');
  });

  it('双引号按 CSV 规则翻倍（在防护之后再转义）', () => {
    expect(csvEsc('说"话"')).toEqual('"说""话"""');
    expect(csvEsc('="x"')).toEqual('"\'=""x"""');
  });

  it('非字符串输入先 String() 再处理', () => {
    expect(csvEsc(5)).toBe('"5"');
    expect(csvEsc(null)).toBe('"null"');
    expect(csvEsc(undefined)).toBe('"undefined"');
  });
});
