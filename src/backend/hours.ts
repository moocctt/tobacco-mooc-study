import type { HoursSnapshot } from "./types.ts"
import type { HttpDeps } from "./http.ts"
import { apiFetch } from "./http.ts"
import { parseHours } from "./parse.ts"

export async function fetchHours(deps: HttpDeps): Promise<HoursSnapshot> {
  const res = await apiFetch(deps, "/api/v1/system/cadre-education/detail-hour-member")
  return parseHours(await res.json())
}

export function todayKey(now: number): string {
  return new Date(now + 8 * 3600 * 1000).toISOString().slice(0, 10)
}

export function readLedger(fs: { readFile(p: string): string | null }, now: number): Record<string, any> {
  const text = fs.readFile("today_used.json")
  if (!text) return { day: todayKey(now), base: null, last: null, used: 0 }
  try {
    const data = JSON.parse(text)
    return data.day === todayKey(now) ? data : { day: todayKey(now), base: null, last: null, used: 0 }
  } catch {
    return { day: todayKey(now), base: null, last: null, used: 0 }
  }
}

export function writeLedger(fs: { writeFile(p: string, s: string): void }, data: Record<string, any>): void {
  fs.writeFile("today_used.json", JSON.stringify(data))
}

export function recordHours(fs: any, hourSelf: number, now: number): void {
  const data = readLedger(fs, now)
  if (data.base === null || data.base > hourSelf) data.base = hourSelf
  data.last = hourSelf
  data.used = Math.max(0, hourSelf - data.base)
  writeLedger(fs, data)
}

export function todayUsed(fs: any, hourSelf: number | undefined, now: number): number {
  const data = readLedger(fs, now)
  if (hourSelf !== undefined) return Math.max(0, hourSelf - (data.base ?? hourSelf))
  return Number(data.used ?? 0)
}
