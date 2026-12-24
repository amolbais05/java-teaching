package solid.c.L.incorrect;

public class Penguin extends Bird
{
    @Override
    void fly()
    {
        throw new UnsupportedOperationException("Pengiun cannot fly");
    }
}
