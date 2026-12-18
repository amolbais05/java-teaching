package college;

import java.io.Serializable;
import java.util.List;

public class Student implements Serializable
{
    String studentName;
    int rollNo;
    List<Course> courses;

    void attendExam(String course)
    {
        System.out.println("Attending Exam for course : " + course);
    }
}