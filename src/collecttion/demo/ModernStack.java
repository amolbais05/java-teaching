package collecttion.demo;

import java.util.ArrayDeque;
import java.util.Deque;

public class ModernStack
{
    public static void main(String[] args)
    {
        Deque<String> stack = new ArrayDeque<>();

        // 1. Push elements onto the top of the stack
        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        // 2. Peek at the top element without removing it
        System.out.println("Top element: " + stack.peek()); // Output: Third

        // 3. Pop elements off the top of the stack
        System.out.println("Popped: " + stack.pop());       // Output: Third
        System.out.println("Popped: " + stack.pop());       // Output: Second

        // 4. Check if the stack is empty
        System.out.println("Is empty? " + stack.isEmpty()); // Output: false

    }
}
