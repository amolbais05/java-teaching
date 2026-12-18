package multi.threading;

public class ThreadUsingThreadClass extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Thread is running");;
    }

    public static void main(String[] args)
    {
        ThreadUsingThreadClass t1 = new ThreadUsingThreadClass();

        t1.start();
    }
}