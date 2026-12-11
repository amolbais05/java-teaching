package collecttion.demo;

import java.util.ArrayList;
import java.util.List;

public class ArrayLIstDemo {

    public static void main(String[] args)
    {
        List marks = new ArrayList();
        marks.add(10);
        marks.add(20);
        marks.add(20);
        marks.add(20);
        marks.add(60);
        marks.add(70);
        marks.add("fail");


        marks.remove(4);
        marks.add(1, 100);

        // traditional for loop
        for (int i = 0; i < marks.size(); i++)
        {
            System.out.println(marks.get(i));
        }

        // for each
        for (Object mark : marks)
        {
            System.out.println(mark);
        }

        // using lambda
        marks.forEach(mark -> System.out.println(mark));
        marks.forEach(System.out::println);

        System.out.println(marks.contains(90));
        System.out.println(marks.get(4));



    }
}
