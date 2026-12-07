import test from "node:test"
import assert from "node:assert/strict"
import { appLogin, loadToken, saveToken, createAuth } from "../src/backend/auth.ts"

test("appLogin posts encrypted fields", async () => {
  const calls: any[] = []
  const auth = createAuth({
    fetchImpl: async (_url, init) => {
      calls.push(init)
      return new Response(JSON.stringify({ access_token: "tok", expires_in: 2592000, token_type: "Bearer" }), { status: 200 })
    },
    fs: fakeFs({}),
    env: {},
    now: () => 1000,
  })
  const token = await auth.appLogin("u", "p")
  const body = new URLSearchParams(calls[0].body)
  assert.equal(token.access_token, "tok")
  assert.notEqual(body.get("username"), "u")
  assert.equal(body.get("captcha"), "")
  assert.equal(new Headers(calls[0].headers).get("X-Requested-With"), "XMLHttpRequest")
})

test("appLogin throws on platform error", async () => {
  const auth = createAuth({
    fetchImpl: async () => new Response(JSON.stringify({ errorCode: 90908, message: "wrong" }), { status: 422 }),
    fs: fakeFs({}), env: {}, now: () => 1000,
  })
  await assert.rejects(() => auth.appLogin("u", "bad"), /wrong|90908/)
})

test("token save and load roundtrip under injected fs", () => {
  const files = fakeFs({})
  const auth = createAuth({ fetchImpl: async () => { throw new Error("unused") }, fs: files, env: {}, now: () => 5000 })
  auth.saveToken("admin", { access_token: "tok", token_type: "Bearer", expires_in: 2592000, login_time: 5000 })
  const loaded = auth.loadToken("admin")
  assert.equal(loaded?.access_token, "tok")
  assert.equal(auth.loadToken("missing"), null)
})

function fakeFs(initial: Record<string, string>) {
  const files = { ...initial }
  return {
    readFile: (path: string) => files[path] ?? null,
    writeFile: (path: string, text: string) => { files[path] = text },
    mkdir: (_path: string) => {},
  }
}
