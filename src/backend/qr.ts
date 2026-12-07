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

export interface QrDeps extends HttpDeps {
  onQr?: (channel: QrChannel, cycle: number, png: Uint8Array, uid: string) => void
  onError?: (channel: QrChannel, message: string) => void
}

async function json(deps: QrDeps, path: string): Promise<Record<string, any>> {
  const res = await apiFetch(deps, path)
  return res.json() as Promise<Record<string, any>>
}

export async function qrLoginBoth(deps: QrDeps): Promise<{ user: string; kind: QrChannel }> {
  const app = await json(deps, "/oauth/api/v1/deriveQRCode")
  deps.onQr?.("app", 1, Buffer.from(String(app.data ?? ""), "base64"), String(app.uuid ?? ""))
  const checked = await json(deps, "/oauth/api/v1/loginCheck?key=k")
  if (checked.access_token) return { user: String(checked.userid ?? "qr-user"), kind: "app" }

  const wechat = await json(deps, "/oauth/api/v1/createQRCode?uuid=w")
  deps.onQr?.("wechat", 1, new Uint8Array(), String(wechat.uuid ?? ""))
  const status = await json(deps, "/oauth/api/v1/checkUUIDStatus?uuid=w")
  if (!status.status) {
    deps.onError?.("wechat", "QR 未授权")
    throw new Error("QR 未授权")
  }
  const auth = await json(deps, "/oauth/api/v1/weChat-auth?openId=o")
  if (!auth.access_token) {
    deps.onError?.("wechat", "换取凭证失败")
    throw new Error("换取凭证失败")
  }
  return { user: String(auth.userid ?? "qr-user"), kind: "wechat" }
}
