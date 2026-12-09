import test from "node:test"
import assert from "node:assert/strict"
import { PNG } from "pngjs"
import { pngToAscii, qrAscii, qrFits, qrLoginBoth, qrPngFor } from "../src/backend/qr.ts"
import { decryptField } from "../src/backend/crypto.ts"

const tiny = PNG.sync.write(new PNG({ width: 2, height: 2 })).toString("base64")

test("pngToAscii maps dark and light pixels", () => {
  const png = new PNG({ width: 2, height: 2 })
  for (let i = 0; i < png.data.length; i += 4) { png.data[i] = 0; png.data[i + 1] = 0; png.data[i + 2] = 0; png.data[i + 3] = 255 }
  const ascii = pngToAscii(png)
  assert.equal(ascii.split("\n").length, 2)
  assert.match(ascii, /█/)
})

test("qrAscii applies invert and max width", () => {
  const png = Buffer.from(tiny, "base64")
  assert.notEqual(qrAscii(png, 2, false), qrAscii(png, 2, true))
  assert.ok(qrAscii(png, 1).split("\n").every((l) => Array.from(l).length <= 1))
})

test("qrFits follows terminal size", () => {
  assert.equal(qrFits(33, 40, 20), true)
  assert.equal(qrFits(60, 40, 20), false)
  assert.equal(qrFits(56, 60, 20), true)
})

test("qrLoginBoth polls app and wechat channels", async () => {
  const calls: string[] = []
  const result = await qrLoginBoth({
    fetchImpl: async (url: string) => {
      calls.push(url)
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "u1", data: tiny }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({}), { status: 200 })
      if (url.includes("createQRCode")) return new Response(JSON.stringify({ uuid: "u2" }), { status: 200 })
      if (url.includes("checkUUIDStatus")) return new Response(JSON.stringify({ status: true, openId: "o" }), { status: 200 })
      return new Response(JSON.stringify({ access_token: "tok2" }), { status: 200 })
    },
    token: () => "",
    onQr: () => {},
    onError: () => {},
  } as any)
  assert.equal(result.kind, "wechat")
  assert.ok(calls.some((c) => c.includes("deriveQRCode")))
  assert.ok(calls.some((c) => c.includes("createQRCode")))
})

test("qrPngFor renders a scannable QR (not a hash checkerboard)", () => {
  const a = qrPngFor("https://example.invalid/login/a/v5/online")
  const b = qrPngFor("https://example.invalid/login/b/v5/online")
  assert.notDeepEqual(a, b)                        // 内容不同 → 图不同
  const png = PNG.sync.read(Buffer.from(a))
  assert.ok(png.width > 40 && png.height > 40)     // 带静区、可扫尺寸
  const dark = (x: number, y: number) => {
    const i = (png.width * y + x) << 2
    return png.data[i] < 128
  }
  // 三个定位角：7×7  finder pattern（外实内空中心实）
  assert.equal(dark(10, 10), true)
  assert.equal(dark(14, 14), false)
  assert.equal(dark(18, 18), true)
})

test("qrLoginBoth encrypts app check params and wechat auth fields", async () => {
  const calls: { url: string; body?: string }[] = []
  await qrLoginBoth({
    fetchImpl: async (url: string, init?: RequestInit) => {
      calls.push({ url, body: init?.body as string | undefined })
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "u1", data: tiny }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({ access_token: "tk", userid: "me" }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    token: () => "",
  } as any)
  const check = new URL(calls.find((c) => c.url.includes("loginCheck"))!.url)
  assert.equal(decryptField(check.searchParams.get("uuid") ?? ""), "u1")
  assert.equal(decryptField(check.searchParams.get("organizationId") ?? ""), "1")
  assert.equal(check.searchParams.get("key"), "k")
})

test("qrLoginBoth poll cycles reissue codes and respect sleep", async () => {
  let n = 0
  const slept: number[] = []
  const result = await qrLoginBoth({
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) { n += 1; return new Response(JSON.stringify({ uuid: `u${n}`, data: tiny }), { status: 200 }) }
      if (url.includes("loginCheck")) return new Response(JSON.stringify(n >= 2 ? { access_token: "tk" } : {}), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    token: () => "",
    poll: { ttlMs: 10, cycles: 3, intervalMs: 1, sleep: async (ms) => { slept.push(ms) } },
  } as any)
  assert.equal(result.kind, "app")
  assert.equal(n, 2)                               // 第一张码未扫 → 换第二张
  assert.ok(slept.length >= 1)
})


test("qrLoginBoth wechat channel polls with sleep until authorized", async () => {
  let statusCalls = 0
  const slept: number[] = []
  const result = await qrLoginBoth({
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "u1", data: tiny }), { status: 200 })
      if (url.includes("loginCheck")) return new Response(JSON.stringify({}), { status: 200 })
      if (url.includes("createQRCode")) return new Response(JSON.stringify({ uuid: "w1" }), { status: 200 })
      if (url.includes("checkUUIDStatus")) {
        statusCalls += 1
        return new Response(JSON.stringify(statusCalls >= 2 ? { status: true, openId: "o1" } : {}), { status: 200 })
      }
      if (url.includes("weChat-auth")) return new Response(JSON.stringify({ access_token: "wtok", userid: "wu" }), { status: 200 })
      return new Response("{}", { status: 200 })
    },
    token: () => "",
    poll: { ttlMs: 100, cycles: 1, intervalMs: 1, sleep: async (ms) => { slept.push(ms) } },
  } as any)
  assert.equal(result.kind, "wechat")
  assert.equal(result.token, "wtok")
  assert.equal(statusCalls, 2)
  assert.ok(slept.length >= 1, "wechat 未授权时应 sleep 后再查")
})


test("qrLoginBoth uses default sleep when no poll.sleep provided", async () => {
  let loginChecks = 0
  const result = await qrLoginBoth({
    fetchImpl: async (url: string) => {
      if (url.includes("deriveQRCode")) return new Response(JSON.stringify({ uuid: "u3", data: tiny }), { status: 200 })
      if (url.includes("loginCheck")) { loginChecks += 1; return new Response(JSON.stringify(loginChecks >= 2 ? { access_token: "dtok" } : {}), { status: 200 }) }
      return new Response("{}", { status: 200 })
    },
    token: () => "",
    poll: { ttlMs: 200, cycles: 1, intervalMs: 1 },
  } as any)
  assert.equal(result.kind, "app")
  assert.equal(loginChecks, 2)
})
