package file.handling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile
{
    public static void main(String[] args)
    {
        try (FileWriter writer = new FileWriter("src/file/handling/student_write.txt", true))
        {
            writer.write("Name : Rahul\n");
            writer.write("Age : 25\n");
            writer.write("Hobby : Playing\n");
            writer.write("Add : India\n");


            writer.write("Name : Sima\n");
            writer.write("Age : 30\n");
            writer.write("Hobby : Cooking\n");
            writer.write("Add : UK\n");
            writer.write("=====================\n\n");

         //   writer.close();

            System.out.println("Data written successfully");

        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
