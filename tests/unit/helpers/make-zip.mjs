/** 测试用最小 zip 构造器: 手写 local header + central directory + EOCD（与 scripts/lib/zip-*.mjs 的读取端对应） */
import { writeFileSync } from 'node:fs';
import { deflateRawSync } from 'node:zlib';

/**
 * @typedef {Object} ZipEntryInput
 * @property {string} name 条目名（目录条目以 / 结尾）
 * @property {string} content 条目文本内容（utf8）
 * @property {number} [method] 0 = store（默认），8 = deflate
 */

/** @param {ZipEntryInput[]} entries @returns {Buffer} */
function buildZip(entries) {
  const locals = [];
  const centrals = [];
  let offset = 0;
  for (const e of entries) {
    const method = e.method ?? 0;
    const raw = Buffer.from(e.content, 'utf8');
    const data = method === 8 ? deflateRawSync(raw) : raw;
    const name = Buffer.from(e.name, 'utf8');
    const crc = 0; // 读取端（zip-manifest / zip-text）不校验 crc，填 0 即可
    const local = Buffer.alloc(30);
    local.writeUInt32LE(0x04034b50, 0); // local file header sig
    local.writeUInt16LE(20, 4); // version needed
    local.writeUInt16LE(method, 8);
    local.writeUInt32LE(crc, 14);
    local.writeUInt32LE(data.length, 18); // csize
    local.writeUInt32LE(raw.length, 22); // usize
    local.writeUInt16LE(name.length, 26); // nameLen
    locals.push(local, name, data);

    const central = Buffer.alloc(46);
    central.writeUInt32LE(0x02014b50, 0); // central directory sig
    central.writeUInt16LE(20, 4);
    central.writeUInt16LE(20, 6);
    central.writeUInt16LE(method, 10);
    central.writeUInt32LE(crc, 16);
    central.writeUInt32LE(data.length, 20); // csize
    central.writeUInt32LE(raw.length, 24); // usize
    central.writeUInt16LE(name.length, 28); // nameLen
    central.writeUInt32LE(offset, 42); // local header offset
    centrals.push(central, name);

    offset += 30 + name.length + data.length;
  }
  const cd = Buffer.concat(centrals);
  const eocd = Buffer.alloc(22);
  eocd.writeUInt32LE(0x06054b50, 0); // EOCD sig
  eocd.writeUInt16LE(entries.length, 8); // entries on this disk
  eocd.writeUInt16LE(entries.length, 10); // total entries
  eocd.writeUInt32LE(cd.length, 12); // central dir size
  eocd.writeUInt32LE(offset, 16); // central dir offset
  return Buffer.concat([...locals, cd, eocd]);
}

/** @param {ZipEntryInput[]} entries @returns {Uint8Array} zip 文件字节 */
export function makeZip(entries) {
  return new Uint8Array(buildZip(entries));
}

/** 构造 zip 并写到磁盘（读取端按 zipPath 读文件） @param {ZipEntryInput[]} entries */
export function writeZipFile(entries, filePath) {
  writeFileSync(filePath, buildZip(entries));
}

/** EOCD 之后追加尾部字节（模拟带 zip comment 的文件, 用于测试 EOCD 回扫） @param {ZipEntryInput[]} entries */
export function writeZipFileWithTrailer(entries, filePath, trailer) {
  writeFileSync(filePath, Buffer.concat([buildZip(entries), Buffer.from(trailer, 'utf8')]));
}
