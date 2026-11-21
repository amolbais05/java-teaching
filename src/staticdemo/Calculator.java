package staticdemo;

public class Calculator
{
    static String calculatorName = "My Calculator";

    // static method
    static int add(int a, int b)
    {
        String s = "temp";
        System.out.println(calculatorName);
        return a + b;
    }

    // non static method
    int subtraction(int a, int b)
    {
        String s = "temp";

        add(a, b);

        System.out.println(calculatorName);
        return a - b;
    }
}
