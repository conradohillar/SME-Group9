
package view.pages;

import controller.CourseController;
import controller.ExamController;
import model.course.Course;
import model.course.Section;
import model.course.Unit;
import model.course.ExamAttempt;
import utils.UnitContext;
import view.SubscriberPanel;
import view.components.CenteredActionButton;
import view.components.PageHeading;
import view.components.VerticalListPanel;
import view.components.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class UnitPanel extends SubscriberPanel {

    private final ExamController examController;
    private final CourseController courseController;
    private final Course course;
    private final Unit unit;
    private final Consumer<Section> onSectionSelected;
    private final Consumer<Unit> onExamSelected;

    public UnitPanel(UnitContext unitContext, Consumer<Section> onSectionSelected, Consumer<Unit> onExamSelected) {
        examController = ExamController.getInstance();
        courseController = CourseController.getInstance();

        this.course = unitContext.getCourse();
        this.unit = unitContext.getUnit();
        this.onSectionSelected = Objects.requireNonNull(onSectionSelected, "onSectionSelected cannot be null");
        this.onExamSelected = Objects.requireNonNull(onExamSelected, "onExamSelected cannot be null");

        setLayout(new BorderLayout());

        render();
    }

    @Override
    protected void render() {
        removeAll();

        VerticalListPanel contentPanel = new VerticalListPanel(12);

        PageHeading heading = new PageHeading(unit.getTitle(), null);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.addItem(heading);

        addSections(contentPanel, courseController.getVisibleSections(unit), onSectionSelected);

        if (courseController.getVisibleUnitExam(unit) != null) {
            addExamStatus(contentPanel, unit, onExamSelected);
        }

        add(contentPanel, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private void addSections(VerticalListPanel panel, List<Section> sections, Consumer<Section> onSectionSelected) {
        for (Section section : sections) {
            JButton sectionButton = new CenteredActionButton(section.toString(), 350, 40, () -> onSectionSelected.accept(section));
            panel.addItem(sectionButton);
        }
    }

    private void addExamStatus(VerticalListPanel panel, Unit unit, Consumer<Unit> onExamSelected) {
        ExamAttempt latestAttempt = examController.getLatestAttempt(unit);

        if (latestAttempt == null) {
            panel.addItem(createExamButton(unit, onExamSelected));
            return;
        }

        if (latestAttempt.isPassed()) {
            JLabel passedExamLabel = new JLabel("Unit exam passed. Score: " + latestAttempt.getScore());
            passedExamLabel.setForeground(Theme.CORRECT_COLOR);
            passedExamLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.addItem(passedExamLabel);
        } else {
            JButton examButton = createExamButton(unit, onExamSelected);
            examButton.setText("Retake unit exam. Last attempt: Score = " + latestAttempt.getScore());
            if (courseController.isUnitUnlocked(course, unit)) {
                examButton.setForeground(Theme.INCORRECT_COLOR);
            }
            panel.addItem(examButton);
        }
    }

    private JButton createExamButton(Unit unit, Consumer<Unit> onExamSelected) {
        JButton examButton = new CenteredActionButton("Take unit exam", 350, 40, () -> {
            if (courseController.isUnitUnlocked(course, unit)) {
                onExamSelected.accept(unit);
            }
        });

        String lockedReason = courseController.getUnitLockedReason(course, unit);

        if (lockedReason != null) {
            examButton.setForeground(UIManager.getColor("Button.disabledText"));
            examButton.setToolTipText(lockedReason);
        }

        return examButton;
    }
}
