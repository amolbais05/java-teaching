package solid.a.S.correct;

public class StudentRepository
{
    void save(MyStudent myStudent)
    {
        System.out.println("Saving student to db");
    }

    // Below are extra methods
    void delete(MyStudent myStudent)
    {
        System.out.println("Deleting student");
    }

    void update(MyStudent myStudent)
    {
        System.out.println("Updating student");
    }
}
