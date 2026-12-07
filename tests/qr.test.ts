import test from "node:test"
import assert from "node:assert/strict"
import { PNG } from "pngjs"
import { pngToAscii, qrAscii, qrFits, qrLoginBoth } from "../src/backend/qr.ts"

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
