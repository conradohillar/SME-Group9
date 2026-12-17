package framework;

import controller.FeatureController;
import model.feature.FeatureType;
import view.SubscriberPanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class ExtensionSlot extends SubscriberPanel {

    private final FeatureController featureController = FeatureController.getInstance();
    private final Map<JComponent, FeatureType> contributedComponents = new LinkedHashMap<>();

    public ExtensionSlot(UISlot slot, LayoutManager layout) {
        setLayout(layout);

        for (FeatureUIContribution contribution : ExtensionRegistry.UI_CONTRIBUTIONS) {
            if (contribution.getSlot() == slot) {
                JComponent component = contribution.createComponent();
                contributedComponents.put(component, contribution.getFeatureType());
                add(component);
            }
        }

        render();
    }

    @Override
    protected void render() {
        boolean anyVisible = false;

        for (Map.Entry<JComponent, FeatureType> entry : contributedComponents.entrySet()) {
            boolean active = featureController.isActive(entry.getValue());
            entry.getKey().setVisible(active);
            anyVisible |= active;
        }

        setVisible(anyVisible);
        revalidate();
        repaint();
    }
}
