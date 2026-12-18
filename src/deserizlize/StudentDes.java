package deserizlize;

import oops.Student;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class StudentDes
{
    public static void main(String[] args)
    {
        try
        {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("student.ser"));
            Student student = (Student) objectInputStream.readObject();
            student.display();

        }
        catch (FileNotFoundException | ClassNotFoundException e)
        {
            System.out.println("File not exists "+ e.getMessage());
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }


    }
}
