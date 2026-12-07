import { runApp } from "tui"
import { createApp } from "./app/createApp.ts"
import { createStudyGateway } from "./backend/index.ts"

const args = process.argv.slice(2)
const mode = args.includes("--mode=audio") ? "audio" : args.includes("--mode=video") ? "video" : "auto"
const dryRun = args.includes("--dry-run")
const userArg = args.find((a) => a.startsWith("--user="))?.slice(7)

const created = createApp({
  gateway: createStudyGateway({ token: () => process.env.MOOC_TOKEN || "", refresh: async () => process.env.MOOC_TOKEN || "" }),
  mode,
  dryRun,
  columns: process.stdout.columns || 80,
  rows: process.stdout.rows || 24,
})
const app = runApp(created)
created.attach(app)
if (userArg) created.state.account.key = userArg
