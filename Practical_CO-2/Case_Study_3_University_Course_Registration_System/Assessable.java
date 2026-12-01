package Case_Study_3_University_Course_Registration_System;

public interface Assessable {
    double calculateFinalScore(Student student);
    String getGradeLetter(double score);
}
