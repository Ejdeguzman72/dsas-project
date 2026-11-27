import "./styles/global.css";
import "./styles/dashboard.css";

import { DashboardPage } from "./pages/DashboardPage";

const dashboard = new DashboardPage();

dashboard.initialize();

console.info("DSAS initialized successfully.");
