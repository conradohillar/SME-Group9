package view;

import javax.swing.*;

public abstract class ViewPanel extends JPanel {
    public void refresh() {
        repaint();
        revalidate();
    }
}
