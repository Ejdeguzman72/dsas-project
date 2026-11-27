export const AppConfig = {

    applicationName: "DSAS",
    applicationVersion: "0.1.0",

    api: {
        baseUrl: "http://localhost:8080"
    },

    media: {
        protocol: "http",
        webrtcPort: 8889,
        hlsPort: 8888,
        rtspPort: 8554
    }

} as const;