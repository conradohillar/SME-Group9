
package view.pages;

import framework.ExerciseViewFactory;
import controller.CourseController;
import model.course.PracticalSection;
import model.exercise.Exercise;
import view.components.ScrollablePanel;
import view.components.VerticalListPanel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PracticalSectionPanel extends JPanel {
    private final List<ExercisePanel> exercises;
    private final JButton submitButton;

    public PracticalSectionPanel(PracticalSection section) {
        ExerciseViewFactory exerciseViewFactory = new ExerciseViewFactory();
        List<ExercisePanel> exercises = new ArrayList<>();
        for (Exercise exercise : CourseController.getInstance().getVisibleExercises(section)) {
            exercises.add(new ExercisePanel(exercise, exerciseViewFactory.create(exercise)));
        }
        this.exercises = List.copyOf(exercises);
        submitButton = new JButton("Submit");

        setLayout(new BorderLayout());

        VerticalListPanel contentPanel = new VerticalListPanel(10);

        for (ExercisePanel exercise : this.exercises) {
            contentPanel.addItem(exercise);
        }

        contentPanel.addLastItem(submitButton);

        JScrollPane scrollPane = new ScrollablePanel(contentPanel);
        add(scrollPane, BorderLayout.CENTER);

        submitButton.addActionListener(e -> submitAnswers());
    }

    private void submitAnswers() {
        for (ExercisePanel exercise : exercises) {
            exercise.submitAnswer();
        }

        submitButton.setEnabled(false);
    }
}
