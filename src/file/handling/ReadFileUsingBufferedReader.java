package file.handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileUsingBufferedReader
{
    public static void main(String[] args)
    {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("src/file/handling/students.txt")))
        {
            // FileReader reader = new FileReader("src/file/handling/students.txt");

            String line;

            while ((line = bufferedReader.readLine()) != null)
            {
                System.out.println(line);
            }
            //bufferedReader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();

        }
    }
}

