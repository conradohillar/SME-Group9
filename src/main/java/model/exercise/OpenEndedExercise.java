package model.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.datatype.ContentType;
import utils.datatype.Text;
import model.feature.FeatureType;

import java.util.Objects;

import static utils.Formatter.apostrophe;

public class OpenEndedExercise extends Exercise {
    private final Text correctAnswer; // mocked for now (requires exact answer)

    @JsonCreator
    public OpenEndedExercise(@JsonProperty("prompt") String prompt, @JsonProperty("correctAnswer") String correctAnswer, @JsonProperty("hint") String hint, @JsonProperty("explanation") String explanation) {
        super(prompt, hint, explanation, FeatureType.EXERCISE_OPEN_ENDED);
        this.correctAnswer = new Text(Objects.requireNonNull(correctAnswer));
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer.getContent();
    }

    @Override
    public boolean checkAnswer(ContentType userAnswer) {
        // formatting to ignore differences in case and spaces in between words etc
        return correctAnswer.getContent().trim().replaceAll("\\s+", " ")
                .equalsIgnoreCase(((String) userAnswer.getContent()).trim()
                        .replaceAll("\\s+", " "));

    }

    public <R> R accept(ExerciseVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        return toReturn + apostrophe("Open Ended Question");
    }
}
