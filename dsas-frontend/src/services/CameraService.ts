import axios from "axios";
import type { AxiosInstance } from "axios";

import { AppConfig } from "../config/AppConfig";
import type { Camera } from "../models/Camera";
import { CameraListResponse } from "../models/CameraListResponse";

export class CameraService {

    private readonly api: AxiosInstance;

    constructor() {

        this.api = axios.create({

            baseURL: AppConfig.api.baseUrl,

            timeout: AppConfig.api.timeout,

            headers: {
                "Accept": "application/json",
                "Content-Type": "application/json"
            }

        });

    }

    public async getAllCameras(): Promise<Camera[]> {

        const response = await this.api.get<CameraListResponse>(
            AppConfig.api.endpoints.cameras
        );

        return response.data.list;

    }

    public getWebRtcUrl(camera: Camera): string {

        return this.buildStreamUrl(
            AppConfig.media.protocol,
            camera.hostname,
            camera.webrtcPort,
            camera.streamPath
        );

    }

    public getRtspUrl(camera: Camera): string {

        return this.buildStreamUrl(
            "rtsp",
            camera.hostname,
            camera.rtspPort,
            camera.streamPath
        );

    }

    public getHlsUrl(camera: Camera): string {

        return this.buildStreamUrl(
            AppConfig.media.protocol,
            camera.hostname,
            camera.hlsPort,
            camera.streamPath
        );

    }

    private buildStreamUrl(
        protocol: string,
        hostname: string,
        port: number,
        streamPath: string
    ): string {

        const normalizedPath =
            streamPath.replace(/^\/+|\/+$/g, "");

        return `${protocol}://${hostname}:${port}/${normalizedPath}`;

    }

}