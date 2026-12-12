package doubts;

public class MethodOverridingTest
{
    public static void main(String[] args)
    {
        Point2D p = new Point2D(3, -4);
        p.display();
        //p.hello();

        Point3D q = new Point3D(23);
        q.display();
        //q.twoD();
        //q.threeD();
        q.hello();

        Point2D x = (Point2D) q; // casting to 2D
        x.display(); // overridden method will be called
        x.twoD(); // only Point2D specific method will be accessible

        Point2D point = new Point3D(20);
        point.hello();
    }
}
