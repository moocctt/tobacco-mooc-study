import test from "node:test"
import assert from "node:assert/strict"
import { resolveUser, addAccount } from "../src/backend/auth.ts"

function fs() {
  const files: Record<string, string> = {}
  return { files, readFile: (p: string) => files[p] ?? null, writeFile: (p: string, s: string) => { files[p] = s }, mkdir: () => {} }
}

test("resolveUser handles env and explicit names", () => {
  assert.equal(resolveUser(fs(), { MOOC_USER: "admin" }, undefined), "admin")
  assert.equal(resolveUser(fs(), { MOOC_USER: "admin" }, "admin"), "admin")
  assert.equal(resolveUser(fs(), { MOOC_LOGIN: "other" }, "other"), "other")
  assert.equal(resolveUser(fs(), {}, "unknown"), null)
})

test("addAccount appends to env file", () => {
  const files = fs()
  assert.equal(addAccount(files, "u", "p"), ".env")
  assert.match(files.files[".env"], /MOOC_LOGIN=u/)
  assert.match(files.files[".env"], /MOOC_PASS=p/)
})
