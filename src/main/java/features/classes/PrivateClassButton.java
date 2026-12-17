package features.classes;

import controller.UserController;
import view.SubscriberPanel;
import view.components.CenteredActionButton;

import javax.swing.*;
import java.awt.*;

class PrivateClassButton extends SubscriberPanel {

    private final UserController userController = UserController.getInstance();
    private final JButton button;

    PrivateClassButton() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));

        button = new CenteredActionButton("Request private class", 190, 32, () -> {
            if (userController.isPremium()) {
                ClassRequestPopup.show(this, "private");
            }
        });
        add(button);

        render();
    }

    @Override
    protected void render() {
        if (userController.isPremium()) {
            button.setForeground(UIManager.getColor("Button.foreground"));
            button.setToolTipText(null);
        } else {
            button.setForeground(UIManager.getColor("Button.disabledText"));
            button.setToolTipText("Only premium users can request private classes.");
        }
    }
}
