package collecttion.demo;

import java.util.PriorityQueue;

public class PriorityQueueDemo
{
    public static void main(String[] args)
    {
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        queue.add(50);
        queue.add(10);
        queue.add(30);
        queue.add(20);

        System.out.println(queue.peek());
        System.out.println(queue);

        PriorityQueue<String> stringQueue = new PriorityQueue<>();

        stringQueue.add("Ram");
        stringQueue.add("Shyam");
        stringQueue.add("Amit");
        stringQueue.add("Peter");

        System.out.println(stringQueue);

    }
}
