package collecttion.demo;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo
{
    public static void main(String[] args)
    {
        Set<String> set = new HashSet<>();

        set.add("Dog");
        set.add("Cat");
        set.add("Cow");
        set.add("Bird");
        set.add("Pig");
        set.add("Cow");
        set.add("Dog");

        System.out.println(set.size());

        set.forEach(System.out::println);




    }
}
