package file.handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadFileUsingScanner
{
    public static void main(String[] args)
    {
        try (Scanner scanner = new Scanner(new FileReader("src/file/handling/students.txt")))
        {
            // FileReader reader = new FileReader("src/file/handling/students.txt");

            while (scanner.hasNextLine())
            {
                String line = scanner.nextLine();
                System.out.println(line);
            }
            // scanner.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
