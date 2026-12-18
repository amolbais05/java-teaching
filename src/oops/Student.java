package oops;

import java.io.Serializable;

public class Student implements Serializable
{
    // instance (object) variable
    public String name;
    public final int rollNumber;
    public transient double marks;
    public String city;

    // static variable -- class level
    public static String college = "ABC College";



    public Student(String name,  int rollNumber, double marks, String city)
    {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
        this.city = city;
    }

    public double getMarks()
    {
        return marks;
    }

    public void setMarks(double marks)
    {
        this.marks = marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("City: " + city);
    }
}
