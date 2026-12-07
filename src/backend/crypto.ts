import { createCipheriv, createDecipheriv } from "node:crypto"

const KEY = Buffer.from("d8cg8gVakEq9Agup", "utf8")

export function encField(value: unknown): string {
  if (value === null || value === undefined || value === "") return ""
  const text = typeof value === "boolean" ? (value ? "true" : "false") : String(value)
  const data = Buffer.from(text, "utf8")
  const pad = 16 - (data.length % 16)
  const cipher = createCipheriv("aes-128-ecb", KEY, null)
  return Buffer.concat([cipher.update(Buffer.concat([data, Buffer.alloc(pad, pad)])), cipher.final()]).toString("base64")
}

export function decryptField(value: string): string {
  if (!value) return ""
  const decipher = createDecipheriv("aes-128-ecb", KEY, null)
  const data = Buffer.concat([decipher.update(Buffer.from(value, "base64")), decipher.final()])
  return data.subarray(0, data.length - data[data.length - 1]).toString("utf8")
}
