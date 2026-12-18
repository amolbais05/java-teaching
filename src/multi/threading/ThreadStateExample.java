package multi.threading;

public class ThreadStateExample
{
    public static void main(String[] args) throws InterruptedException
    {
        Thread t1 = new Thread(() -> {
            try
            {
                Thread.sleep(2000);
            }
            catch (InterruptedException e)
            {
                System.out.println("Interrupted");
            }
        });

        // Before starting
        System.out.println(t1.getState());

        t1.start();

        // After starting
        System.out.println(t1.getState());

        Thread.sleep(500);

        // state while sleeping
        System.out.println(t1.getState());

        t1.join();

        // after completion
        System.out.println(t1.getState());
    }
}
