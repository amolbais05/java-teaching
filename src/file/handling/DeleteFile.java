package file.handling;

import java.io.File;

public class DeleteFile
{
    public static void main(String[] args)
    {
        File file = new File("src/file/handling/students.txt");
        if (file.delete())
        {
            System.out.println("File deleted successfully");
        }
        else
        {
            System.out.println("File not deleted");
        }
    }
}
