import { defineConfig } from 'vite';

export default defineConfig({
  server: {
    host: '0.0.0.0',
    port: 33176,
    proxy: {
      '/api': {
        target: 'http://localhost:9913',
        changeOrigin: true,
      },
    },
  },
});
