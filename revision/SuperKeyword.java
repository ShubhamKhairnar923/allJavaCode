package revision;

class Animal1
{
	public void eat()
	{
		System.out.println("Eating...");
	}
}

class Dog1 extends Animal1
{
	public void eat()
	{
		System.out.println("Eating Bread...");
	}
	
	public void bark()
	{
		System.out.println("Barking...");
	}
	
	public void work()
	{
		eat();
		super.eat();
		bark();	
	}
}

public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog1 a = new Dog1();
		a.work();

	}

}
