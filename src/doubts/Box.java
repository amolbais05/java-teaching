package doubts;

public class Box
{
    double w;
    double h;
    double d;

    Box(double w, double h, double d)
    {
        this.w = w;
        this.h = h;
        this.d = d;
    }


}

class BoxWeight extends Box
{
    double weight; // weight of box

    // constructor when all parameters are specified
    BoxWeight(double w, double h, double d, double m)
    {
        super(w, h, d); // call superclass constructor
        weight = m;
    }
}

class Shipment extends BoxWeight
{
    double cost;

    // constructor when all parameters are specified
    Shipment(double w, double h, double d, double m, double c)
    {
        super(w, h, d, m); // call superclass constructor
        cost = c;
    }
}