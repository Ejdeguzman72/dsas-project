import { CameraService } from "../services/CameraService";

import {
    CameraGrid,
    type CameraLayout
} from "../components/CameraGrid";

export class DashboardPage {

    private readonly cameraService = new CameraService();

    private readonly cameras =
        this.cameraService.getAllCameras();

    private layout: CameraLayout = 4;

    public initialize(): void {

        const container =
            document.querySelector<HTMLElement>("#camera-grid");

        if (!container) {
            throw new Error("Camera grid not found.");
        }

        const cameraGrid = new CameraGrid(container);

        cameraGrid.render(this.cameras, this.layout);

        this.initializeStatistics();
        this.initializeLayoutControls(cameraGrid);
        this.initializeClock();
        this.initializeFullscreen();

    }

    private initializeStatistics(): void {

        const cameraCount =
            document.querySelector<HTMLElement>("#camera-count");

        if (cameraCount) {

            cameraCount.textContent =
                String(this.cameras.length).padStart(2, "0");

        }

    }

    private initializeLayoutControls(
        cameraGrid: CameraGrid
    ): void {

        const buttons =
            document.querySelectorAll<HTMLButtonElement>(
                "[data-layout]"
            );

        buttons.forEach(button => {

            button.addEventListener("click", () => {

                const selectedLayout =
                    Number(button.dataset.layout);

                if (
                    selectedLayout !== 1 &&
                    selectedLayout !== 4 &&
                    selectedLayout !== 9
                ) {
                    return;
                }

                if (this.layout === selectedLayout) {
                    return;
                }

                this.layout = selectedLayout;

                buttons.forEach(item =>
                    item.classList.remove("active")
                );

                button.classList.add("active");

                cameraGrid.render(
                    this.cameras,
                    this.layout
                );

            });

        });

    }

    private initializeClock(): void {

        const clock =
            document.querySelector<HTMLElement>("#system-clock");

        const updateClock = (): void => {

            if (clock) {

                clock.textContent =
                    new Date().toLocaleString();

            }

        };

        updateClock();

        window.setInterval(updateClock, 1000);

    }

    private initializeFullscreen(): void {

        const button =
            document.querySelector<HTMLButtonElement>(
                "#fullscreen-button"
            );

        const surveillance =
            document.querySelector<HTMLElement>(
                ".surveillance"
            );

        button?.addEventListener("click", async () => {

            try {

                if (document.fullscreenElement) {

                    await document.exitFullscreen();

                } else {

                    await surveillance?.requestFullscreen();

                }

            } catch (error) {

                console.error(
                    "Unable to enter fullscreen.",
                    error
                );

            }

        });

        document.addEventListener("fullscreenchange", () => {

            if (button) {

                button.textContent = document.fullscreenElement
                    ? "Exit Fullscreen"
                    : "Fullscreen";

            }

        });

    }

}
