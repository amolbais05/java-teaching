package solid.b.O.correct;

public class NetBankingPayment implements PaymentMethod
{
    @Override
    public void pay()
    {
        System.out.println("Paying using Net Banking");
    }
}
