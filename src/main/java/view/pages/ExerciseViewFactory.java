package view.pages;

import model.exercise.*;
import view.pages.exerciseTypes.*;

public class ExerciseViewFactory implements ExerciseVisitor<ExerciseView> {
    public ExerciseView create(Exercise e) {
        return e.accept(this);
    }

    public ExerciseView visit(MultipleChoiceExercise e) {
        return new MultipleChoiceView(e.getOptions());
    }
    public ExerciseView visit(CompletePhraseExercise e) {
        return new CompletePhraseView(e.getPhrases());
    }
    public ExerciseView visit(OpenEndedExercise e) {
        return new OpenEndedView();
    }
    public ExerciseView visit(UploadImageExercise e) {
        return new UploadImageView();
    }
    public ExerciseView visit(TrueFalseExercise e) {
        return new TrueFalseView();
    }
}
