package collecttion.demo;

public class TriplePair<K, V, U>
{
    private K first;
    private V second;
    private U third;

    public TriplePair()
    {
        // Default
    }

    public TriplePair(K first, V second, U third)
    {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public K getFirst()
    {
        return first;
    }

    public void setFirst(K first)
    {
        this.first = first;
    }

    public V getSecond()
    {
        return second;
    }

    public void setSecond(V second)
    {
        this.second = second;
    }

    public U getThird()
    {
        return third;
    }

    public void setThird(U third)
    {
        this.third = third;
    }


}
