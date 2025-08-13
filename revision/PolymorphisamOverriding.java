package revision;

class Animal
{
	public void makesound() {//method overide
		System.out.println("Animal makesound");
	}
}

class Dog extends Animal
{
	public void makesound() {
		System.out.println("Dog makesound");
	}
}

class Cat extends Animal
{
	public void makesound()
	{
		System.out.println("cat makesound");
	}
}

public class PolymorphisamOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Animal obj = new Cat();
		Animal obj1 = new Dog();
		
		obj.makesound();
		obj1.makesound();

	}

}
