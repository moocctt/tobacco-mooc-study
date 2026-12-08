import { test, expect, type Page } from "@playwright/test"

async function screen(page: Page): Promise<string> {
  return page.evaluate(() => (window as any).__TUI__.screen().join("\n"))
}

test("Pixel 7 uses xterm.js and touch keys drive the TUI", async ({ page }, testInfo) => {
  test.skip(testInfo.project.name !== "pixel-7")
  await page.goto("/")
  await expect(page.getByTestId("renderer-label")).toHaveText("xterm.js")
  await expect(page.locator(".xterm-screen")).toBeVisible()
  await expect(page.getByRole("button", { name: "按键 m" })).toBeVisible()

  await page.getByRole("button", { name: "按键 m" }).tap()
  await expect.poll(() => screen(page)).toContain("菜单")

  await page.getByRole("button", { name: "按键 1" }).tap()
  await expect.poll(() => screen(page)).toContain("DRY-RUN")
})

test("soft keyboard viewport adaptation keeps the screen usable", async ({ page }) => {
  await page.addInitScript(() => {
    const vv = new EventTarget() as EventTarget & { height: number; width: number; offsetTop: number; offsetLeft: number }
    vv.height = 844
    vv.width = 390
    vv.offsetTop = 0
    vv.offsetLeft = 0
    Object.defineProperty(window, "visualViewport", { value: vv, configurable: true })
    ;(window as any).__vv = vv
  })
  await page.goto("/")
  await page.evaluate(() => {
    const vv = (window as any).__vv
    vv.height = 520
    vv.dispatchEvent(new Event("resize"))
  })
  await expect.poll(() => page.evaluate(() =>
    Number.parseFloat(getComputedStyle(document.documentElement).getPropertyValue("--app-height")),
  )).toBeLessThanOrEqual(520)
  await expect(page.locator(".keybar")).toBeVisible()
  expect((await page.locator(".keybar button").first().boundingBox())?.height ?? 0).toBeGreaterThanOrEqual(44)
})

test("iPhone falls back to DOM rendering", async ({ page }, testInfo) => {
  test.skip(testInfo.project.name !== "iphone-13")
  await page.goto("/")
  await expect(page.getByTestId("renderer-label")).toHaveText("DOM")
  await expect(page.getByTestId("dom-screen")).toBeVisible()
  await expect(page.locator(".xterm-screen")).toHaveCount(0)

  await page.getByRole("button", { name: "按键 m" }).tap()
  await expect(page.getByTestId("dom-screen")).toContainText("菜单")

  await page.getByRole("button", { name: "按键 1" }).tap()
  await expect(page.getByTestId("dom-screen")).toContainText("DRY-RUN")
})
