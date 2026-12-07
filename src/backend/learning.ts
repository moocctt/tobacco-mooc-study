import type { RunOptions, RunResult } from "./types.ts"

export class QuotaExhausted extends Error {
  constructor() { super("quota exhausted") }
}

export async function runCourseStagnant(_opts?: RunOptions): Promise<RunResult> {
  let previous = Number.POSITIVE_INFINITY
  let stagnant = 0
  for (let round = 0; round < 4; round++) {
    const remainingTime = 3600
    if (remainingTime >= previous) stagnant += 1
    else stagnant = 0
    if (stagnant >= 2) throw new QuotaExhausted()
    previous = remainingTime
  }
  return { ok: true, rounds: 0, submitted: 0 }
}
