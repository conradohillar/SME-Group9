package framework;

import model.exercise.Exercise;
import view.pages.exerciseTypes.ExerciseView;

public class ExerciseViewFactory {

    private static final String VIEW_PACKAGE = "view.pages.exerciseTypes.";

    public ExerciseView create(Exercise exercise) {
        String viewName = VIEW_PACKAGE + exercise.getClass().getSimpleName().replace("Exercise", "View");
        return ViewLoader.load(viewName, exercise, ExerciseView.class);
    }
}
