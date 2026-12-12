package file.handling;

import java.io.File;
import java.io.IOException;

public class DirectoryCreation
{
    public static void main(String[] args)
    {
        File file = new File("src/file/handling/zero/one/two/three");

        if (file.mkdirs())
        {
            System.out.println("Directory created");
        }
        else
        {
            System.out.println("Directory exists");
        }

        System.out.println("Name          : "+ file.getName());
        System.out.println("Absoulte Path : "+ file.getAbsolutePath());
        System.out.println("Path          : "+ file.getPath());
        System.out.println("Is file       : "+ file.isFile());
        System.out.println("Is Directory  : "+ file.isDirectory());
        System.out.println("Length        : "+ file.length());

    }
}
