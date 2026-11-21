package oops.devices;

public class Main
{
    public static void main(String[] args)
    {
        Smartphone phone = new Smartphone("Samsung");

        phone.displayBrand();
        phone.turnOn();
        phone.connectToInternet();
    }
}
