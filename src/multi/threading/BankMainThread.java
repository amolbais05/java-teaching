package multi.threading;

import oops.BankAccount;

public class BankMainThread
{
    public static void main(String[] args)
    {
        BankAccount account = new BankAccount("Amol Bais");
        account.setBalance(10000);

        Thread t1 = new Thread(
            () -> account.withdraw(7000), "Thread-1"
        );

        Thread t2 = new Thread(
            () -> account.withdraw(5000), "Thread-2"
        );

        t1.start();
        t2.start();

    }
}
