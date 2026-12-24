package solid.c.L.correct;

public class Sparrow extends Bird implements Flyable
{
    @Override
    public void fly()
    {
        System.out.println("Sparrow is flying");
    }
}