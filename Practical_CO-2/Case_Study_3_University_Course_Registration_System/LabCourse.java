package Case_Study_3_University_Course_Registration_System;

public final class LabCourse extends Course implements Assessable {
    private final int labStationCount;

    public LabCourse(String courseCode, String title, int credits, int labStationCount) {
        super(courseCode, title, credits);
        if (labStationCount <= 0) throw new IllegalArgumentException("Lab stations must be greater than zero");
        this.labStationCount = labStationCount;
    }

    public int getLabStationCount() { return labStationCount; }

    @Override
    public double calculateFinalScore(Student student) {
        return 92.5; // Continuous evaluation + Practical exam
    }

    @Override
    public String getGradeLetter(double score) {
        return score >= 90.0 ? "O" : "A+";
    }
}
