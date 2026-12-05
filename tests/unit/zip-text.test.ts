/** zip 按名读文本条目（scripts/lib/zip-text.mjs, 与 zip-manifest 共用中央目录遍历逻辑） */
import { beforeEach, afterEach, describe, expect, it } from 'vitest';
import { readZipText } from '../../scripts/lib/zip-text.mjs';
import { writeZipFile, writeZipFileWithTrailer } from './helpers/make-zip.mjs';
import { createTmpDir, removeTmpDir, writeTextFile, joinPath } from './helpers/tmp-files.mjs';

let dir: string;
beforeEach(() => {
  dir = createTmpDir();
});
afterEach(() => {
  removeTmpDir(dir);
});

describe('readZipText', () => {
  it('store 条目按原文读出', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile([{ name: 'a.txt', content: 'hello 你好' }], zipPath);
    expect(readZipText(zipPath, 'a.txt')).toBe('hello 你好');
  });
  it('deflate 条目解压后读出', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile(
      [
        { name: 'a.txt', content: 'plain' },
        { name: 'b.txt', content: 'compressed-content'.repeat(20), method: 8 },
      ],
      zipPath,
    );
    expect(readZipText(zipPath, 'b.txt')).toBe('compressed-content'.repeat(20));
  });
  it('EOCD 后带尾部字节（zip comment）也能向前回扫找到条目', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFileWithTrailer([{ name: 'a.txt', content: 'ok' }], zipPath, 'trailing junk comment');
    expect(readZipText(zipPath, 'a.txt')).toBe('ok');
  });
  it('条目不存在时抛错', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile([{ name: 'a.txt', content: 'ok' }], zipPath);
    expect(() => readZipText(zipPath, 'missing.txt')).toThrow(/missing\.txt/);
  });
  it('非 zip 数据（缺 EOCD）抛错', () => {
    const badPath = writeTextFile(dir, 'bad.zip', 'garbage-data-not-a-zip-file');
    expect(() => readZipText(badPath, 'a.txt')).toThrow(/EOCD/);
  });
});
