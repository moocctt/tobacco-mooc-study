/** zip 中央目录遍历与 manifest 读取（scripts/lib/zip-manifest.mjs, 不依赖 unzip 命令） */
import { beforeEach, afterEach, describe, expect, it } from 'vitest';
import { listZipEntries, readManifest } from '../../scripts/lib/zip-manifest.mjs';
import { writeZipFile } from './helpers/make-zip.mjs';
import { createTmpDir, removeTmpDir, writeTextFile, joinPath } from './helpers/tmp-files.mjs';

const manifestJson = JSON.stringify({ manifest_version: 3, name: '测试扩展', version: '1.0.0' });

let dir: string;
beforeEach(() => {
  dir = createTmpDir();
});
afterEach(() => {
  removeTmpDir(dir);
});

describe('listZipEntries', () => {
  it('按顺序列出全部条目名（含目录条目）', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile(
      [
        { name: 'dir/', content: '' },
        { name: 'manifest.json', content: manifestJson },
        { name: 'background.js', content: 'console.log(1)' },
      ],
      zipPath,
    );
    expect(listZipEntries(zipPath)).toEqual(['dir/', 'manifest.json', 'background.js']);
  });
  it('deflate 压缩条目也能列出', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile([{ name: 'a.txt', content: 'x'.repeat(200), method: 8 }], zipPath);
    expect(listZipEntries(zipPath)).toEqual(['a.txt']);
  });
  it('非 zip 数据（缺 EOCD）抛错', () => {
    const badPath = writeTextFile(dir, 'bad.zip', 'not a zip at all, too short for eocd');
    expect(() => listZipEntries(badPath)).toThrow(/EOCD/);
  });
  it('空文件（扫描不到 EOCD）抛错', () => {
    const emptyPath = writeTextFile(dir, 'empty.zip', '');
    expect(() => listZipEntries(emptyPath)).toThrow(/EOCD/);
  });
});

describe('readManifest', () => {
  it('store 条目: 取出并解析 manifest.json', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile([{ name: 'manifest.json', content: manifestJson }], zipPath);
    expect(readManifest(zipPath)).toEqual({ manifest_version: 3, name: '测试扩展', version: '1.0.0' });
  });
  it('deflate 条目: 解压后解析 manifest.json', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile(
      [
        { name: 'icon.png', content: 'fake', method: 0 },
        { name: 'manifest.json', content: manifestJson, method: 8 },
      ],
      zipPath,
    );
    expect(readManifest(zipPath)).toEqual(expect.objectContaining({ name: '测试扩展' }));
  });
  it('zip 里没有 manifest.json 时抛错', () => {
    const zipPath = joinPath(dir, 'a.zip');
    writeZipFile([{ name: 'other.txt', content: 'hi' }], zipPath);
    expect(() => readManifest(zipPath)).toThrow(/manifest\.json/);
  });
  it('非 zip 数据抛错', () => {
    const emptyPath = writeTextFile(dir, 'empty.zip', '');
    expect(() => readManifest(emptyPath)).toThrow(/EOCD/);
  });
});
