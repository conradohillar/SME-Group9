package framework;

import model.feature.FeatureType;

import javax.swing.*;

public interface FeatureUIContribution {

    FeatureType getFeatureType();

    UISlot getSlot();

    JComponent createComponent();
}
