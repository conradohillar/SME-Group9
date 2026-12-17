package features.bug_report.view;

import features.bug_report.controller.BugReportController;

import javax.swing.*;
import java.awt.*;
import java.io.UncheckedIOException;

// a small helper only the feature uses
public final class BugReportDialog {

    private BugReportDialog() {
    }

    public static void show(Component parent) {
        JTextArea description = new JTextArea(6, 30);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);

        int choice = JOptionPane.showConfirmDialog(parent, new JScrollPane(description),
                "Report a bug", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            BugReportController.getInstance().submit(description.getText());
            JOptionPane.showMessageDialog(parent, "Thanks, your report was sent.");
        } catch (IllegalArgumentException | UncheckedIOException e) {
            JOptionPane.showMessageDialog(parent, e.getMessage());
        }
    }
}