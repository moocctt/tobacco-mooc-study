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

test("并发 401 只重登一次（平台单会话，避免互相顶号）", async () => {
  const { apiFetch } = await import("../src/backend/http.ts")
  let refreshed = 0
  let token = "tok1"
  const deps = {
    fetchImpl: (async (_u: string, init: RequestInit) => {
      const auth = new Headers(init.headers).get("Authorization")
      return auth === "Bearer__tok2" ? new Response("{}", { status: 200 }) : new Response("{}", { status: 401 })
    }) as typeof fetch,
    token: () => token,
    refresh: async () => {
      refreshed += 1
      await new Promise((r) => setTimeout(r, 5))
      token = "tok2"
      return token
    },
  }
  const results = await Promise.all([apiFetch(deps, "/a"), apiFetch(deps, "/b"), apiFetch(deps, "/c")])
  assert.deepEqual(results.map((r) => r.status), [200, 200, 200])
  assert.equal(refreshed, 1, "三个并发 401 必须共用一次刷新")
})

test("单飞刷新失败后清空 refreshing，下一次请求可重试", async () => {
  let token = "tok1"
  let attempt = 0
  const deps = {
    fetchImpl: (async (_u: string, init: RequestInit) => {
      const auth = new Headers(init.headers).get("Authorization")
      return new Response("{}", { status: auth === "Bearer__tok2" ? 200 : 401 })
    }) as unknown as typeof fetch,
    token: () => token,
    refresh: async () => {
      attempt += 1
      if (attempt === 1) throw new Error("重登失败")
      token = "tok2"
      return token
    },
  }
  await assert.rejects(() => apiFetch(deps as never, "/a"), /重登失败/)
  // refreshing 必须被清空，否则后续请求会永远等一个已失败的 Promise
  const res = await apiFetch(deps as never, "/a")
  assert.equal(res.status, 200)
  assert.equal(attempt, 2)
})
