import type { Camera } from "../models/Camera";
import { CameraCard } from "./CameraCard";

export type CameraLayout = 1 | 4 | 9;

export class CameraGrid {

    public constructor(
        private readonly container: HTMLElement
    ) {}

    public render(
        cameras: Camera[],
        layout: CameraLayout
    ): void {

        this.configureLayout(layout);

        const cards: HTMLElement[] = [];

        for (let index = 0; index < layout; index++) {

            const cameraCard = new CameraCard(
                cameras[index],
                index
            );

            cards.push(cameraCard.render());

        }

        this.container.replaceChildren(...cards);

    }

    private configureLayout(layout: CameraLayout): void {

        const columns = Math.sqrt(layout);

        this.container.style.gridTemplateColumns =
            `repeat(${columns}, minmax(0, 1fr))`;

    }

}
