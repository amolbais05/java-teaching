package staticdemo;

public class Counter
{
    static int counter = 1;

    Counter()
    {
        counter++;
    }

    public static void main(String[] args)
    {
        System.out.println("counter = " + counter); // 1

        Counter counter1 = new Counter();
        Counter counter2 = new Counter();
        Counter counter3 = new Counter();
        Counter counter4 = new Counter();
        Counter counter5 = new Counter();

        System.out.println("counter = " + counter); // 8


    }
}
