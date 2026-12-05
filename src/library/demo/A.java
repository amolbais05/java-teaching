package library.demo;

public class A
{
    void m()
    {
        System.out.println("Hello M");
    }

    void  n()
    {
        System.out.println("Hello N");
        this.m();
    }
   public A()
    {
        System.out.println("Now in default constructor");
        new A("a", "b");
    }
    A(String a, String b)
    {
        this();
    }
   /* A(String a)
    {
        this("first value", "some second value");
    }*/

}

class Demo
{
    public static void main(String[] args)
    {
        A a = new A();
        a.n();
    }
}
