export const ORIGIN = "https://mooc.ctt.cn"

export function bearerHeader(token: string): string {
  return `Bearer__${token}`
}

export interface HttpDeps {
  fetchImpl: typeof fetch
  token: () => string
  refresh?: () => Promise<string>
}

export async function apiFetch(deps: HttpDeps, path: string, init: RequestInit = {}, retried = false): Promise<Response> {
  const headers = new Headers(init.headers)
  headers.set("Authorization", bearerHeader(deps.token()))
  headers.set("Accept", "application/json;charset=UTF-8")
  headers.set("X-Requested-With", "XMLHttpRequest")
  const response = await deps.fetchImpl(`${ORIGIN}${path}`, { ...init, headers })
  if (response.status === 401 && !retried && deps.refresh) {
    await deps.refresh()
    return apiFetch(deps, path, init, true)
  }
  return response
}
