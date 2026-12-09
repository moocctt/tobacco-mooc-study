// 凭据同步的云端副本加密（审视 P0-2）。
// 目标：不让明文密码进入 chrome.storage.sync —— 该区域随浏览器账号同步到云端，
// 泄露面远大于本机磁盘。密钥随扩展分发，能挡住"只拿到云端数据、没有扩展包"的场景；
// 不声称能防御可读扩展包的本地攻击者（那类攻击者本就能读本机 vault）。
// 本机 storage.local 仍存明文：自动续登要按需取用，且本地已有 OS 账号隔离。
const KEY_HEX = "9a3f1c7e5b2d8a046f1e9c3b7a5d2e80c4b6f9a1d3e7c5b208f4a6d1e9c3b7a5";
const enc = new TextEncoder();
const dec = new TextDecoder();
const b64 = (u8) => btoa(String.fromCharCode(...u8));
const unb64 = (s) => Uint8Array.from(atob(s), (c) => c.charCodeAt(0));
async function aesKey() {
  const raw = Uint8Array.from(KEY_HEX.match(/../g), (h) => parseInt(h, 16));
  return await crypto.subtle.importKey("raw", raw, { name: "AES-GCM" }, false, ["encrypt", "decrypt"]);
}
async function seal(plain) {
  const iv = crypto.getRandomValues(new Uint8Array(12));
  const ct = await crypto.subtle.encrypt({ name: "AES-GCM", iv }, await aesKey(), enc.encode(String(plain)));
  return `v1.${b64(iv)}.${b64(new Uint8Array(ct))}`;
}
async function open(sealed) {
  // 旧版云端副本是明文 map：平滑读回，下一次写入时自然升级为密文。
  // 只有形如 v1.<base64>.<base64> 才当密文，避免以 v1. 开头的明文密码被误判。
  if (typeof sealed !== "string" || !/^v1\.[A-Za-z0-9+/=]+\.[A-Za-z0-9+/=]+$/.test(sealed)) return sealed;
  const parts = sealed.split(".");
  try {
    const plain = await crypto.subtle.decrypt(
      { name: "AES-GCM", iv: unb64(parts[1]) }, await aesKey(), unb64(parts[2]));
    return dec.decode(plain);
  } catch {
    return "";
  }
}
export { open, seal };
