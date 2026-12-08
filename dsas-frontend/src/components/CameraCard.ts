import type { Camera } from "../models/Camera";
import { CameraService } from "../services/CameraService";

export class CameraCard {

    constructor(
        private readonly camera: Camera,
        private readonly cameraService: CameraService
    ) {}

    public render(): HTMLElement {

        const card = document.createElement("article");

        card.className = "camera-card";

        card.dataset.cameraId =
            String(this.camera.cameraId);

        card.append(
            this.createHeader(),
            this.createScreen(),
            this.createFooter()
        );

        return card;

    }

    private createHeader(): HTMLElement {

        const header = document.createElement("div");

        header.className = "camera-header";

        const information = document.createElement("div");

        information.className = "camera-information";

        const name = document.createElement("h3");

        name.className = "camera-name";
        name.textContent = this.camera.name;

        const code = document.createElement("span");

        code.className = "camera-code";
        code.textContent = this.camera.cameraCode;

        information.append(name, code);

        const status = document.createElement("span");

        status.className = this.camera.enabled
            ? "camera-status enabled"
            : "camera-status disabled";

        status.textContent = this.camera.enabled
            ? "ENABLED"
            : "DISABLED";

        header.append(information, status);

        return header;

    }

    private createScreen(): HTMLElement {

        const screen = document.createElement("div");

        screen.className = "camera-screen";

        if (!this.camera.enabled) {

            const placeholder =
                document.createElement("div");

            placeholder.className = "camera-placeholder";

            placeholder.textContent = "Camera disabled";

            screen.appendChild(placeholder);

            return screen;

        }

        const orientation = this.getOrientation();

        if (orientation === 90 || orientation === 270) {

            screen.classList.add("portrait");

        }

        const iframe = document.createElement("iframe");

        iframe.className =
            `camera-stream rotate-${orientation}`;

        iframe.src =
            this.cameraService.getWebRtcUrl(this.camera);

        iframe.title = this.camera.name;

        iframe.allow = "autoplay; fullscreen";

        iframe.allowFullscreen = true;

        iframe.loading = "eager";

        screen.appendChild(iframe);

        return screen;

    }

    private createFooter(): HTMLElement {

        const footer = document.createElement("div");

        footer.className = "camera-footer";

        const location = document.createElement("span");

        location.className = "camera-location";

        location.textContent =
            this.camera.location || "Unassigned";

        const hostname = document.createElement("span");

        hostname.className = "camera-hostname";

        hostname.textContent = this.camera.hostname;

        footer.append(location, hostname);

        return footer;

    }

    private getOrientation(): number {

        const supportedOrientations = [0, 90, 180, 270];

        return supportedOrientations.includes(
            this.camera.orientation
        )
            ? this.camera.orientation
            : 0;

    }

}