package collecttion.demo;

import java.util.HashMap;
import java.util.Map;

public class MapDemo
{
    public static void main(String[] args)
    {
        HashMap students = new HashMap();

        // add
        students.put(101, "Ram");
        students.put(102, "Krishna");
        students.put(103, "Hari");
        students.put(104, "Shyam");
        students.put(105, "Some");
        students.put(null, "SomeRandom"); // only one null key allow
        students.put(1, null); // multiple null values
        students.put(2, null);
        students.put(3, null);

        students.put(101, "Ramchandra"); // value replace because of duplicate key


        // get
        System.out.println(students.get(101));
        System.out.println(students.get(103));

        // remove + size
        System.out.println(students.size());
        System.out.println(students.remove(102));
        System.out.println(students.size());

        // containsKey and containsValue
        System.out.println("Key 106 : "+ students.containsKey(106));
        System.out.println("Key 104 : "+ students.containsKey(104));

        System.out.println("Contain Ram : "+ students.containsValue("Ram"));
        System.out.println("Contain randomValue : "+ students.containsValue("randomValue"));

        // print values
        System.out.println(students.keySet()); // returns keys
        System.out.println(students.values()); // returns value
        System.out.println(students);

        // iterate HashMap
        for (Object rollNum : students.keySet())
        {
            System.out.println(
                rollNum + " : " + students.get(rollNum)
            );
        }

       /* for (Map.Entry entry : students.entrySet()) // TODO
        {

        }*/
    }
}
