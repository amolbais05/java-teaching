package collecttion.demo;

import java.util.Stack;

public class StackDemo
{
    public static void main(String[] args)
    {
        Stack<Double> myStack = new Stack<Double>();

        myStack.push(10.0);
        myStack.push(30.0);
        myStack.push(50.55);
        myStack.push(60.45);
        myStack.push(10.10);
        myStack.push(30.20);
        myStack.push(40.10);

        System.out.println("Size :  " + myStack.size());
        System.out.println("Capacity : " + myStack.capacity());

        System.out.println("Top Element : " + myStack.peek());

        System.out.println("POP : " + myStack.pop());
        System.out.println("Size :  " + myStack.size());

        System.out.println("Is EMpty : " + myStack.empty());

        System.out.println(myStack.search(40));

        // loop
        for (Double item : myStack)
        {
            System.out.println(item);
        }

    }
}
