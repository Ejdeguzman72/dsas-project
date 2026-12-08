import { AppConfig } from "../config/AppConfig";

import type { Camera } from "../models/Camera";

import { CameraService } from "../services/CameraService";

import {
    CameraGrid,
    type CameraLayout
} from "../components/CameraGrid";

export class DashboardPage {

    private readonly cameraService =
        new CameraService();

    private cameras: Camera[] = [];

    private layout: CameraLayout =
        AppConfig.dashboard.defaultLayout;

    private cameraGrid!: CameraGrid;

    public async initialize(): Promise<void> {

        const container =
            document.querySelector<HTMLElement>(
                "#camera-grid"
            );

        if (!container) {

            throw new Error("Camera grid not found.");

        }

        this.cameraGrid = new CameraGrid(
            container,
            this.cameraService
        );

        this.initializeLayoutControls();
        this.initializeClock();
        this.initializeFullscreen();

        await this.loadCameras();

    }

    private async loadCameras(): Promise<void> {

        this.showLoading();

        try {

            this.cameras =
                await this.cameraService.getAllCameras();

            this.cameraGrid.render(
                this.cameras,
                this.layout
            );

            this.updateStatistics();

            console.info(
                `Successfully retrieved ${this.cameras.length} cameras.`
            );

        } catch (error) {

            console.error(
                "Failed to retrieve cameras.",
                error
            );

            this.showError();

            throw error;

        }

    }

    private updateStatistics(): void {

        const cameraCount =
            document.querySelector<HTMLElement>(
                "#camera-count"
            );

        if (cameraCount) {

            const enabledCount = this.cameras.filter(
                camera => camera.enabled
            ).length;

            cameraCount.textContent =
                String(enabledCount).padStart(2, "0");

        }

    }

    private initializeLayoutControls(): void {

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

                buttons.forEach(item => {

                    item.classList.remove("active");

                });

                button.classList.add("active");

                this.cameraGrid.render(
                    this.cameras,
                    this.layout
                );

            });

        });

    }

    private initializeClock(): void {

        const clock =
            document.querySelector<HTMLElement>(
                "#system-clock"
            );

        const updateClock = (): void => {

            if (clock) {

                clock.textContent =
                    new Date().toLocaleString();

            }

        };

        updateClock();

        window.setInterval(
            updateClock,
            AppConfig.dashboard.clockInterval
        );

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

        document.addEventListener(
            "fullscreenchange",
            () => {

                if (button) {

                    button.textContent =
                        document.fullscreenElement
                            ? "Exit Fullscreen"
                            : "Fullscreen";

                }

            }
        );

    }

    private setLayoutControlsDisabled(
        disabled: boolean
    ): void {

        const buttons =
            document.querySelectorAll<HTMLButtonElement>(
                "[data-layout]"
            );

        buttons.forEach(button => {

            button.disabled = disabled;

        });

    }

    private showLoading(): void {

        const container =
            document.querySelector<HTMLElement>(
                "#camera-grid"
            );

        if (!container) {

            return;

        }

        this.setLayoutControlsDisabled(true);

        const loading = document.createElement("div");

        loading.className = "dashboard-state";

        const spinner = document.createElement("div");

        spinner.className = "loading-spinner";

        const message = document.createElement("p");

        message.textContent = "Retrieving cameras...";

        loading.append(spinner, message);

        container.replaceChildren(loading);

    }

    private showError(): void {

        const container =
            document.querySelector<HTMLElement>(
                "#camera-grid"
            );

        if (!container) {

            return;

        }

        this.setLayoutControlsDisabled(true);

        const errorState = document.createElement("div");

        errorState.className =
            "dashboard-state dashboard-error";

        const title = document.createElement("h3");

        title.textContent =
            "Unable to connect to DSAS backend";

        const message = document.createElement("p");

        message.textContent =
            "Make sure the Spring Boot server is running.";

        const retryButton =
            document.createElement("button");

        retryButton.className = "retry-button";

        retryButton.textContent = "Retry Connection";

        retryButton.addEventListener("click", () => {

            void this.loadCameras().catch(error => {

                console.error(
                    "Retry failed.",
                    error
                );

            });

        });

        errorState.append(
            title,
            message,
            retryButton
        );

        container.replaceChildren(errorState);

    }

}