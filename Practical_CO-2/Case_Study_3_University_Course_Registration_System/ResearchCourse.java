package Case_Study_3_University_Course_Registration_System;

public final class ResearchCourse extends Course {
    private final String facultyAdvisor;

    public ResearchCourse(String courseCode, String title, int credits, String facultyAdvisor) {
        super(courseCode, title, credits);
        this.facultyAdvisor = facultyAdvisor;
    }

    public String getFacultyAdvisor() { return facultyAdvisor; }
    // Research courses are evaluated via thesis defense rather than the standard Assessable interface
}
