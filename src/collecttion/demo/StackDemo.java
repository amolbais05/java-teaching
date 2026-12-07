package collecttion.demo;

import java.util.Stack;

public class StackDemo
{
    public static void main(String[] args)
    {
        Stack myStack = new Stack();

        myStack.push(10);
        myStack.push(30);
        myStack.push(50);
        myStack.push(60);
        myStack.push(10);
        myStack.push(30);
        myStack.push(40);

        System.out.println("Size :  " + myStack.size());
        System.out.println("Capacity : " + myStack.capacity());

        System.out.println("Top Element : " + myStack.peek());

        System.out.println("POP : " + myStack.pop());
        System.out.println("Size :  " + myStack.size());

        System.out.println("Is EMpty : " + myStack.empty());

        System.out.println(myStack.search(40));

        // loop
        for (Object i : myStack) // TODO
        {
            System.out.println(i);
        }

    }
}
