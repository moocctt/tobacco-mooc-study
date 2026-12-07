import type { AppState, Overlay } from "./state.ts"

export interface MenuItem {
  digit: string
  label: string
  action: string
}

export const MENU_ITEMS: MenuItem[] = [
  { digit: "1", label: "dry-run (d)", action: "dryrun" },
  { digit: "2", label: "切换账号 (u)", action: "user" },
  { digit: "3", label: "排序 (o)", action: "sort" },
  { digit: "4", label: "显隐完成 (x)", action: "toggleDone" },
  { digit: "5", label: "添加账号 (n)", action: "addAccount" },
  { digit: "6", label: "扫码登录 (Q)", action: "qrLogin" },
  { digit: "7", label: "学习记录", action: "logs" },
  { digit: "8", label: "今日额度", action: "today" },
  { digit: "0", label: "关闭", action: "close" },
]

export function menuActionForDigit(digit: string): string | null {
  return MENU_ITEMS.find((item) => item.digit === digit)?.action ?? null
}

export function openMenu(state: AppState): Overlay {
  return { kind: "menu" }
}
