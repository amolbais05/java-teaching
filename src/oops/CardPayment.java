package oops;

public class CardPayment implements Payment
{
    public void pay()
    {
        cleanup();
        System.out.println("Payment card");
    }
}
