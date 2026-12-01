package Case_Study_3_University_Course_Registration_System;

import java.util.List;

public class CourseSystemDemo {

    // Demonstrates exhaustive pattern matching with Java sealed classes
    public static String getGradingPolicy(Course course) {
        return switch (course) {
            case RegularCourse rc ->
                "Regular Course [" + rc.getCourseCode() + "]: 60% Exam, 40% Continuous Assessment.";
            case LabCourse lc -> "Lab Course [" + lc.getCourseCode() + "]: 100% Practical Evaluation across "
                    + lc.getLabStationCount() + " stations.";
            case ElectiveCourse ec -> "Elective [" + ec.getCourseCode() + "]: Interdisciplinary Grade Scale ("
                    + ec.getDepartmentCategory() + ").";
            case ResearchCourse rc -> "Research Course [" + rc.getCourseCode() + "]: Supervised by "
                    + rc.getFacultyAdvisor() + " (Thesis Defense).";
        };
    }

    public static void main(String[] args) {
        Student student = new Student("S101", "Alice Reddy", List.of("CS101", "CS102"));

        RegularCourse cs201 = new RegularCourse("CS201", "Data Structures", 4, List.of("CS101"));
        LabCourse cs201L = new LabCourse("CS201L", "Data Structures Lab", 2, 30);
        ElectiveCourse openElec = new ElectiveCourse("HUM301", "Philosophy of AI", 3, "Humanities");
        ResearchCourse capstone = new ResearchCourse("RES499", "Undergraduate Research", 6, "Dr. Rao");

        List<Course> courses = List.of(cs201, cs201L, openElec, capstone);

        System.out.println("=== 1. ENROLLMENT & EXHAUSTIVE SEALED PATTERN MATCHING ===");
        for (Course c : courses) {
            c.registerStudent(student);
            System.out.println(getGradingPolicy(c));
        }

        System.out.println("\n=== 2. ROLE INTERFACE: PREREQUISITE VERIFICATION ===");
        if (cs201.meetsPrerequisites(student)) {
            System.out.println("Student " + student.name() + " satisfies prerequisites for " + cs201.getTitle());
        }

        System.out.println("\n=== 3. ROLE INTERFACE: SEPARATE ASSESSMENT MODULE ===");
        List<Assessable> evaluableCourses = List.of(cs201, cs201L, openElec);
        for (Assessable evaluable : evaluableCourses) {
            double score = evaluable.calculateFinalScore(student);
            System.out.println("Final Score: " + score + " -> Grade: " + evaluable.getGradeLetter(score));
        }
    }
}
