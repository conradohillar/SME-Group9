
package view.pages;

import controller.CourseController;
import model.course.Course;
import model.course.DifficultyLevel;
import view.SubscriberPanel;
import view.components.CenteredActionButton;
import view.components.PageHeading;
import view.components.VerticalListPanel;
import view.components.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public class CoursePanel extends SubscriberPanel {
    private final CourseController courseController;
    private final Course course;
    private final Map<DifficultyLevel, JButton> difficultyButtons = new HashMap<>();

    public CoursePanel(Course course, Consumer<DifficultyLevel> onDifficultySelected) {
        courseController = CourseController.getInstance();
        this.course = course;
        Objects.requireNonNull(onDifficultySelected, "onDifficultySelected cannot be null");

        setLayout(new GridBagLayout());

        VerticalListPanel difficultiesPanel = new VerticalListPanel(12);

        PageHeading heading = new PageHeading(course.getTitle(), course.getDescription());
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        difficultiesPanel.addItem(heading);

        for (DifficultyLevel level : course.getDifficultyLevels()) {
            JButton difficultyButton = new CenteredActionButton(level.getDifficulty().getFeatureName(), 250, 40, () -> onDifficultySelected.accept(level));
            difficultyButtons.put(level, difficultyButton);
            difficultiesPanel.addItem(difficultyButton);
        }

        add(difficultiesPanel);

        render();
    }

    @Override
    protected void render() {
        for (Map.Entry<DifficultyLevel, JButton> entry : difficultyButtons.entrySet()) {
            DifficultyLevel level = entry.getKey();
            JButton button = entry.getValue();

            button.setEnabled(courseController.isDifficultyLevelUnlocked(course, level));
            button.setForeground(courseController.isDifficultyLevelPassed(level)
                    ? Theme.CORRECT_COLOR
                    : UIManager.getColor("Button.foreground"));
        }

        revalidate();
        repaint();
    }
}
