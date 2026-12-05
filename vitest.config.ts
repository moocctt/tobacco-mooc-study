import { defineConfig } from 'vitest/config';

export default defineConfig({
  test: {
    environment: 'node',
    include: ['tests/unit/**/*.test.ts'],
    coverage: {
      provider: 'v8',
      include: ['extension/**/*.js', 'scripts/**/*.mjs'],
      exclude: ['tests/**', 'node_modules/**'],
    },
  },
});
