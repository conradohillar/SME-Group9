package features.bug_report.controller;

import controller.AppController;
import controller.AuthController;
import features.bug_report.model.BugReportLog;

import java.util.List;

public class BugReportController {
    private static final BugReportController instance = new BugReportController();

    private BugReportController() {
    }

    public static BugReportController getInstance() {
        return instance;
    }

    // In a session where nobody toggled a feature from the CLI, that log is empty,
    // so the report correctly says "(empty)".
    public void submit(String description) {
        BugReportLog.append(
                description,
                AuthController.getInstance().getLoggedStudent(),
                List.copyOf(AppController.getInstance().getLogHistory())
        );
    }
}
