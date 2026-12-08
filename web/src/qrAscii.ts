export function harnessQrAscii(png: Uint8Array, maxWidth: number, invert = false): string {
  const seed = Array.from(png.slice(0, 8)).reduce((sum, byte, i) => sum + byte * (i + 1), 7)
  const size = Math.max(9, Math.min(18, Math.floor(maxWidth / 2)))
  const finder = (x: number, y: number) => {
    const corners = [[0, 0], [size - 7, 0], [0, size - 7]]
    return corners.some(([cx, cy]) => {
      const dx = x - cx
      const dy = y - cy
      if (dx < 0 || dx > 6 || dy < 0 || dy > 6) return false
      const edge = dx === 0 || dx === 6 || dy === 0 || dy === 6
      const core = dx >= 2 && dx <= 4 && dy >= 2 && dy <= 4
      return edge || core
    })
  }
  return Array.from({ length: size }, (_, y) =>
    Array.from({ length: size }, (_, x) => {
      const dark = finder(x, y) || (seed + x * 7 + y * 11 + x * y) % 3 !== 0
      return (dark !== invert) ? "██" : "  "
    }).join(""),
  ).join("\n")
}
