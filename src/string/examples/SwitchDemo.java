package string.examples;

public class SwitchDemo
{
    int m, n;


    static int m1(int x, int y)
    {
        if (x >= y)
        {
            return 100;
        }
        if (x == y)
        {
            return 200;
        }
        return 300;
    }


    public static void main(String[] args)
    {
        System.out.println(m1(100, 100));

    }


}
