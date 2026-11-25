package controller;

import model.feature.FeatureType;
import model.subscription.SubscriptionTier;
import model.user.Student;
import model.user.StudentPreferences;

public class UserController {
    private static final UserController instance = new UserController();

    private UserController() {}

    public static UserController getInstance() {
        return instance;
    }

    // account information ------------------------------------------------

    public SubscriptionTier getSubscriptionTier() {
        return getCurrentStudent().getSubscription().getTier();
    }

    public int getCurrentStreak() {
        return getCurrentStudent().getStreak();
    }

    public int getRemainingHints() {
        return getCurrentStudent().getRemainingHints();
    }

    public int getRemainingUnits() {
        return getCurrentStudent().getRemainingUnits();
    }

    public int getCoins() {
        return getCurrentStudent().getCoins();
    }

    public boolean isPremium() {
        return getSubscriptionTier() == SubscriptionTier.PREMIUM;
    }

    public boolean shouldShowSubscription() {
        return FeatureController.getInstance().isActive(FeatureType.SUBSCRIPTION);
    }

    // subscription ------------------------------------------------

    public double getPremiumMonthlyPrice() {
        return SubscriptionTier.PREMIUM.getMonthlyPrice();
    }

    public void upgradeSubscription() {
        getCurrentStudent().changeSubscription(SubscriptionTier.PREMIUM);
    }

    public void downgradeSubscription() {
        getCurrentStudent().changeSubscription(SubscriptionTier.FREE);
    }

    // purchases ------------------------------------------------

    public boolean hasEnoughCoinsForHint() { return getCurrentStudent().getCoins() >= getHintPrice(); }

    public boolean hasEnoughCoinsForUnit() { return getCurrentStudent().getCoins() >= getUnitPrice(); }

    public int getHintPrice() {
        return getCurrentStudent().getSubscription().getHintPrice();
    }

    public int getUnitPrice() {
        return getCurrentStudent().getSubscription().getUnitPrice();
    }

    public void buyHint() {
        getCurrentStudent().buyHint();
    }

    public void buyUnit() {
        getCurrentStudent().buyUnit();
    }

    // preferences ------------------------------------------------

    private StudentPreferences studentPreferences() {
        return getCurrentStudent().getStudentPreferences();
    }


    public boolean wantsHints() {
        return studentPreferences().wantsHints();
    }

    public boolean wantsExplanations() {
        return studentPreferences().wantsExplanations();
    }

    public boolean wantsAiChatbot() {
        return studentPreferences().wantsAiChatbot();
    }

    public void setHintsEnabled(boolean enabled) {
        studentPreferences().setHints(enabled);
    }

    public void setExplanationsEnabled(boolean enabled) {
        studentPreferences().setExplanations(enabled);
    }

    public void setAiChatbotEnabled(boolean enabled) {
        studentPreferences().setAiChatbot(enabled);
    }

    private Student getCurrentStudent() {
        return AuthController.getInstance().getLoggedStudent();
    }

}