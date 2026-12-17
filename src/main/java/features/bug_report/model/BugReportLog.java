package features.bug_report.model;

import model.navigation.Location;
import model.navigation.NavigationState;
import model.user.Student;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

public final class BugReportLog {
    private static final Path FILE = Path.of("bug_reports.txt");
    private static boolean clearedThisRun = false;

    private BugReportLog() {
    }

    public static BugReport append(String description, Student reporter, List<String> logs) {
        BugReport report = new BugReport(
                reporter.getUsername(),
                !reporter.isFreeTier(),
                NavigationState.getInstance().getCurrent(),
                description,
                logs,
                LocalDateTime.now()
        );

        try {
            if (!clearedThisRun) {
                Files.deleteIfExists(FILE);
                clearedThisRun = true;
            }
            Files.writeString(FILE, report.toText(), CREATE, APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save the bug report.", e);
        }

        return report;
    }

    private record BugReport(String reporter, boolean premium, Location location, String description,
                            List<String> logs, LocalDateTime createdAt) {
        public BugReport {
            Objects.requireNonNull(reporter);
            Objects.requireNonNull(location);
            Objects.requireNonNull(createdAt);
            if (description == null || description.isBlank()) {
                throw new IllegalArgumentException("Please describe the bug.");
            }
            logs = List.copyOf(logs);
        }

        public String toText() {
            StringBuilder text = new StringBuilder();
            text.append("=== Bug report, ").append(createdAt).append(" ===\n");
            text.append("Reporter: ").append(reporter).append(premium ? " (premium)" : " (free tier)").append("\n");
            appendLine(text, "Page", location.page());
            appendLine(text, "Course", location.course());
            appendLine(text, "Unit", location.unit());
            appendLine(text, "Section", location.section());
            text.append("Description:\n").append(description.strip()).append("\n");
            text.append("Log snapshot:\n");
            if (logs.isEmpty()) {
                text.append("  (empty)\n");
            }
            for (String line : logs) {
                text.append("  ").append(line).append("\n");
            }
            return text.append("\n").toString();
        }

        private static void appendLine(StringBuilder text, String label, String value) {
            if (value != null) {
                text.append(label).append(": ").append(value).append("\n");
            }
        }
    }
}
