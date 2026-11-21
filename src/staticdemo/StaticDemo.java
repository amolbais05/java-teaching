package staticdemo;

import oops.Student;
import java.util.Date;

public class StaticDemo
{
    // static block
    static
    {
        String a = "AAA";
        int b = 234;
        System.out.println("Static block");
    }

    {
        System.out.println("Initialization block");
    }

    public StaticDemo()
    {
        System.out.println("Contructor block");
    }


    public static void main(String[] args)
    {
        StaticDemo staticDemo = new StaticDemo();

        Student student = new Student("rishi,", 1, 100, "Mumbai");
        Student student2 = new Student("rishi,", 1, 100, "Mumbai");

        double mark = student2.getMarks();
        // accessing via class
       // System.out.println(Student.college);

        // access via object -- Not preffered*/

        System.out.println(student.college);
        System.out.println(student2.college);

        System.out.println(Student.college); // correct way


        // static method
        int sum = Calculator.add(1, 2);

        Calculator calculator = new Calculator();
        int sub = calculator.subtraction(3,2);

        Calculator.add(1,3);

        Student.college = "XYZ college";


        double radius = 5;

        double area = radius * radius * Circle.PI;

        int max = Integer.MAX_VALUE;


    }

    private void testMethod()
    {
        Calculator.add(1,2);
    }

}
