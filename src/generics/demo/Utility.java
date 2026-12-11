package generics.demo;

public class Utility
{
    public <T> void display(T value)
    {
        System.out.println(value);
    }

    public <T> T getValue(T value)
    {
        return value;
    }

    public <T extends Number> double add(T a, T b)
    {
        return a.doubleValue() + b.doubleValue();
    }

    public void compare(Box<? extends Number> a, Box<? extends Number> b)
    {

    }


    public static void main(String[] args)
    {
        Utility utility = new Utility();

        utility.display(100);
        utility.display("Hello Rishikesh");
        utility.display(10.5);
        utility.display(true);

        String value = utility.getValue("Some random value");
        Integer intValue = utility.getValue(100);
        Double doubleValue = utility.getValue(100.50);
        Boolean booleanValue = utility.getValue(false);

        System.out.println(utility.add(2, 2));
        System.out.println(utility.add(10, 20));
        System.out.println(utility.add(10.5, 20.5));

    }

}
