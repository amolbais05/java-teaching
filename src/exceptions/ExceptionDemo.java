package exceptions;

import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo
{
    public static void main(String[] args)
    {
        System.out.println("Program Started");
        int[] numbers = {10, 20, 30};
        try
        {
            System.out.println("Statement 1");
            int number = numbers[1];
            int result = number / 0;
            System.out.println("Statement 2");

            int input = Integer.parseInt("rishi");

            System.out.println("Statement 3");
        }
        catch (ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Catch block : "+ e.getMessage());
        }

    }

    private void readFile()
    {
        FileReader reader = null;
        try
        {
            reader = new FileReader("data.txt");
            // Read
        }
        catch (IOException e)
        {
            System.out.println("File operation failed");
        }
        finally
        {
            if  (reader != null)
            {
                try
                {
                    reader.close();
                }
                catch (IOException e)
                {
                    System.out.println("Close file operation failed");
                }
            }

        }

    }


}
