export interface Camera {

    cameraId: number;

    cameraCode: string;

    name: string;

    hostname: string;

    streamPath: string;

    webrtcPort: number;

    rtspPort: number;

    hlsPort: number;

    apiPort: number;

    location: string | null;

    description: string | null;

    hardwareType: string | null;

    orientation: number;

    enabled: boolean;

    createdAt: string;

    createdBy: string;

    updatedAt: string;

    updatedBy: string;

}