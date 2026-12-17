package features.subscription;

import framework.FeatureUIContribution;
import framework.UISlot;
import model.feature.FeatureType;

import javax.swing.*;

public class SubscriptionContribution implements FeatureUIContribution {

    @Override
    public FeatureType getFeatureType() {
        return FeatureType.SUBSCRIPTION;
    }

    @Override
    public UISlot getSlot() {
        return UISlot.USER_ACCOUNT;
    }

    @Override
    public JComponent createComponent() {
        return new SubscriptionPanel();
    }
}
