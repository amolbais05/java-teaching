package exceptions;

public class FianllyDemo
{
    public static void main(String[] args)
    {
        System.out.println(testFinally());
        try
        {
            int result = 10 / 2;
            System.out.println(result);
        }
        finally
        {
            System.out.println("Finally block executed");
        }
    }

    private static int testFinally()
    {
        try
        {
            return 1;
        }
        catch (Exception e)
        {
            return 2;
        }
        finally
        {
            return 3;
        }
    }


}
