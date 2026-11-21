package oops;

import arrays.ObjectArray;

public class Main
{
    public static void main(String[] args)
    {
        UPIPayment payment = new UPIPayment("1234567812345678", 250.00);
        payment.processPayment();

        BankAccount bankAccount = new BankAccount("1234567812345678");
        bankAccount.getAccountHolderName();


    }
}