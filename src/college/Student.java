package college;

import java.util.List;

public class Student
{
    String studentName;
    int rollNo;
    List<Course> courses;

    void attendExam(String course)
    {
        System.out.println("Attending Exam for course : " + course);
    }
}