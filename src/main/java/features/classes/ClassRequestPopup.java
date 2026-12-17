package features.classes;

import javax.swing.*;
import javax.swing.event.HyperlinkEvent;
import java.awt.*;
import java.net.URI;

final class ClassRequestPopup {

    private static final String MEET_LINK = "https://meet.google.com/abc-defg-hij";

    private ClassRequestPopup() {
    }

    static void show(Component parent, String classType) {
        JEditorPane message = new JEditorPane();
        message.setContentType("text/html");
        message.setEditable(false);
        message.setOpaque(false);

        message.setText(
                "<html><body style='font-family: sans-serif; font-size: 12px;'>"
                        + "Join the " + classType + " class using this link:<br><br>"
                        + "<a href='" + MEET_LINK + "'>" + MEET_LINK + "</a>"
                        + "</body></html>"
        );

        message.addHyperlinkListener(event -> {
            if (event.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
                try {
                    Desktop.getDesktop().browse(
                            URI.create(event.getURL().toString())
                    );
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                            parent,
                            "Could not open the class link.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        JOptionPane.showMessageDialog(
                parent,
                message,
                "Join the class",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
