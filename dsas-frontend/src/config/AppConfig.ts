export const AppConfig = {

    application: {
        name: "DSAS",
        version: "1.0.0"
    },

    api: {
        baseUrl: "http://localhost:8080",
        timeout: 10000,

        endpoints: {
            cameras: "/dsas/cameras/all"
        }
    },

    media: {
        protocol: "http"
    },

    dashboard: {
        defaultLayout: 4,
        clockInterval: 1000
    }

} as const;