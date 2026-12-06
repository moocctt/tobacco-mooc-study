import { defineConfig } from 'vitest/config';

export default defineConfig({
  test: {
    environment: 'node',
    include: ['tests/unit/**/*.test.{ts,mjs}'],
    coverage: {
      provider: 'v8',
      include: ['extension/**/*.js', 'scripts/**/*.mjs'],
      // 无法在 node 单测触达的产物靠 e2e, 不拉低/粉饰覆盖率数字（审计 P2-10）
      exclude: ['tests/**', 'node_modules/**', 'extension/lib/vendor/**',
        'extension/content/**', 'extension/background.js'],
      thresholds: { 'extension/lib/**': { lines: 80 }, 'scripts/lib/**': { lines: 95 } },
    },
  },
});
