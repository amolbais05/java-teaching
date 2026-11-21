package oops.devices;

abstract class Device
{
    String brand;

    Device(String brand)
    {
        this.brand = brand;
    }

    void displayBrand()
    {
        System.out.println("Brand: " + brand);
    }

    abstract void turnOn();
}
