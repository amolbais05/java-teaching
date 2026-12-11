package collecttion.demo;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> animals = new LinkedList<>();

        animals.add("Dog");
        animals.add("Cat");
        animals.add("Cow");

        animals.addFirst("Bird");
        animals.addLast("Pig");

        System.out.println(animals);

        animals.removeFirst();
        animals.removeLast();

        System.out.println(animals);

    }

}
