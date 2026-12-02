package controller;

import database.Database;
import model.course.*;
import utils.UnitContext;
import utils.datatype.ContentType;
import model.exercise.Exercise;
import model.user.Student;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

public class ExamController {
    private static final ExamController instance = new ExamController();

    private ExamController() {
    }

    public static ExamController getInstance() {
        return instance;
    }

    public ExamAttempt startExam(UnitContext unitContext, Exam exam) {
        Student student = getCurrentStudent();

        return new ExamAttempt(student, unitContext, exam);
    }

    public void finishExam(ExamAttempt attempt, Map<Exercise, ContentType> exercises) {
        Exam exam = attempt.getExam();
        double score = exam.checkAnswers(exercises);
        boolean passed = exam.isPassed(score, Duration.between(attempt.getStartedAt(), Instant.now()));
        attempt.finish(passed, score);
        if (passed) {
            CourseController.getInstance().passUnitForStudent(attempt.getStudent(), attempt.getCourse(), attempt.getDifficultyLevel(), attempt.getUnit());
        }
        Database.getInstance().saveExamAttempt(attempt);
    }

    public ExamAttempt getLatestAttempt(Unit unit) {
        Student student = getCurrentStudent();

        return Database.getInstance().getLatestExamAttempt(student, unit);
    }

    private Student getCurrentStudent() {
        return AuthController.getInstance().getLoggedStudent();
    }
}