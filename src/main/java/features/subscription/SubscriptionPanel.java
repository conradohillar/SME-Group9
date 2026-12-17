package features.subscription;

import controller.UserController;
import view.SubscriberPanel;

import javax.swing.*;

class SubscriptionPanel extends SubscriberPanel {

    private final UserController controller = UserController.getInstance();
    private final JLabel tierLabel = new JLabel();
    private final JButton button = new JButton();

    SubscriptionPanel() {
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

        add(new JLabel("Subscription tier:"));
        add(Box.createHorizontalStrut(10));
        add(tierLabel);
        add(Box.createHorizontalStrut(10));
        add(button);

        button.addActionListener(e -> {
            if (controller.isPremium()) {
                controller.downgradeSubscription();
            } else {
                controller.upgradeSubscription();
            }
        });

        render();
    }

    @Override
    protected void render() {
        tierLabel.setText(controller.getSubscriptionTier().toString());
        if (controller.isPremium()) {
            button.setText("Downgrade subscription");
        } else {
            button.setText("Upgrade (€" + String.format("%.2f", controller.getPremiumMonthlyPrice()) + "/month)");
        }
    }
}
