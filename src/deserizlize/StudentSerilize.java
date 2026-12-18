package deserizlize;

import oops.Student;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class StudentSerilize
{
    public static void main(String[] args)
    {
        Student student = new Student("Rishikesh", 101, 100, "Mumbai");

        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("student.ser")))
        {
            objectOutputStream.writeObject(student);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
