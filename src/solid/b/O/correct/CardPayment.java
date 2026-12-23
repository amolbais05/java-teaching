package solid.b.O.correct;

public class CardPayment implements PaymentMethod
{
    @Override
    public void pay()
    {
        System.out.println("Paying using Card");
    }
}
