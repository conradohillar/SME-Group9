package model.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.datatype.ContentType;
import model.feature.FeatureType;

import static utils.Formatter.apostrophe;

public class UploadImageExercise extends Exercise {

    @JsonCreator
    public UploadImageExercise(@JsonProperty("prompt") String prompt, @JsonProperty("hint") String hint, @JsonProperty("explanation") String explanation) {
        super(prompt, hint, explanation, FeatureType.EXERCISE_UPLOAD_IMAGE);
    }

    @Override
    public boolean checkAnswer(ContentType userAnswer) {
        return true; // hard coded, an AI would check it
    }

    public <R> R accept(ExerciseVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        return toReturn + apostrophe("Upload an image");
    }
}
