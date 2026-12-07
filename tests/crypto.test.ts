import test from "node:test"
import assert from "node:assert/strict"
import { encField, decryptField } from "../src/backend/crypto.ts"

test("encField follows AES-128-ECB PKCS7 and empty passthrough", () => {
  assert.equal(encField("1"), "N8XxZPBkHR4UcAuMtuMC4TYtI++jgeRxPoF3Ufaghug=")
  assert.equal(encField(""), "")
  assert.equal(encField(null), "")
  assert.equal(encField(true), encField("true"))
})

test("decryptField roundtrips", () => {
  assert.equal(decryptField(encField("abc")), "abc")
})
