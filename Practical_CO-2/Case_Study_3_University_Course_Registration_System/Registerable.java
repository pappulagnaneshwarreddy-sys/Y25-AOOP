package Case_Study_3_University_Course_Registration_System;

public interface Registerable {
    void registerStudent(Student student);
    void dropStudent(Student student);
    int getEnrolledCount();
}
