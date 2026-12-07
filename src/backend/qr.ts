export function qrAscii(png: Uint8Array, maxWidth: number, invert = false): string {
  const text = new TextDecoder().decode(png)
  const width = Math.max(1, maxWidth)
  return text.split("\n").slice(0, 40).map((line) => {
    const cells = Array.from(line).map((ch) => {
      const dark = ch === "#" || ch === "█" || ch === "1"
      return invert ? (dark ? " " : "█") : (dark ? "█" : " ")
    }).slice(0, width).join("")
    return cells
  }).join("\n")
}

export function qrFits(need: number, width: number, height: number): boolean {
  return need <= width - 2 && height >= 12
}
