package view.components;

import view.utils.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AIChatPanel extends JPanel {

    private static final String BOT_RESPONSE = "Hello! I am your AI chatbot.";
    private static final int MESSAGE_MIN_WIDTH = 80;
    private static final int MESSAGE_MAX_WIDTH = 250;

    private final JPanel messagesPanel = new JPanel();
    private final JTextField messageField = new JTextField();
    private final JScrollPane scrollPane = new JScrollPane(messagesPanel);

    public AIChatPanel(Runnable onClose) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));

        messagesPanel.setLayout(new BoxLayout(messagesPanel, BoxLayout.Y_AXIS));
        messagesPanel.setBackground(Theme.BACKGROUND_COLOR);
        messagesPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        scrollPane.getViewport().setBackground(Theme.BACKGROUND_COLOR);

        add(createHeader(onClose), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(createInputPanel(), BorderLayout.SOUTH);

        addMessage(BOT_RESPONSE, false);
    }

    private JPanel createHeader(Runnable onClose) {
        JLabel title = new JLabel("AI Chatbot", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Theme.TEXT_COLOR);

        JButton closeButton = new JButton("×");
        closeButton.setFont(Theme.HEADER_FONT);
        closeButton.setForeground(Theme.TEXT_COLOR);
        closeButton.setMargin(new Insets(0, 0, 0, 0));
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusPainted(false);
        closeButton.setPreferredSize(new Dimension(35, 35));
        closeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> onClose.run());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.BORDER_COLOR);
        header.setBorder(new EmptyBorder(12, 12, 0, 12));
        header.setPreferredSize(new Dimension(0, 52));
        header.add(title, BorderLayout.CENTER);
        header.add(closeButton, BorderLayout.EAST);
        return header;
    }

    private JPanel createInputPanel() {
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        JPanel inputPanel = new JPanel(new BorderLayout(8, 0));
        inputPanel.setBorder(new EmptyBorder(10, 12, 10, 12));
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        return inputPanel;
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        if (message.isEmpty()) {
            return;
        }

        addMessage(message, true);
        addMessage(BOT_RESPONSE, false);
        messageField.setText("");
        messageField.requestFocusInWindow();
    }

    private void addMessage(String message, boolean isUser) {
        JTextArea bubble = createBubble(message, isUser);
        int rowHeight = bubble.getPreferredSize().height + 4;

        JPanel row = new JPanel(new FlowLayout(isUser ? FlowLayout.RIGHT : FlowLayout.LEFT, 0, 0));
        row.setBackground(Theme.BACKGROUND_COLOR);
        row.setBorder(new EmptyBorder(2, 0, 2, 0));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setPreferredSize(new Dimension(1, rowHeight));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, rowHeight));
        row.add(bubble);

        messagesPanel.add(row);
        messagesPanel.revalidate();
        messagesPanel.repaint();

        SwingUtilities.invokeLater(() -> {
            JScrollBar verticalBar = scrollPane.getVerticalScrollBar();
            verticalBar.setValue(verticalBar.getMaximum());
        });
    }

    private JTextArea createBubble(String message, boolean isUser) {
        JTextArea bubble = new JTextArea(message);
        bubble.setEditable(false);
        bubble.setFocusable(false);
        bubble.setLineWrap(true);
        bubble.setWrapStyleWord(true);
        bubble.setFont(UIManager.getFont("Label.font"));
        bubble.setForeground(Theme.TEXT_COLOR);
        bubble.setBackground(isUser ? Theme.USER_MESSAGE_COLOR : Theme.AI_MESSAGE_COLOR);
        bubble.setBorder(new EmptyBorder(8, 10, 8, 10));

        int textWidth = bubble.getFontMetrics(bubble.getFont()).stringWidth(message) + 20;
        int width = Math.clamp(textWidth, MESSAGE_MIN_WIDTH, MESSAGE_MAX_WIDTH);
        bubble.setSize(width, Short.MAX_VALUE);
        bubble.setPreferredSize(new Dimension(width, bubble.getPreferredSize().height));
        return bubble;
    }
}