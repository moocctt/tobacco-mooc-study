export interface ResultFields {
  ok: boolean
  mode: string
  [key: string]: string | number | boolean
}

export function resultLine(fields: ResultFields): string {
  const entries = [["ok", fields.ok ? "true" : "false"], ["mode", fields.mode]]
  for (const [key, value] of Object.entries(fields)) {
    if (key === "ok" || key === "mode") continue
    entries.push([key, String(value)])
  }
  return `RESULT|${entries.map(([k, v]) => `${k}=${v}`).join("|")}`
}
