package model.course;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.feature.Feature;
import model.feature.FeatureType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

import static utils.Formatter.apostrophe;

public class Unit extends Feature {
    private final List<Section> sections;
    private final String title;
    private final Exam unitExam;

    @JsonCreator
    public Unit(@JsonProperty("title") String title, @JsonProperty("sections") List<Section> sections, @JsonProperty("unitExam") Exam unitExam) {
        super(FeatureType.UNIT);
        this.title = Objects.requireNonNull(title);
        this.sections = Objects.requireNonNull(List.copyOf(sections));
        this.unitExam = unitExam;
    }

    public String getTitle() {
        return title;
    }

    public List<Section> getSections() {
        return sections;
    }

    public Exam getUnitExam() {
        return unitExam;
    }

    @Override
    public String toString() {
        return "Unit: " + apostrophe(title);
    }

    @Override
    public List<Feature> getLoggableChildren() {
        List<Feature> toReturn = new ArrayList<>(List.copyOf(sections));
        toReturn.add(unitExam); // TODO: ver si logro hacer una copy de unit exam y no retornarlo directamente

        return toReturn;
    }
}
