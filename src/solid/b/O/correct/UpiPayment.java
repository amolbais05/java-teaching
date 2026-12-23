package solid.b.O.correct;

public class UpiPayment implements PaymentMethod
{
    @Override
    public void pay()
    {
        System.out.println("Paying using UPI");
    }
}