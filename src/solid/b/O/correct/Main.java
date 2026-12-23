package solid.b.O.correct;

public class Main
{
    public static void main(String[] args)
    {
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        PaymentMethod payment = new UpiPayment();
        paymentProcessor.processPayment(payment); //

        payment = new CardPayment();
        paymentProcessor.processPayment(payment); //

    }
}
