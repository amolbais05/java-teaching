package solid.b.O.correct;

public class PaymentProcessor
{
    void processPayment(PaymentMethod method)
    {
        method.pay();
    }
}