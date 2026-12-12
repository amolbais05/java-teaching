package doubts;

public class Point3D extends Point2D
{
    int z;

    Point3D(int c)
    {
        z = c;
    }

    @Override
    void display()
    {
        System.out.println("x - " + x + " y - " + y + " z - " + z);
    }

    void threeD()
    {
        System.out.println("3D");
    }

    @Override
    void hello()
    {
        System.out.println("Hello from 3D");
    }

}
