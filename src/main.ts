import { runApp } from "tui"
import { Buffer } from "node:buffer"
import { existsSync, mkdirSync, readFileSync, writeFileSync } from "node:fs"
import { dirname, resolve } from "node:path"
import { createApp } from "./app/createApp.ts"
import { resolveUser } from "./backend/auth.ts"
import { createStudyGateway } from "./backend/index.ts"

const args = process.argv.slice(2)
const mode = args.includes("--mode=audio") ? "audio" : args.includes("--mode=video") ? "video" : "auto"
const dryRun = args.includes("--dry-run")
const userArg = args.find((a) => a.startsWith("--user="))?.slice(7)
const fs = {
  readFile: (path: string) => existsSync(path) ? readFileSync(path, "utf8") : null,
  writeFile: (path: string, text: string) => { mkdirSync(dirname(resolve(path)), { recursive: true }); writeFileSync(path, text) },
  mkdir: (path: string): void => { mkdirSync(path, { recursive: true }) },
}
const user = userArg || resolveUser(fs, process.env) || "default"
const gateway = createStudyGateway({ fetchImpl: fetch, fs, env: process.env, now: Date.now, user })
const writeQr = (path: string, bytes: Uint8Array) => {
  mkdirSync(dirname(resolve(path)), { recursive: true })
  writeFileSync(path, Buffer.from(bytes))
}
const created = createApp({
  gateway,
  mode,
  dryRun,
  columns: process.stdout.columns || 80,
  rows: process.stdout.rows || 24,
  writeFile: writeQr,
})
const app = runApp(created)
created.attach(app)
