package multi.threading;

public class MutliThreading extends Thread
{
    @Override
    public void run()
    {
        for (int i = 1; i <= 5; i++)
        {
            System.out.println(
                Thread.currentThread().getName() + " : " + i
            );
        }
    }
}

class Main
{
    public static void main(String[] args) throws InterruptedException
    {
        MutliThreading t1 = new MutliThreading();
        MutliThreading t2 = new MutliThreading();

        t1.setName("Download-Thread");
        t2.setName("Upload-Thread");

        System.out.println("State : " + t1.getState());

        //t1.setPriority(Thread.NORM_PRIORITY);

        t1.start();
       // t1.join();
        t2.start();
    }

}
