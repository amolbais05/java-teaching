package multi.threading;

public class ThreadUsingRunnable implements Runnable
{

    @Override
    public void run()
    {
        System.out.println("Runnable thread is running");
    }

    public static void main(String[] args)
    {
        ThreadUsingRunnable task = new ThreadUsingRunnable();

        Thread t1 = new Thread(task); // Difference

        t1.start();
    }
}