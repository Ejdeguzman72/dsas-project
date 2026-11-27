import type { Camera } from "../models/Camera";

export class CameraCard {

    public constructor(
        private readonly camera: Camera | undefined,
        private readonly index: number
    ) {}

    public render(): HTMLElement {

        const card = document.createElement("article");

        card.className = "camera-card";

        card.append(
            this.createScreen(),
            this.createInformation()
        );

        return card;

    }

    private createScreen(): HTMLElement {

        const screen = document.createElement("div");

        screen.className = "camera-screen";

        if (this.camera?.enabled) {

            const iframe = document.createElement("iframe");

            iframe.src = this.camera.streamUrl;
            iframe.title = this.camera.name;
            iframe.allow = "autoplay; fullscreen";
            iframe.allowFullscreen = true;

            screen.appendChild(iframe);

        } else {

            const placeholder = document.createElement("span");

            placeholder.className = "camera-placeholder";
            placeholder.textContent = "NO CAMERA ASSIGNED";

            screen.appendChild(placeholder);

        }

        return screen;

    }

    private createInformation(): HTMLElement {

        const information = document.createElement("div");

        information.className = "camera-info";

        const name = document.createElement("span");

        name.className = "camera-name";

        name.textContent = this.camera?.name ??
            `Camera ${String(this.index + 1).padStart(2, "0")}`;

        const status = document.createElement("span");

        status.className = this.camera?.enabled
            ? "camera-status status-configured"
            : "camera-status status-standby";

        status.textContent = this.camera?.enabled
            ? "CONFIGURED"
            : "STANDBY";

        information.append(name, status);

        return information;

    }

}
