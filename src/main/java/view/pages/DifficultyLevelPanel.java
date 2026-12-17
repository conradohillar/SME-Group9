
package view.pages;

import controller.CourseController;
import framework.UISlot;
import model.course.Course;
import model.course.DifficultyLevel;
import model.course.Unit;
import view.SubscriberPanel;
import view.components.CenteredActionButton;
import view.components.PageHeading;
import view.components.VerticalListPanel;
import framework.ExtensionSlot;
import view.components.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class DifficultyLevelPanel extends SubscriberPanel {

    private final CourseController courseController;
    private final Course course;
    private final DifficultyLevel difficultyLevel;
    private final Consumer<Unit> onUnitSelected;
    private final ExtensionSlot difficultyActions = new ExtensionSlot(
            UISlot.DIFFICULTY_ACTIONS,
            new FlowLayout(FlowLayout.CENTER, 8, 0)
    );

    public DifficultyLevelPanel(
            Course course,
            DifficultyLevel difficultyLevel,
            Consumer<Unit> onUnitSelected
    ) {
        courseController = CourseController.getInstance();

        this.course = Objects.requireNonNull(course, "course cannot be null");
        this.difficultyLevel = Objects.requireNonNull(difficultyLevel, "difficultyLevel cannot be null");
        this.onUnitSelected = Objects.requireNonNull(onUnitSelected, "onUnitSelected cannot be null");

        setLayout(new GridBagLayout());

        render();
    }

    @Override
    protected void render() {
        removeAll();

        VerticalListPanel unitsPanel = new VerticalListPanel(12);

        PageHeading heading = new PageHeading(difficultyLevel.getDifficulty().getFeatureName(), null);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        unitsPanel.addItem(heading);

        // Class requests
        unitsPanel.addItem(difficultyActions);
        // Units
        List<Unit> units = difficultyLevel.getUnits();

        int idx = 1;

        for (Unit unit : units) {
            if (!courseController.isUnitEmpty(unit)) {
                JPanel unitButton = createUnitButton(
                        course,
                        unit,
                        onUnitSelected,
                        idx
                );

                unitsPanel.addItem(unitButton);
                idx++;
            }
        }

        add(unitsPanel);

        revalidate();
        repaint();
    }

    private JPanel createUnitButton(
            Course course,
            Unit unit,
            Consumer<Unit> onUnitSelected,
            int idx
    ) {
        JButton button = new CenteredActionButton(
                "Unit " + idx + ": " + unit.getTitle(),
                350,
                40,
                () -> {
                    if (courseController.isUnitUnlocked(course, unit)) {
                        onUnitSelected.accept(unit);
                    }
                }
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));

        String lockedReason = courseController.getUnitLockedReason(course, unit);

        // Keep enabled for tooltip detection.
        button.setEnabled(true);

        if (lockedReason != null) {
            button.setForeground(
                    UIManager.getColor("Button.disabledText")
            );

            button.setToolTipText(lockedReason);
        }

        if (courseController.isUnitPassed(unit)) {
            button.setForeground(Theme.CORRECT_COLOR);
        }

        buttonPanel.add(button);

        return buttonPanel;
    }
}
