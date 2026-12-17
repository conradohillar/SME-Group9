package model.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.content.Boolean;
import model.content.ContentType;
import model.feature.FeatureType;

import static utils.Formatter.apostrophe;

public class TrueFalseExercise extends Exercise {
    private final Boolean correctAnswer;

    @JsonCreator
    public TrueFalseExercise(@JsonProperty("prompt") String prompt, @JsonProperty("correctAnswer") boolean isTrue, @JsonProperty("hint") String hint, @JsonProperty("explanation") String explanation) {
        super(prompt, hint, explanation, FeatureType.EXERCISE_TRUE_FALSE);
        this.correctAnswer = new Boolean(isTrue);
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer.getContent().toString();
    }

    @Override
    public boolean checkAnswer(ContentType userAnswer) {
        return correctAnswer.getContent().equals(userAnswer.getContent());
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        return toReturn + apostrophe("True or False");
    }
}
