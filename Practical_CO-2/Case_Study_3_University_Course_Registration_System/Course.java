package Case_Study_3_University_Course_Registration_System;

import java.util.HashSet;
import java.util.Set;

/**
 * Sealed abstract class establishing a closed contract for university course types.
 */
public abstract sealed class Course implements Registerable 
    permits RegularCourse, LabCourse, ElectiveCourse, ResearchCourse {

    private final String courseCode;
    private final String title;
    private final int credits;
    protected final Set<Student> enrolledStudents = new HashSet<>();

    public Course(String courseCode, String title, int credits) {
        if (courseCode == null || courseCode.isBlank()) throw new IllegalArgumentException("Course code required");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Course title required");
        if (credits <= 0) throw new IllegalArgumentException("Credits must be greater than zero");
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
    }

    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }

    @Override
    public synchronized void registerStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null");
        enrolledStudents.add(student);
    }

    @Override
    public synchronized void dropStudent(Student student) {
        enrolledStudents.remove(student);
    }

    @Override
    public synchronized int getEnrolledCount() {
        return enrolledStudents.size();
    }
}
