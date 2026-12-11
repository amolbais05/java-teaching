package generics.demo;

public class StudentInfo<T, U>
{
    private T id;
    private U name;

    public StudentInfo(T id, U name)
    {
        this.id = id;
        this.name = name;
    }

    public T getId()
    {
        return id;
    }

    public U getName()
    {
        return name;
    }
}
