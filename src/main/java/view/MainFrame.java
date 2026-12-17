package view;

import controller.*;
import utils.UnitContext;
import model.course.*;
import model.course.ExamAttempt;
import framework.ExerciseViewFactory;
import framework.SectionViewFactory;
import view.pages.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final String LOGIN = "login";
    private static final String APP = "app";

    private final CardLayout cardLayout;
    private final JPanel contentPanel;
    private final ExerciseViewFactory exerciseViewFactory;
    private final SectionViewFactory sectionViewFactory = new SectionViewFactory();

    private final AuthController authController = AuthController.getInstance();
    private final ExamController examController = ExamController.getInstance();
    private final CourseController courseController = CourseController.getInstance();
    private final AppController appController = AppController.getInstance();

    private AppPanel appPanel;
    private final LoginPanel loginPanel;
    private Runnable onFeaturesChanged;

    public MainFrame() {
        super("Learning Platform");

        this.exerciseViewFactory = new ExerciseViewFactory();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        add(contentPanel, BorderLayout.CENTER);

        loginPanel = new LoginPanel(this::showAppPanel);
        contentPanel.add(loginPanel, LOGIN);

        cardLayout.show(contentPanel, LOGIN);

        AppController.getInstance().subscribeToFeatureChanges(() -> SwingUtilities.invokeLater(() -> {
            if (onFeaturesChanged != null) {
                onFeaturesChanged.run();
            }
        }));
    }

    private void showAppPanel(String username, String password) {
        if (authController.login(username, password)) {
            if (appPanel == null) {
                appPanel = new AppPanel(
                        courseController.getCourses(),
                        this::showCourse,
                        this::showUser
                );

                contentPanel.add(appPanel, APP);
            }

            loginPanel.showError(" ");
            showHome();
        } else {
            loginPanel.showError("Invalid username or password.");
        }
    }

    private void showHome() {
        onFeaturesChanged = null;
        appController.setLocation("Home", null, null, null);

        appPanel.setChatbotContext(false);
        appPanel.showHome();

        cardLayout.show(contentPanel, APP);
    }

    private void showUser() {
        onFeaturesChanged = null;
        appController.setLocation("User Preferences", null, null, null);

        appPanel.setChatbotContext(false);

        UserPanel userPanel = new UserPanel();
        resetBreadcrumbs();
        appPanel.addBreadcrumb("User Preferences", null);
        appPanel.showPanelWithoutProfileButton(userPanel);
    }

    private void showCourse(Course course) {
        onFeaturesChanged = null;
        appController.setLocation("Course", course.getTitle(), null, null);

        setCourseBreadcrumbs(course);

        CoursePanel coursePanel = new CoursePanel(
                course,
                level -> showDifficulty(course, level)
        );

        showContent(coursePanel);
    }

    private void showDifficulty(Course course, DifficultyLevel level) {
        onFeaturesChanged = null;
        appController.setLocation("Difficulty level " + level.getDifficulty().getFeatureName(), course.getTitle(), null, null);

        setDifficultyBreadcrumbs(course, level);

        DifficultyLevelPanel difficultyPanel = new DifficultyLevelPanel(
                course,
                level,
                unit -> showUnit(new UnitContext(course, level, unit))
        );

        showContent(difficultyPanel);
    }

    private void showUnit(UnitContext unitContext) {
        onFeaturesChanged = null;
        appController.setLocation("Unit", unitContext.getCourse().getTitle(), unitContext.getUnit().getTitle(), null);

        setUnitBreadcrumbs(unitContext);

        UnitPanel unitPanel = new UnitPanel(
                unitContext,
                section -> showSection(unitContext, section),
                selectedUnit -> showExam(new UnitContext(
                        unitContext.getCourse(),
                        unitContext.getDifficultyLevel(),
                        selectedUnit
                ))
        );

        showContent(unitPanel);
    }

    private void showSection(UnitContext unitContext, Section section) {
        onFeaturesChanged = () -> showUnit(unitContext);
        appController.setLocation("Section", unitContext.getCourse().getTitle(), unitContext.getUnit().getTitle(), section.getTitle());

        setUnitBreadcrumbs(unitContext);
        appPanel.addBreadcrumb(section.getTitle(), null);

        if (courseController.isVisible(section)) {
            showContent(sectionViewFactory.create(section));
        }
    }

    private void showExam(UnitContext unitContext) {
        onFeaturesChanged = () -> showUnit(unitContext);

        Exam exam = courseController.getVisibleUnitExam(unitContext.getUnit());

        if (exam == null) {
            return;
        }
        appController.setLocation("Exam", unitContext.getCourse().getTitle(), unitContext.getUnit().getTitle(), exam.getTitle());

        appPanel.setChatbotContext(false);
        appPanel.clearBreadcrumbs();
        appPanel.setBreadcrumbsVisible(false);

        ExamAttempt attempt = examController.startExam(unitContext, exam);

        ExamPanel examPanel = new ExamPanel(attempt, exerciseViewFactory, examController, () -> backToUnit(unitContext));

        appPanel.showPanelWithoutProfileButton(examPanel);
        cardLayout.show(contentPanel, APP);
    }

    private void backToUnit(UnitContext unitContext) {
        appPanel.setBreadcrumbsVisible(true);
        showUnit(unitContext);
    }

    private void resetBreadcrumbs() {
        appPanel.clearBreadcrumbs();
        appPanel.addBreadcrumb("Home", this::showHome);
        appPanel.setBreadcrumbsVisible(true);
    }

    private void setCourseBreadcrumbs(Course course) {
        resetBreadcrumbs();
        appPanel.addBreadcrumb(course.getTitle(), () -> showCourse(course));
    }

    private void setDifficultyBreadcrumbs(Course course, DifficultyLevel level) {
        setCourseBreadcrumbs(course);
        appPanel.addBreadcrumb(level.getDifficulty().getFeatureName(), () -> showDifficulty(course, level));
    }

    private void setUnitBreadcrumbs(UnitContext unitContext) {
        setDifficultyBreadcrumbs(unitContext.getCourse(), unitContext.getDifficultyLevel());
        appPanel.addBreadcrumb(unitContext.getUnit().getTitle(), () -> showUnit(unitContext));
    }

    private void showContent(JComponent component) {
        appPanel.setChatbotContext(true);
        appPanel.setContent(component);

        cardLayout.show(contentPanel, APP);
    }
}