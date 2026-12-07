import { encField } from "./crypto.ts"

export interface Token {
  access_token: string
  token_type?: string
  expires_in?: number
  login_time?: number
  token_source?: string
}

export interface AuthFS {
  readFile(path: string): string | null
  writeFile(path: string, text: string): void
  mkdir(path: string): void
}

export interface AuthDeps {
  fetchImpl: typeof fetch
  fs: AuthFS
  env: Record<string, string | undefined>
  now: () => number
}

export interface Auth {
  appLogin(username: string, password: string, company?: string): Promise<Token>
  loadToken(user?: string): Token | null
  saveToken(user: string, token: Token): void
  resolveUser(arg?: string): string | null
  addAccount(username: string, password: string): string
}

export function loadToken(fs: AuthFS, user = "default"): Token | null {
  const text = fs.readFile(`tokens/mooc_token${user === "default" ? "" : `.${user}`}.json`)
  if (!text) return null
  try { return JSON.parse(text) as Token } catch { return null }
}

export function saveToken(fs: AuthFS, user: string, token: Token): void {
  fs.mkdir("tokens")
  fs.writeFile(`tokens/mooc_token${user === "default" ? "" : `.${user}`}.json`, JSON.stringify(token))
}

export function appLoginRequest(fetchImpl: typeof fetch, username: string, password: string, company = "全行业"): Promise<Response> {
  const body = new URLSearchParams({
    username: encField(username), pword: encField(password), company_name: encField(company),
    login_method: encField("login-by-user"), client_id: encField(999), displayDynamic: encField(true),
    terminal: encField("Google Inc."), system: encField("Linux armv8l"), captcha: "",
  }).toString()
  return fetchImpl("https://mooc.ctt.cn/oauth/api/v1/app-login", {
    method: "POST", body,
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
      "Accept": "application/json;charset=UTF-8",
      "X-Requested-With": "XMLHttpRequest",
      "Origin": "https://mooc.ctt.cn",
      "Referer": "https://mooc.ctt.cn/oauth/",
    },
  })
}

export function createAuth(deps: AuthDeps): Auth {
  return {
    async appLogin(username, password, company) {
      const res = await appLoginRequest(deps.fetchImpl, username, password, company)
      const data = await res.json() as Record<string, unknown>
      if (!data.access_token) throw new Error(String(data.message ?? data.errorCode ?? "app-login failed"))
      const token: Token = {
        access_token: String(data.access_token),
        token_type: typeof data.token_type === "string" ? data.token_type : "Bearer",
        expires_in: Number(data.expires_in ?? 2592000),
        login_time: deps.now(),
      }
      saveToken(deps.fs, username, token)
      return token
    },
    loadToken(user) { return loadToken(deps.fs, user) },
    saveToken(user, token) { saveToken(deps.fs, user, token) },
    resolveUser(arg) {
      if (!arg) return deps.env.MOOC_USER ?? null
      if (arg === deps.env.MOOC_USER || arg === deps.env.MOOC_LOGIN) return arg
      return null
    },
    addAccount(username, password) {
      const text = `.env\nMOOC_LOGIN=${username}\nMOOC_PASS=${password}\n`
      deps.fs.writeFile(".env", text)
      return ".env"
    },
  }
}

export const appLogin = appLoginRequest

export function resolveUser(fs: AuthFS, env: Record<string, string | undefined>, arg?: string): string | null {
  if (!arg) return env.MOOC_USER ?? env.MOOC_LOGIN ?? null
  if (arg === env.MOOC_USER || arg === env.MOOC_LOGIN) return arg
  return null
}

export function addAccount(fs: AuthFS, username: string, password: string): string {
  fs.writeFile(".env", `MOOC_LOGIN=${username}\nMOOC_PASS=${password}\n`)
  return ".env"
}
