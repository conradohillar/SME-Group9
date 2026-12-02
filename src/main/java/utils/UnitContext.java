package utils;

import model.course.Course;
import model.course.DifficultyLevel;
import model.course.Unit;

// parameter object to locate a unit. Composed of course, difficulty level and unit.
// fix for the "data clump" + "long parameter list" bad code smells

public class UnitContext {
    Course course;
    DifficultyLevel difficultyLevel;
    Unit unit;

    public UnitContext(Course course, DifficultyLevel difficultyLevel, Unit unit) {
        this.course = course;
        this.difficultyLevel = difficultyLevel;
        this.unit = unit;
    }

    public Course getCourse() {
        return course;
    }

    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public Unit getUnit() {
        return unit;
    }

}
