package model.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.datatype.ContentType;
import utils.datatype.Text;
import model.feature.FeatureType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static utils.Formatter.apostrophe;

public class MultipleChoiceExercise extends Exercise {
    private final List<Text> options;
    private final Text correctAnswer;

    @JsonCreator
    public MultipleChoiceExercise(@JsonProperty("prompt") String prompt, @JsonProperty("options") List<String> options, @JsonProperty("correctAnswer") String correctAnswer, @JsonProperty("hint") String hint, @JsonProperty("explanation") String explanation) {
        super(prompt, hint, explanation, FeatureType.EXERCISE_MULTIPLE_CHOICE);
        if (options == null || options.isEmpty()) {
            throw new IllegalArgumentException("Options must not be empty.");
        }
        this.options = new ArrayList<>();

        for (String option : options) {
            Objects.requireNonNull(option);
            this.options.add(new Text(option));
        }
        Objects.requireNonNull(correctAnswer);
        this.correctAnswer = new Text(correctAnswer);
        if (!this.options.contains(this.correctAnswer)) {
            throw new IllegalArgumentException("Correct answer must be one of the options.");
        }
    }

    public List<String> getOptions() {
        return options.stream()
                .map(Text::getContent)
                .collect(Collectors.toList());
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer.getContent();
    }

    @Override
    public boolean checkAnswer(ContentType userAnswer) {
        return correctAnswer.getContent().equals(userAnswer.getContent());
    }

    public <R> R accept(ExerciseVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        return toReturn + apostrophe("Multiple choice");
    }
}
