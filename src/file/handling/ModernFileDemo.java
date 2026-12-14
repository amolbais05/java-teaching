package file.handling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModernFileDemo
{
    public static void main(String[] args) throws IOException
    {
        Path path = Path.of("src/file/handling/students.txt");
        Files.writeString(path, "Hello");
        String content = Files.readString(path);
        System.out.println(content);
    }
}