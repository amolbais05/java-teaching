package innerclass;

import innerclass.Car.Engine;

public class InnerClassMain
{
    public static void main(String[] args)
    {
        Car carObject1 = new Car(); // <-- outer class
        Car carObject2 = new Car(); // <-- outer class

        Car.Engine engineObject1 = carObject1.new Engine();
        Car.Engine engineObject2 = carObject2.new Engine();
        engineObject2.display();


    }
}
