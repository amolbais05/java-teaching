public class Employee
{
    private int empId;
    public String employeeName;
    protected double salary;

    public void display()
    {
        // same class
        System.out.println(empId);
        System.out.println(employeeName);
        System.out.println(salary);
    }
}
