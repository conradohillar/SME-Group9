package view;

import controller.AppController;
import utils.Subscriber;

import javax.swing.*;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class SubscriberPanel extends JPanel implements Subscriber {
    private final AtomicBoolean renderPending = new AtomicBoolean(false);

    @Override
    public void addNotify() {
        super.addNotify();
        AppController.getInstance().subscribeToChanges(this);
    }

    @Override
    public void removeNotify() {
        AppController.getInstance().unsubscribeFromChanges(this);
        super.removeNotify();
    }

    @Override
    public final void update() {
        if (renderPending.compareAndSet(false, true)) {
            SwingUtilities.invokeLater(() -> {
                renderPending.set(false);
                render();
            });
        }
    }

    protected abstract void render();
}
