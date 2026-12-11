package generics.demo;

public class GenericUnBoundDemo
{

    public static void display(Box<?> box)
    {
        System.out.println(box.getValue());
    }



    public static void main(String[] args)
    {
        Box<Integer> intBox = new Box<>();
        Box<String> stringBox = new Box<>();
        Box<Double> doubleBox = new Box<>();

        display(intBox);
        display(stringBox);
        display(doubleBox);

    }
}
