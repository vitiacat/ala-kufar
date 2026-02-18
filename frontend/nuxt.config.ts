export default defineNuxtConfig({
    modules: ["@nuxt/eslint", "@nuxt/ui"],
    ssr: false,
    devtools: {
        enabled: false,
    },
    nitro: {
        devProxy: {
            "/api": {
                target: "http://localhost:8080",
                changeOrigin: true,
                prependPath: true,
            },
        },
    },
    css: ["~/assets/css/main.css"],
    compatibilityDate: "2025-01-15",

    eslint: {
        config: {
            stylistic: {
                commaDangle: "never",
                braceStyle: "1tbs",
            },
        },
    },
});
