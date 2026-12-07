import { runApp } from "tui"
import { createApp } from "./app/createApp.ts"
import { createStudyGateway } from "./backend/index.ts"
import { existsSync, readFileSync, writeFileSync, mkdirSync } from "node:fs"
import { dirname, resolve } from "node:path"

const args = process.argv.slice(2)
const mode = args.includes("--mode=audio") ? "audio" : args.includes("--mode=video") ? "video" : "auto"
const dryRun = args.includes("--dry-run")
const userArg = args.find((a) => a.startsWith("--user="))?.slice(7)
const fs = {
  readFile: (path: string) => existsSync(path) ? readFileSync(path, "utf8") : null,
  writeFile: (path: string, text: string) => { mkdirSync(dirname(resolve(path)), { recursive: true }); writeFileSync(path, text) },
  mkdir: (path: string) => mkdirSync(path, { recursive: true }),
}
const user = userArg || process.env.MOOC_USER || process.env.MOOC_LOGIN || "default"
const gateway = createStudyGateway({ fetchImpl: fetch, fs, env: process.env, now: Date.now, user })
const created = createApp({ gateway, mode, dryRun, columns: process.stdout.columns || 80, rows: process.stdout.rows || 24 })
const app = runApp(created)
created.attach(app)
