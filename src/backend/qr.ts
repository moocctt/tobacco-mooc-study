import { randomUUID } from "node:crypto"
import { PNG } from "pngjs"
import QRCode from "qrcode"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { encField } from "./crypto.ts"
import type { QrChannel } from "./types.ts"

const WECHAT_QR_URL = "https://wx.zhixueyun.com/mswx/wechat/tobaccoQR/login/{uuid}/v5/online"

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

/** 手机可扫的真实二维码 PNG（旧实现是 hash 棋盘格，扫不出来）。 */
export function qrPngFor(text: string): Uint8Array {
  const qr = QRCode.create(text, { errorCorrectionLevel: "M" })
  const n = qr.modules.size
  const scale = 4
  const border = 2
  const dim = (n + border * 2) * scale
  const png = new PNG({ width: dim, height: dim })
  for (let y = 0; y < dim; y += 1) {
    for (let x = 0; x < dim; x += 1) {
      const mx = Math.floor(x / scale) - border
      const my = Math.floor(y / scale) - border
      const dark = mx >= 0 && my >= 0 && mx < n && my < n && qr.modules.get(my, mx)
      const i = (dim * y + x) << 2
      const v = dark ? 0 : 255
      png.data[i] = v
      png.data[i + 1] = v
      png.data[i + 2] = v
      png.data[i + 3] = 255
    }
  }
  return PNG.sync.write(png)
}

export interface QrPollOptions {
  ttlMs?: number
  cycles?: number
  intervalMs?: number
  sleep?: (ms: number) => Promise<void>
}

export interface QrDeps extends HttpDeps {
  onQr?: (channel: QrChannel, cycle: number, png: Uint8Array, uid: string) => void
  onError?: (channel: QrChannel, message: string) => void
  signal?: AbortSignal
  key?: string
  /** CLI 入口开启 55s 轮询；缺省单次检查，兼容既有调用。 */
  poll?: QrPollOptions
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

const defaultSleep = async (ms: number): Promise<void> => { await new Promise<void>((resolve) => setTimeout(resolve, ms)) }

export async function qrLoginBoth(deps: QrDeps): Promise<{ user: string; kind: QrChannel; token?: string }> {
  const key = deps.key ?? "k"
  const cycles = deps.poll?.cycles ?? 1
  const ttlMs = deps.poll?.ttlMs ?? 0
  const intervalMs = deps.poll?.intervalMs ?? 0
  const sleep = deps.poll?.sleep ?? defaultSleep

  // APP 通道：服务端返回真实二维码；loginCheck 的 uuid/organizationId 必须 AES 加密（security:true）
  for (let cycle = 1; cycle <= cycles; cycle += 1) {
    ensureActive(deps.signal)
    const app = await json(deps, `/oauth/api/v1/deriveQRCode?key=${encodeURIComponent(key)}`)
    const appUid = textOf(app.uuid)
    deps.onQr?.("app", cycle, Buffer.from(textOf(app.data), "base64"), appUid)
    const deadline = Date.now() + ttlMs
    for (;;) {
      const checked = await json(deps, `/oauth/api/v1/loginCheck?key=${encodeURIComponent(key)}&uuid=${encodeURIComponent(encField(appUid))}&organizationId=${encodeURIComponent(encField(1))}`)
      if (checked.access_token) {
        return { user: textOf(checked.userid, "qr-user"), kind: "app", token: textOf(checked.access_token) }
      }
      if (Date.now() >= deadline) break
      await sleep(intervalMs)
      ensureActive(deps.signal)
    }
  }

  // 微信通道：服务端只登记 uuid，二维码本地渲染；weChat-auth 的 openId/organization_id 必须 AES
  const wechatUid = randomUUID()
  for (let cycle = 1; cycle <= cycles; cycle += 1) {
    ensureActive(deps.signal)
    const created = await json(deps, `/oauth/api/v1/createQRCode?uuid=${encodeURIComponent(wechatUid)}&key=${encodeURIComponent(key)}`, { method: "POST" })
    const uid = textOf(created.uuid, wechatUid)
    deps.onQr?.("wechat", cycle, qrPngFor(WECHAT_QR_URL.replace("{uuid}", uid)), uid)
    const deadline = Date.now() + ttlMs
    for (;;) {
      ensureActive(deps.signal)
      const status = await json(deps, `/oauth/api/v1/checkUUIDStatus?uuid=${encodeURIComponent(uid)}&key=${encodeURIComponent(key)}`, { method: "POST" })
      if (status.status) {
        const auth = await json(deps, "/oauth/api/v1/weChat-auth", {
          method: "POST",
          headers: { "Content-Type": "application/x-www-form-urlencoded" },
          body: new URLSearchParams({ key, organization_id: encField(1), openId: encField(textOf(status.openId)) }).toString(),
        })
        if (!auth.access_token) {
          deps.onError?.("wechat", "换取凭证失败")
          throw new Error("换取凭证失败")
        }
        return { user: textOf(auth.userid, "qr-user"), kind: "wechat", token: textOf(auth.access_token) }
      }
      if (Date.now() >= deadline) break
      await sleep(intervalMs)
    }
  }
  deps.onError?.("wechat", "QR 未授权")
  throw new Error("QR 未授权")
}
