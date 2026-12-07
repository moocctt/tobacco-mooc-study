import test from "node:test"
import assert from "node:assert/strict"
import { apiFetch, bearerHeader } from "../src/backend/http.ts"

test("bearer header and request headers", async () => {
  assert.equal(bearerHeader("tok"), "Bearer__tok")
  let captured: RequestInit = {}
  const res = await apiFetch({
    fetchImpl: async (_u, init) => { captured = init; return new Response("{}", { status: 200 }) },
    token: () => "tok",
  }, "/x")
  assert.equal(res.status, 200)
  assert.equal(new Headers(captured.headers).get("Authorization"), "Bearer__tok")
})

test("401 retries once with refreshed token", async () => {
  const seen: string[] = []
  let refreshed = 0
  const res = await apiFetch({
    fetchImpl: async (_u, init) => {
      seen.push(String(new Headers(init.headers).get("Authorization")))
      return new Response("{}", { status: seen.length === 1 ? 401 : 200 })
    },
    token: () => (refreshed ? "tok2" : "tok"),
    refresh: async () => { refreshed += 1; return "tok2" },
  }, "/x")
  assert.equal(res.status, 200)
  assert.deepEqual(seen, ["Bearer__tok", "Bearer__tok2"])
})

test("401 without refresh returns directly", async () => {
  const res = await apiFetch({
    fetchImpl: async () => new Response("{}", { status: 401 }),
    token: () => "tok",
  }, "/x")
  assert.equal(res.status, 401)
})
