// W2 回归：owned media 最后一轮必须带 flush=true，否则小节 finishStatus 不翻转（专题不结算）。
// 逆向依据：origin/main:userscript/tobacco-mooc-fast.user.js:735-740（实测 12×flush=false + 1×flush=true → fin=2）。
// engine 直连 platformReq、无注入 transport，故对源码做静态守卫，防止后续改动回退为恒 false。
import { readFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';
import { describe, expect, it } from 'vitest';

const here = dirname(fileURLToPath(import.meta.url));
const engineSrc = readFileSync(join(here, '../src/engine/engine.ts'), 'utf8');

describe('W2 owned media 终报 flush', () => {
  it('按 isFinal 在最后一轮上报 flush=true', () => {
    expect(engineSrc).toMatch(/const isFinal = rem - step <= 0;/);
    expect(engineSrc).toMatch(/flush: isFinal \? 'true' : 'false',/);
  });

  it('课程库（library=true）全字段 AES 分支不带 flush（逆向 analysis.md §7.1）', () => {
    const libBlock = engineSrc.match(/data: library\s*\n\s*\? \{[\s\S]*?\n\s*: \{/)?.[0] ?? '';
    expect(libBlock.length).toBeGreaterThan(0);
    expect(libBlock).not.toContain('flush');
  });
});
