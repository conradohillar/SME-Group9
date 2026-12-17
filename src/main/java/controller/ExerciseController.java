package controller;

import model.exercise.Exercise;
import model.feature.FeatureType;
import model.user.Student;
import model.content.ContentType;

public class ExerciseController {
    private static final ExerciseController instance = new ExerciseController();

    private ExerciseController() {
    }

    public static ExerciseController getInstance() {
        return instance;
    }

    public boolean isHintEnabled() {
        return FeatureController.getInstance().isActive(FeatureType.EXERCISE_HINTS)
                && getCurrentStudent().getStudentPreferences().wantsHints();
    }

    public boolean shouldShowHint() {
        return isHintEnabled() && getCurrentStudent().hasHintsLeft();
    }

    public void useHint() {
        getCurrentStudent().useHint();
    }

    public boolean shouldShowExplanation() {
        if (!FeatureController.getInstance().isActive(FeatureType.EXERCISE_EXPLANATIONS)) {
            return false;
        }
        Student currentStudent = getCurrentStudent();
        return currentStudent.getStudentPreferences().wantsExplanations();
    }

    public boolean isAnswerCorrect(Exercise exercise, ContentType userAnswer) {
        if (userAnswer == null) {
            return false;
        }
        return exercise.checkAnswer(userAnswer);
    }

    private Student getCurrentStudent() {
        return AuthController.getInstance().getLoggedStudent();
    }

}
