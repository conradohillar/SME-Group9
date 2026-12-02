package model.course;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.exercise.Exercise;
import model.feature.Feature;
import model.feature.FeatureType;

import java.util.List;

import static utils.Formatter.apostrophe;

public class PracticalSection extends Section {
    private final List<Exercise> exercises;

    public PracticalSection(String title, String description, List<Exercise> exercises, FeatureType featureType) {
        super(title, description, featureType);
        this.exercises = List.copyOf(exercises);
    }

    @JsonCreator
    public PracticalSection(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("exercises") List<Exercise> exercises) {
        this(title, description, exercises, FeatureType.PRACTICAL_SECTION);
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    @Override
    public String toString() {
        return "Practical Section: " + apostrophe(getTitle());
    }

    @Override
    public List<Feature> getLoggableChildren() {
        return List.copyOf(exercises);
    }
}

