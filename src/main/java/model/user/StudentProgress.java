package model.user;

import model.course.Course;
import model.course.Enrollment;
import model.course.ExamAttempt;
import model.course.Unit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentProgress {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final Map<Unit, ExamAttempt> examAttempts = new HashMap<>();
    private final Runnable onChange;

    public StudentProgress(Runnable onChange) {
        this.onChange = onChange;
    }

    /* --------- enrollments --------- */

    public void enroll(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }
        if (isEnrolledIn(course)) {
            throw new IllegalArgumentException("Already enrolled in this course.");
        }
        enrollments.add(new Enrollment(course, onChange));
        onChange.run();
    }

    public boolean isEnrolledIn(Course course) {
        return enrollments.stream().anyMatch(e -> e.getCourse().equals(course));
    }

    public Enrollment getEnrollment(Course course) {
        return enrollments.stream()
                .filter(e -> e.getCourse().equals(course))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Student is not enrolled in this course."));
    }

    /* --------- exam attempts --------- */

    public void saveExamAttempt(ExamAttempt attempt) {
        Unit unit = attempt.getUnit();
        ExamAttempt previousAttempt = examAttempts.get(unit);

        if (previousAttempt != null && previousAttempt.isPassed()) {
            throw new IllegalArgumentException("This unit has already been approved.");
        }
        examAttempts.put(unit, attempt);
        onChange.run();
    }

    public ExamAttempt getLatestExamAttempt(Unit unit) {
        return examAttempts.get(unit);
    }
}
