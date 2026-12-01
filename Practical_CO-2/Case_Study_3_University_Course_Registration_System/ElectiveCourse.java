package Case_Study_3_University_Course_Registration_System;

public final class ElectiveCourse extends Course implements Assessable {
    private final String departmentCategory;

    public ElectiveCourse(String courseCode, String title, int credits, String departmentCategory) {
        super(courseCode, title, credits);
        this.departmentCategory = departmentCategory;
    }

    public String getDepartmentCategory() { return departmentCategory; }

    @Override
    public double calculateFinalScore(Student student) {
        return 88.0; // Project + Peer assessment
    }

    @Override
    public String getGradeLetter(double score) {
        return score >= 75.0 ? "Pass" : "Fail";
    }
}
