package oops;

public interface Payment
{
   String name = "Some Name";

    void pay();

   default void cleanup()
   {
       System.out.println("Payment cleanup");
   }
}
