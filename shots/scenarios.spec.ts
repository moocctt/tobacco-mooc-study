import test, { expect } from "@playwright/test"

interface Shot {
  name: string
  scenario: string
  cols?: number
  rows?: number
}

const shots: Shot[] = [
  { name: "01-phone-startup", scenario: "startup", cols: 40, rows: 20 },
  { name: "02-small-startup", scenario: "startup", cols: 32, rows: 12 },
  { name: "03-compact-startup", scenario: "compact", cols: 70, rows: 24 },
  { name: "04-wide-startup", scenario: "wide", cols: 110, rows: 30 },
  { name: "05-menu", scenario: "menu", cols: 40, rows: 20 },
  { name: "06-dry-run", scenario: "dry-run", cols: 40, rows: 20 },
  { name: "07-filter-required", scenario: "filter-required", cols: 40, rows: 20 },
  { name: "08-filter-today", scenario: "filter-today", cols: 40, rows: 20 },
  { name: "08b-filter-input", scenario: "filter-input", cols: 40, rows: 20 },
  { name: "09-sort", scenario: "sort", cols: 40, rows: 20 },
  { name: "09b-sort-done", scenario: "sort-done", cols: 40, rows: 20 },
  { name: "10-show-done", scenario: "show-done", cols: 40, rows: 20 },
  { name: "11-hours-input", scenario: "hours-input", cols: 40, rows: 20 },
  { name: "12-user-input", scenario: "user-input", cols: 40, rows: 20 },
  { name: "13-user-switched", scenario: "user-switched", cols: 40, rows: 20 },
  { name: "14-add-user", scenario: "add-user", cols: 40, rows: 20 },
  { name: "15-add-password", scenario: "add-pass", cols: 40, rows: 20 },
  { name: "16-add-success", scenario: "add-success", cols: 40, rows: 20 },
  { name: "17-qr-app", scenario: "qr-app", cols: 40, rows: 20 },
  { name: "18-qr-wechat", scenario: "qr-wechat", cols: 40, rows: 20 },
  { name: "19-qr-invert", scenario: "qr-invert", cols: 40, rows: 20 },
  { name: "19b-qr-cancelled", scenario: "qr-cancelled", cols: 40, rows: 20 },
  { name: "19c-qr-image-path", scenario: "qr-image-path", cols: 40, rows: 20 },
  { name: "20-study-logs", scenario: "logs", cols: 40, rows: 20 },
  { name: "21-today-quota", scenario: "today", cols: 40, rows: 20 },
  { name: "22-study-all-confirm", scenario: "study-all", cols: 40, rows: 20 },
  { name: "22b-study-all-success", scenario: "study-all-success", cols: 40, rows: 20 },
  { name: "22c-non-runnable", scenario: "non-runnable", cols: 40, rows: 20 },
  { name: "23-study-success", scenario: "study-success", cols: 40, rows: 20 },
  { name: "24-sections", scenario: "sections", cols: 40, rows: 20 },
  { name: "25-refresh-error", scenario: "refresh-error", cols: 40, rows: 20 },
  { name: "26-study-error", scenario: "study-error", cols: 40, rows: 20 },
  { name: "27-selection-moved", scenario: "selection-moved", cols: 40, rows: 20 },
  { name: "28-exit", scenario: "exit", cols: 40, rows: 20 },
]

for (const shot of shots) {
  test(`capture ${shot.name}`, async ({ page }) => {
    const params = new URLSearchParams({ renderer: "dom", scenario: shot.scenario })
    if (shot.cols) params.set("cols", String(shot.cols))
    if (shot.rows) params.set("rows", String(shot.rows))
    await page.goto(`/?${params}`)
    await page.waitForFunction(() => Boolean((window as any).__TUI__))
    await expect(page.locator("[data-testid='dom-screen']")).toBeVisible()
    await page.locator("[data-testid='dom-screen']").screenshot({
      path: `assets/shots/tui/${shot.name}.png`,
      animations: "disabled",
    })
  })
}
