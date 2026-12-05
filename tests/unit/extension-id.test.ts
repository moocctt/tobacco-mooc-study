/** 扩展 ID 工具: Chrome key → id 反推算法（scripts/lib/extension-id.mjs） */
import { afterEach, describe, expect, it } from 'vitest';
import { idFromKey, readExpectedId } from '../../scripts/lib/extension-id.mjs';
import { createTmpDir, removeTmpDir, writeTextFile } from './helpers/tmp-files.mjs';

// 独立预计算的固定向量（sha256(DER(key)) 前 16 字节, 半字节映射 a-p）
const KEY_A = 'MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1test';
const ID_A = 'bjehdeplcmofifcppclnagkpmjdicbch';
const KEY_B = 'AAAAMQ==';
const ID_B = 'mmhemamdfdpocmaahkppinmhnlffggdi';

const tmpRoots: string[] = [];
function makeTmpRoot(manifests: Record<string, string>): string {
  const root = createTmpDir();
  tmpRoots.push(root);
  for (const [rel, json] of Object.entries(manifests)) writeTextFile(root, rel, json);
  return root;
}
afterEach(() => {
  for (const r of tmpRoots.splice(0)) removeTmpDir(r);
});

describe('idFromKey', () => {
  it('固定向量: sha256 前 16 字节按半字节映射成 a-p', () => {
    expect(idFromKey(KEY_A)).toBe(ID_A);
    expect(idFromKey(KEY_B)).toBe(ID_B);
  });
  it('结果格式: 32 个字符且都在 a-p', () => {
    const id = idFromKey(KEY_A);
    expect(id).toHaveLength(32);
    expect(id).toMatch(/^[a-p]+$/);
  });
});

describe('readExpectedId', () => {
  it('root 下有 manifest.json（含 key）时反推 ID', () => {
    const root = makeTmpRoot({ 'extension/manifest.json': JSON.stringify({ key: KEY_A }) });
    expect(readExpectedId(root)).toBe(ID_A);
  });
  it('WXT 产物 .output/chrome-mv3-dev/manifest.json 优先于原生 extension/manifest.json', () => {
    const root = makeTmpRoot({
      'extension/manifest.json': JSON.stringify({ key: KEY_A }),
      '.output/chrome-mv3-dev/manifest.json': JSON.stringify({ key: KEY_B }),
    });
    expect(readExpectedId(root)).toBe(ID_B);
  });
  it('无任何候选 manifest 时返回空串', () => {
    const root = makeTmpRoot({});
    expect(readExpectedId(root)).toBe('');
  });
  it('manifest 损坏（非法 JSON）时跳过并返回空串', () => {
    const root = makeTmpRoot({ 'extension/manifest.json': '{broken' });
    expect(readExpectedId(root)).toBe('');
  });
  it('manifest 无 key 字段时返回空串', () => {
    const root = makeTmpRoot({ 'extension/manifest.json': JSON.stringify({ name: 'x' }) });
    expect(readExpectedId(root)).toBe('');
  });
});
