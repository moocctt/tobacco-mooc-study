import type { StyleInput } from "tui"

export type StyleKey = "normal" | "title" | "muted" | "selected" | "warn" | "error" | "accent"

export const STYLES: Record<StyleKey, StyleInput> = {
  normal: {},
  title: { fg: "#7aa2ff", bold: true },
  muted: { fg: "#8a8a8a" },
  selected: { fg: "#5fd787", bold: true },
  warn: { fg: "#ffcf70" },
  error: { fg: "#ff6166", bold: true },
  accent: { fg: "#ffffff", bg: "#1f6feb", bold: true },
}

export const STYLE_ANSI: Record<StyleKey, string> = {
  normal: "\x1b[0m",
  title: "\x1b[1;38;2;122;162;255m",
  muted: "\x1b[38;2;138;138;138m",
  selected: "\x1b[1;38;2;95;215;135m",
  warn: "\x1b[38;2;255;207;112m",
  error: "\x1b[1;38;2;255;97;102m",
  accent: "\x1b[1;38;2;255;255;255;48;2;31;111;235m",
}
