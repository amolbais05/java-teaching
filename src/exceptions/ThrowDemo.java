package exceptions;

public class ThrowDemo
{

    public static void main(String[] args)
    {
       isValidAge(8);
    }

    private static void isValidAge(int age)
    {
        if (age < 18)
        {
            throw new IllegalArgumentException("Age must be greater than 18");
        }
        System.out.println("you are adult");

    }
}
