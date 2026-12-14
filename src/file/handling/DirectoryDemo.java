package file.handling;

import java.io.File;

public class DirectoryDemo
{
    public static void main(String[] args)
    {
        File folder = new File(".");

        if (folder.exists() && folder.isDirectory())
        {
            File[] files = folder.listFiles();

            for (File file : files)
            {
                System.out.println(file);
            }
        }

    }
}
