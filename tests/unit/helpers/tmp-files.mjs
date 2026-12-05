/** 测试用临时文件工具: 集中在这里（.mjs）, 让 .test.ts 不必直接 import node:fs/os/path */

import { mkdirSync, mkdtempSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { dirname, join } from 'node:path';

/** 创建一次性临时目录 */
export function createTmpDir(prefix = 'mooc-unit-') {
  return mkdtempSync(join(tmpdir(), prefix));
}

/** 递归删除临时目录（幂等） */
export function removeTmpDir(path) {
  rmSync(path, { recursive: true, force: true });
}

/** 拼路径 */
export function joinPath(root, ...parts) {
  return join(root, ...parts);
}

/** 写文本文件（自动建父目录）, 返回完整路径 */
export function writeTextFile(root, relPath, content) {
  const p = join(root, relPath);
  mkdirSync(dirname(p), { recursive: true });
  writeFileSync(p, content);
  return p;
}
