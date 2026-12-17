package features.bug_report;

import features.bug_report.view.BugReportDialog;
import framework.FeatureUIContribution;
import framework.UISlot;
import model.feature.FeatureType;
import view.components.CenteredActionButton;

import javax.swing.*;

public class BugReportContribution implements FeatureUIContribution {

    @Override
    public FeatureType getFeatureType() {
        return FeatureType.BUG_REPORT;
    }

    @Override
    public UISlot getSlot() {
        return UISlot.APP_HEADER;
    }

    @Override
    public JComponent createComponent() {
        JButton button = new CenteredActionButton("Report a bug", 130, 32, () -> {});
        button.addActionListener(e -> BugReportDialog.show(button));
        return button;
    }
}
