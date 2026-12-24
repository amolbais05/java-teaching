package solid.c.L.incorrect;

public class Main
{
    public static void main(String[] args)
    {
        Bird bird = new Sparrow();
        bird.fly();

        Bird pengiun = new Penguin();
        pengiun.fly();
    }
}
