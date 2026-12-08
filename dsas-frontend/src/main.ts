import "./styles/global.css";
import "./styles/dashboard.css";

import { DashboardPage } from "./pages/DashboardPage";

async function initialize(): Promise<void> {

    try {

        const dashboard = new DashboardPage();

        await dashboard.initialize();

        console.info(
            "DSAS initialized successfully."
        );

    } catch (error) {

        console.error(
            "DSAS initialization failed:",
            error
        );

    }

}

void initialize();