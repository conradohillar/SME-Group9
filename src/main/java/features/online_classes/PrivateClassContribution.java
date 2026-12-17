package features.online_classes;

import features.online_classes.view.PrivateClassButton;
import framework.FeatureUIContribution;
import framework.UISlot;
import model.feature.FeatureType;

import javax.swing.*;

public class PrivateClassContribution implements FeatureUIContribution {

    @Override
    public FeatureType getFeatureType() {
        return FeatureType.PRIVATE_CLASS;
    }

    @Override
    public UISlot getSlot() {
        return UISlot.DIFFICULTY_ACTIONS;
    }

    @Override
    public JComponent createComponent() {
        return new PrivateClassButton();
    }
}
