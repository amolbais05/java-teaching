package collecttion.demo;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo
{
    public static void main(String[] args)
    {
        Queue<Float> queue = new LinkedList<>();

        queue.add(1.0f);
        queue.offer(2.0f);
        queue.offer(3.0f);
        queue.add(4.0f);

        System.out.println(queue);

        // peek
        System.out.println(queue.peek());

        // poll
        System.out.println(queue.poll());

        System.out.println(queue);

    }
}
