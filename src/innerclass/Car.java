package innerclass;

public class Car
{
    private String name = "BMW";

    void drive()
    {
        System.out.println("Car is Driving");
    }

    class Engine
    {
        String name = "Petrol Engine";

        void start()
        {
            System.out.println("Starting " + name);
        }

        void display()
        {
            System.out.println(name);        // Petrol Engine
            System.out.println(this.name);  // Petrol Engine
            System.out.println(Car.this.name); // BMW
        }
    }

}