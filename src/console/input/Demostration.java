package console.input;

import java.util.Scanner;

public class Demostration
{
    public static void main(String args[])
    {

        System.out.print("Enter the radius: ");

        Scanner sc = new Scanner(System.in);

        double radius = sc.nextDouble();
        double area = 3.14159 * radius * radius;

        System.out.println("Area is: " + area);
    }
}
