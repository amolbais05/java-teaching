package oops;

public class BankAccount
{
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountHolderName)
    {
        this.accountHolderName = accountHolderName;
        this.balance = 0;
    }

    public synchronized void withdraw(double amount)
    {
        if (amount <= 0)
        {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }

        if  (balance >= amount)
        {
            System.out.println(Thread.currentThread().getName() + " is withdrawing "+ amount);

            try
            {
                Thread.sleep(2000);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                return;
            }
            balance = balance - amount;
            System.out.println("Remaining balance for " + Thread.currentThread().getName() + " : "+balance);
        }
        else
        {
            System.out.println("Insuffiecient balance "+ Thread.currentThread().getName());
        }


    }

    public void deposit(double amount)
    {
        if  (amount <= 0)
        {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        balance = balance + amount;
    }

    // Balance getters/setter
    public double getBalance()
    {
        return balance;
    }

    // AccountHolderName getters/setters
    public String getAccountHolderName()
    {
        return accountHolderName;
    }

    public void setBalance(double balance)
    {
        this.balance = balance;
    }



}
