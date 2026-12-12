package doubts;

public class Point2D
{
    int x;
    int y;

    Point2D(int a, int b)
    {
        x = a;
        y = b;
    }

    Point2D()
    {
        // no-arg constructor
    }

    void display()
    {
        System.out.println("x - " + x + " y - " + y);
    }

    void twoD()
    {
        System.out.println("2D");
    }

    void hello()
    {
        System.out.println("Hello from 2D");
    }

}
