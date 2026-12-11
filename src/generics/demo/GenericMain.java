package generics.demo;

import collecttion.demo.TriplePair;

public class GenericMain
{
    public static void main(String[] args)
    {
        IntegerBox box = new IntegerBox();
        box.setValue(100);
        int result = box.getValue();
        System.out.println(result);

        StringBox box1 = new StringBox();
        box1.setValue("Hello");
        String result1 = box1.getValue();
        System.out.println(result1);

        /*Box objectBox = new Box();
        objectBox.setValue(200);
        Integer objectResult = (Integer) objectBox.getValue();
        System.out.println(objectResult);

        objectBox.setValue("Hello from box");
        String strResult = (String) objectBox.getValue(); // less safe
        System.out.println(strResult);*/

        Box<Integer> genricBox = new Box<>();
        genricBox.setValue(300); // valid
        Integer result2 = genricBox.getValue();
        System.out.println(result2);

        Box<String> stringBox  = new Box<>();
        stringBox.setValue("Hello from generic box");
        String result3 = stringBox.getValue();
        System.out.println(result3);

        StudentInfo<Integer, String> studentInfo = new StudentInfo<>(101, "Rishikesh");
        System.out.println(studentInfo.getId());
        System.out.println(studentInfo.getName());


        TriplePair<Integer, String, String> triplePair = new TriplePair<>();
        triplePair.setFirst(10);
        triplePair.setSecond("Rishikesh");
        triplePair.setThird("Roy");


    }
}
