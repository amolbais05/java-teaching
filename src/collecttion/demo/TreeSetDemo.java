package collecttion.demo;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args)
    {
        TreeSet<String> treeSet = new TreeSet();

        treeSet.add("Bird");
        treeSet.add("Pig");
        treeSet.add("Cow");
        treeSet.add("Girraf");
        treeSet.add("Dog");
        treeSet.add("Cat");
        treeSet.add("Cow");
        treeSet.add("Dog");
        treeSet.add("Fish");
        treeSet.add("Cow");
        treeSet.add("Horse");
        treeSet.add("Elephant");

        System.out.println(treeSet);

        System.out.println(treeSet.headSet("Elephant"));
        System.out.println(treeSet.tailSet("Elephant"));

    }
}
