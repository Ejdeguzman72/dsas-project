import type { Camera } from "../models/Camera";

import { CameraCard } from "./CameraCard";
import { CameraService } from "../services/CameraService";

export type CameraLayout = 1 | 4 | 9;

export class CameraGrid {

    constructor(
        private readonly container: HTMLElement,
        private readonly cameraService: CameraService
    ) {}

    public render(
        cameras: Camera[],
        layout: CameraLayout
    ): void {

        this.clear();

        this.applyLayout(layout);

        const enabledCameras = cameras.filter(
            camera => camera.enabled
        );

        const visibleCameras =
            enabledCameras.slice(0, layout);

        const fragment =
            document.createDocumentFragment();

        visibleCameras.forEach(camera => {

            const cameraCard = new CameraCard(
                camera,
                this.cameraService
            );

            fragment.appendChild(
                cameraCard.render()
            );

        });

        const emptySlots =
            layout - visibleCameras.length;

        for (let index = 0; index < emptySlots; index++) {

            fragment.appendChild(
                this.createEmptySlot()
            );

        }

        this.container.appendChild(fragment);

    }

    private applyLayout(layout: CameraLayout): void {

        this.container.classList.remove(
            "layout-1",
            "layout-4",
            "layout-9"
        );

        this.container.classList.add(
            `layout-${layout}`
        );

        this.container.dataset.layout =
            String(layout);

    }

    private createEmptySlot(): HTMLElement {

        const slot = document.createElement("div");

        slot.className = "camera-card camera-empty";

        const content = document.createElement("div");

        content.className = "camera-empty-content";

        const title = document.createElement("span");

        title.className = "camera-empty-title";

        title.textContent = "No Camera Assigned";

        const description =
            document.createElement("span");

        description.className =
            "camera-empty-description";

        description.textContent =
            "Available camera slot";

        content.append(title, description);

        slot.appendChild(content);

        return slot;

    }

    public clear(): void {

        this.container.replaceChildren();

    }

}