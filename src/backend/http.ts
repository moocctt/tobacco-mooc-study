export const ORIGIN = "https://mooc.ctt.cn"

export function bearerHeader(token: string): string {
  return `Bearer__${token}`
}

export interface HttpDeps {
  fetchImpl: typeof fetch
  token: () => string
  refresh?: () => Promise<string>
}

const AUTH_CODES = new Set([90901, 90902])

async function authCodeInBody(response: Response): Promise<boolean> {
  try {
    const body = await response.clone().json() as Record<string, unknown>
    return AUTH_CODES.has(Number(body?.errorCode))
  } catch {
    return false
  }
}

export async function apiFetch(deps: HttpDeps, path: string, init: RequestInit = {}, retried = false): Promise<Response> {
  const headers = new Headers(init.headers)
  headers.set("Authorization", bearerHeader(deps.token()))
  headers.set("Accept", "application/json;charset=UTF-8")
  headers.set("X-Requested-With", "XMLHttpRequest")
  const response = await deps.fetchImpl(`${ORIGIN}${path}`, { ...init, headers })
  const authError = response.status === 401 || await authCodeInBody(response)
  if (authError && !retried && deps.refresh) {
    await deps.refresh()
    return apiFetch(deps, path, init, true)
  }
  return response
}
