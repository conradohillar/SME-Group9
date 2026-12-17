package framework;

import controller.AuthController;
import database.Database;
import model.course.Course;
import model.course.Section;
import model.course.Unit;
import model.exercise.Exercise;
import model.feature.Feature;
import model.user.Student;
import model.user.SubscriptionTier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import database.Populator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExtensionContractTest {
    private final String user = "extensionContractTest";

    @BeforeEach
    void setUp() {
        Database.getInstance().addStudent(new Student(user, user, user, SubscriptionTier.FREE));
        assertTrue(AuthController.getInstance().login(user, user));
    }

    @AfterEach
    void tearDown() {
        Database.getInstance().removeStudent(user);
    }

    static List<FeatureUIContribution> uiContributions() {
        return ExtensionRegistry.UI_CONTRIBUTIONS;
    }

    @ParameterizedTest
    @MethodSource("uiContributions")
    void uiContributionRespectsContract(FeatureUIContribution contribution) {
        assertNotNull(contribution.getFeatureType());
        assertNotNull(contribution.getSlot());
        assertNotNull(contribution.createComponent());
    }

    @Test
    void everyExerciseInCoursesHasAView() throws Exception {
        ExerciseViewFactory factory = new ExerciseViewFactory();
        for (Exercise exercise : loadAllExercises()) {
            assertNotNull(factory.create(exercise), "No view for " + exercise.getClass().getSimpleName());
        }
    }

    @Test
    void everySectionInCoursesHasAView() throws Exception {
        SectionViewFactory factory = new SectionViewFactory();
        for (Section section : loadAllSections()) {
            assertNotNull(factory.create(section), "No view for " + section.getClass().getSimpleName());
        }
    }

    private List<Section> loadAllSections() throws Exception {
        Populator.populateCourses("courses.json");
        List<Section> sections = new ArrayList<>();
        for (Course course : Database.getInstance().getCourses()) {
            collectSections(course, sections);
        }
        assertFalse(sections.isEmpty());
        return sections;
    }

    private void collectSections(Feature feature, List<Section> sections) {
        if (feature instanceof Unit unit) {
            sections.addAll(unit.getSections());
            return;
        }
        for (Feature child : feature.getLoggableChildren()) {
            collectSections(child, sections);
        }
    }

    private List<Exercise> loadAllExercises() throws Exception {
        Populator.populateCourses("courses.json");
        List<Exercise> exercises = new ArrayList<>();
        for (Course course : Database.getInstance().getCourses()) {
            collectExercises(course, exercises);
        }
        assertFalse(exercises.isEmpty());
        return exercises;
    }

    private void collectExercises(Feature feature, List<Exercise> exercises) {
        if (feature instanceof Exercise exercise) {
            exercises.add(exercise);
        }
        for (Feature child : feature.getLoggableChildren()) {
            collectExercises(child, exercises);
        }
    }
}
