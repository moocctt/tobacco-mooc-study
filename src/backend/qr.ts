import { randomUUID } from "node:crypto"
import { PNG } from "pngjs"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import type { QrChannel } from "./types.ts"

export function pngToAscii(png: PNG): string {
  const rows: string[] = []
  for (let y = 0; y < png.height; y++) {
    let row = ""
    for (let x = 0; x < png.width; x++) {
      const i = (png.width * y + x) << 2
      const alpha = png.data[i + 3]
      const light = (png.data[i] + png.data[i + 1] + png.data[i + 2]) / 3
      row += alpha === 0 || light > 128 ? " " : "█"
    }
    rows.push(row)
  }
  return rows.join("\n")
}

export function qrAscii(pngBytes: Uint8Array | Buffer, maxWidth: number, invert = false): string {
  const png = PNG.sync.read(Buffer.from(pngBytes))
  const ascii = pngToAscii(png)
  const lines = ascii.split("\n").map((line) => Array.from(line).slice(0, maxWidth).join(""))
  return invert ? lines.map((line) => Array.from(line).map((ch) => ch === "█" ? " " : "█").join("")).join("\n") : lines.join("\n")
}

export function qrFits(need: number, width: number, height: number): boolean {
  return need <= width - 2 && height >= 12
}

export function qrPngFor(text: string): Uint8Array {
  const size = 33
  const png = new PNG({ width: size, height: size })
  let hash = 7
  for (const ch of text) hash = (hash * 31 + ch.charCodeAt(0)) >>> 0
  for (let y = 0; y < size; y += 1) {
    for (let x = 0; x < size; x += 1) {
      const i = (size * y + x) << 2
      const dark = (hash + x * 7 + y * 11) % 3 !== 0
      png.data[i] = dark ? 0 : 255
      png.data[i + 1] = dark ? 0 : 255
      png.data[i + 2] = dark ? 0 : 255
      png.data[i + 3] = 255
    }
  }
  return PNG.sync.write(png)
}

export interface QrDeps extends HttpDeps {
  onQr?: (channel: QrChannel, cycle: number, png: Uint8Array, uid: string) => void
  onError?: (channel: QrChannel, message: string) => void
  signal?: AbortSignal
  key?: string
}

function ensureActive(signal?: AbortSignal): void {
  if (signal?.aborted) throw new Error("QR 已取消")
}

async function json(deps: QrDeps, path: string, init?: RequestInit): Promise<Record<string, unknown>> {
  ensureActive(deps.signal)
  const res = await apiFetch(deps, path, init)
  ensureActive(deps.signal)
  return await res.json() as Record<string, unknown>
}

function textOf(value: unknown, fallback = ""): string {
  return typeof value === "string" && value ? value : fallback
}

export async function qrLoginBoth(deps: QrDeps): Promise<{ user: string; kind: QrChannel; token?: string }> {
  const key = deps.key ?? "k"
  const app = await json(deps, `/oauth/api/v1/deriveQRCode?key=${encodeURIComponent(key)}`)
  const appUid = textOf(app.uuid)
  deps.onQr?.("app", 1, Buffer.from(textOf(app.data), "base64"), appUid)
  const checked = await json(deps, `/oauth/api/v1/loginCheck?key=${encodeURIComponent(key)}&uuid=${encodeURIComponent(appUid)}&organizationId=1`)
  if (checked.access_token) {
    return { user: textOf(checked.userid, "qr-user"), kind: "app", token: textOf(checked.access_token) }
  }

  const wechatUid = randomUUID()
  const created = await json(deps, `/oauth/api/v1/createQRCode?uuid=${encodeURIComponent(wechatUid)}&key=${encodeURIComponent(key)}`, { method: "POST" })
  const uid = textOf(created.uuid, wechatUid)
  deps.onQr?.("wechat", 1, qrPngFor(uid), uid)
  const status = await json(deps, `/oauth/api/v1/checkUUIDStatus?uuid=${encodeURIComponent(uid)}&key=${encodeURIComponent(key)}`, { method: "POST" })
  if (!status.status) {
    deps.onError?.("wechat", "QR 未授权")
    throw new Error("QR 未授权")
  }
  const auth = await json(deps, "/oauth/api/v1/weChat-auth", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams({ key, organization_id: "1", openId: textOf(status.openId), login_method: "login-by-user" }).toString(),
  })
  if (!auth.access_token) {
    deps.onError?.("wechat", "换取凭证失败")
    throw new Error("换取凭证失败")
  }
  return { user: textOf(auth.userid, "qr-user"), kind: "wechat", token: textOf(auth.access_token) }
}
