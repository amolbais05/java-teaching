package doubts;

public class Demostration_716 extends A
{

    public void msg()
    {
        System.out.println("Class Main: Welcome!");
    }

    @Override
    public void msg1()
    {// If modifire is set to default it cannot overide.
        System.out.println("Ovorriding public method!");
    }

    void msg2()
    {
        System.out.println("Overriding private method");
    }

    // If modifire is set to private it can be overidden.
    public void msg3()
    {
        System.out.println("Overriding protected method!");
    }

    @Override
    void msg4()
    {
        System.out.println("Override default");
    }

    public static void main(String args[])
    {
        Demostration_716 obj = new Demostration_716();
        obj.msg();
//obj.msgl();
//obj.msg2();
//obj.msg3();
    }


}
