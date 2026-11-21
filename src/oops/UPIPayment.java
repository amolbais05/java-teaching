package oops;

class UPIPayment implements Payment
{
    @Override
    public void pay()
    {
        System.out.println("UPI payment");
    }


    private String cardNumber;
    private double amount;

    public UPIPayment(String cardNumber, double amount)
    {
        this.cardNumber = maskCardNumber(cardNumber);
        this.amount = amount;
    }

    private String maskCardNumber(String cardNumber)
    {
        return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
    }

    public void processPayment()
    {
        System.out.println("Processing payment of $" + amount + " for card " + cardNumber);
    }
}
