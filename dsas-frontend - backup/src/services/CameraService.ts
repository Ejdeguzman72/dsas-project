import type { Camera } from "../models/Camera";
import { AppConfig } from "../config/AppConfig";

export class CameraService {

    public getAllCameras(): Camera[] {

        return [
            this.createCamera(
                "CAM-001",
                "Camera 01",
                "camera01.local",
                "Unassigned",
                "cam01"
            ),
            this.createCamera(
                "CAM-002",
                "Camera 02",
                "camera02.local",
                "Unassigned",
                "cam02"
            ),
            this.createCamera(
                "CAM-003",
                "Camera 03",
                "camera03.local",
                "Unassigned",
                "cam03"
            )
        ];

    }

    private createCamera(
        id: string,
        name: string,
        hostname: string,
        location: string,
        streamPath: string
    ): Camera {

        return {
            id,
            name,
            hostname,
            location,
            streamPath,
            streamUrl: this.buildStreamUrl(
                hostname,
                streamPath
            ),
            enabled: true
        };

    }

    private buildStreamUrl(
        hostname: string,
        streamPath: string
    ): string {

        const {
            protocol,
            webrtcPort
        } = AppConfig.media;

        return `${protocol}://${hostname}:${webrtcPort}/${streamPath}`;

    }

}