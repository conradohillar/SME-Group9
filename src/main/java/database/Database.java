
package database;

import model.course.Course;
import model.user.Student;

import java.util.*;

public class Database {

    private static Database instance;

    private Database() {}

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    // database "tables" ------------------------------------------------------------------------

    private final Set<Student> students = new HashSet<>();

    private final Set<Course> courses = new HashSet<>() ;

    // student methods ------------------------------------------------------------------------

    public void addStudent(Student student) {
        if (getStudent(student.getUsername()) != null) {
            throw new IllegalArgumentException("Student with provided username already exists.");
        }
        students.add(student);
    }

    public void removeStudent(String username) {
        Student student = getStudent(username);
        if (student == null) {
            return;
        }
        students.remove(student);
    }

    public Student getStudent(String username) {
        for (Student student : students) {
            if (student.getUsername().equals(username)) {
                return student;
            }
        }
        return null;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    // course related methods ------------------------------------------------------------------------

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }
}
