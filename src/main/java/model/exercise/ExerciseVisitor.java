package model.exercise;

public interface ExerciseVisitor<R> {
    R visit(MultipleChoiceExercise e);
    R visit(TrueFalseExercise e);
    R visit(CompletePhraseExercise e);
    R visit(OpenEndedExercise e);
    R visit(UploadImageExercise e);
}
