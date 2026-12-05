package library.demo;

import staticdemo.Circle;
import java.math.BigDecimal;
import java.util.LinkedList;

public class NumberDemo
{
    String name;
    int age;

    double x;
    double y;
    double r;

    NumberDemo()
    {

    }

    public NumberDemo(NumberDemo demo)
    {
        this(demo.x, demo.y, demo.r);
    }

    public NumberDemo(double x, double y, double r)
    {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public NumberDemo(double r)
    {
        this(0.0, 0.0, r);
    }

    public NumberDemo(int x, int y, int r)
    {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public NumberDemo(String x, String y, String r)
    {
        //
    }

    void setData(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    void display()
    {
        System.out.println(name+" "+age);
    }

    void show()
    {
        this.display();
    }

    public static void main(String[] args)
    {
        BigDecimal bigDecimal = new BigDecimal(100.89);
        System.out.println(bigDecimal.abs());

        NumberDemo  numberDemo = new NumberDemo();
        numberDemo.setData("someName", 10);
        numberDemo.display();
        numberDemo.show();

        NumberDemo numberDemo1 = new NumberDemo("1", "2", "3.3");

    }
}
