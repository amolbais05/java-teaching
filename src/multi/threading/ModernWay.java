package multi.threading;

public class ModernWay
{
    public static void main(String[] args)
    {
        Runnable task = () ->
        {
            System.out.println("Hello from thread");
        };

        Thread t1 = new Thread(task);
        t1.start();
    }
}
