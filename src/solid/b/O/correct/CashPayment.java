package solid.b.O.correct;

public class CashPayment implements PaymentMethod
{
    @Override
    public void pay()
    {
        System.out.println("Paying using Cash");
    }
}
