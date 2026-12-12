package file.handling;

import java.io.File;
import java.io.IOException;

public class FileCreation
{
    public static void main(String[] args)
    {
        File file = new File("src/file/handling/students.txt");

        try
        {
            if (file.createNewFile())
            {
                System.out.println("File created");
            }
            else
            {
                System.out.println("File already exists");
            }

            System.out.println("Name          : "+ file.getName());
            System.out.println("Absoulte Path : "+ file.getAbsolutePath());
            System.out.println("Path          : "+ file.getPath());
            System.out.println("Is file       : "+ file.isFile());
            System.out.println("Is Directory  : "+ file.isDirectory());
            System.out.println("Length        : "+ file.length());

        }
        catch (IOException e)
        {
            System.out.println("An exception occured " + e.getMessage());
        }


    }
}
