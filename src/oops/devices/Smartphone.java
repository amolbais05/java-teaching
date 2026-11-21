package oops.devices;

public class Smartphone extends Device implements InternetConnectable
{
    Smartphone(String brand)
    {
        super(brand);
    }

    @Override
    void turnOn()
    {
        System.out.println("Smartphone is turning on");
    }

    @Override
    public void connectToInternet()
    {
        System.out.println("Smartphone is connecting to internet");
    }
}
