package file.handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileUsingFileReader
{
    public static void main(String[] args)
    {
        try (
            FileReader reader = new FileReader("src/file/handling/students.txt");
        )
        {
            //FileReader reader = new FileReader("src/file/handling/students.txt");
            int ch;

            while ((ch = reader.read()) != -1)
            {
                System.out.print((char) ch);
            }
            // reader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
