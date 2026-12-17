package framework;

import features.classes.GroupClassContribution;
import features.classes.PrivateClassContribution;
import features.subscription.SubscriptionContribution;

import java.util.List;

public final class ExtensionRegistry {

    public static final List<FeatureUIContribution> UI_CONTRIBUTIONS = List.of(
            new GroupClassContribution(),
            new PrivateClassContribution(),
            new SubscriptionContribution()
    );

    private ExtensionRegistry() {
    }
}
