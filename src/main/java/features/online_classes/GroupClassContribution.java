package features.online_classes;

import features.online_classes.view.ClassRequestPopup;
import framework.FeatureUIContribution;
import framework.UISlot;
import model.feature.FeatureType;
import view.components.CenteredActionButton;

import javax.swing.*;

public class GroupClassContribution implements FeatureUIContribution {

    @Override
    public FeatureType getFeatureType() {
        return FeatureType.GROUP_CLASS;
    }

    @Override
    public UISlot getSlot() {
        return UISlot.DIFFICULTY_ACTIONS;
    }

    @Override
    public JComponent createComponent() {
        JButton button = new CenteredActionButton("Request group class", 190, 32, () -> {});
        button.addActionListener(e -> ClassRequestPopup.show(button, "group"));
        return button;
    }
}
