package framework;

import features.bug_report.BugReportContribution;
import features.online_classes.GroupClassContribution;
import features.online_classes.PrivateClassContribution;
import features.subscription.SubscriptionContribution;

import java.util.List;

public final class ExtensionRegistry {

    public static final List<FeatureUIContribution> UI_CONTRIBUTIONS = List.of(
            new GroupClassContribution(),
            new PrivateClassContribution(),
            new SubscriptionContribution(),
            new BugReportContribution()
    );

    private ExtensionRegistry() {
    }
}
