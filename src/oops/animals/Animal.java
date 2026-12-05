package oops.animals;


abstract public class Animal {

	protected String testName;
	private String name;

	int age;


	public void eat(int quantity, String food)
	{
		System.out.println("Animal is eating "+ food +" of "+ quantity);
	}

	public void walk()
	{
		System.out.println("Now i am Walking");
	}

	public void run()
	{
		System.out.println("Now i am Running");
	}

	protected String getSpecies()
	{
		return "default species";
	}

	public final void sleep()
	{
		System.out.println("Zzzz");
	}

	 abstract public void sound();


}
