package model.user;

public class StudentPreferences {
    private boolean explanations;
    private boolean hints;
    private boolean aiChatbot;
    private final Runnable onChange;

    public StudentPreferences(boolean explanations, boolean hints, boolean aiChatbot, Runnable onChange) {
        this.explanations = explanations;
        this.hints = hints;
        this.aiChatbot = aiChatbot;
        this.onChange = onChange;
    }

    public boolean wantsExplanations() {
        return explanations;
    }

    public void setExplanations(boolean explanations) {
        this.explanations = explanations;
        onChange.run();
    }

    public boolean wantsHints() {
        return hints;
    }

    public void setHints(boolean hints) {
        this.hints = hints;
        onChange.run();
    }

    public boolean wantsAiChatbot() {
        return aiChatbot;
    }

    public void setAiChatbot(boolean aiChatbot) {
        this.aiChatbot = aiChatbot;
        onChange.run();
    }
}
