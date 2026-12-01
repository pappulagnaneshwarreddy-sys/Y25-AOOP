package Case_Study_3_University_Course_Registration_System;

import java.util.List;

public final class RegularCourse extends Course implements Assessable, PrerequisiteCheckable {
    private final List<String> requiredPrereqs;

    public RegularCourse(String courseCode, String title, int credits, List<String> requiredPrereqs) {
        super(courseCode, title, credits);
        this.requiredPrereqs = requiredPrereqs != null ? List.copyOf(requiredPrereqs) : List.of();
    }

    @Override
    public boolean meetsPrerequisites(Student student) {
        if (student == null) return false;
        return student.completedCourseCodes().containsAll(requiredPrereqs);
    }

    @Override
    public double calculateFinalScore(Student student) {
        return 85.0; // Midterm + Final Exam weightage
    }

    @Override
    public String getGradeLetter(double score) {
        return score >= 80.0 ? "A" : "B";
    }
}
