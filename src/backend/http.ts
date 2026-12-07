import { bearerHeader } from "./parse.ts"

export interface HttpDeps {
  fetchImpl?: typeof fetch
  token: () => string
  refresh?: () => Promise<string>
}

export async function apiFetch(deps: HttpDeps, path: string, init: RequestInit = {}, retried = false): Promise<Response> {
  const fetchImpl = deps.fetchImpl ?? fetch
  const headers = new Headers(init.headers)
  headers.set("Authorization", bearerHeader(deps.token()))
  const response = await fetchImpl(`https://mooc.ctt.cn${path}`, { ...init, headers })
  if (response.status === 401 && !retried && deps.refresh) {
    await deps.refresh()
    return apiFetch(deps, path, init, true)
  }
  return response
}
