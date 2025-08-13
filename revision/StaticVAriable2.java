package revision;

class Superclass
{
	public static void staticmethod()
	{
		System.out.println("super class static method");
	}
}

class Subclass extends Superclass
{
	public static void staticmethod()
	{
		System.out.println("sub class static method");
	}
}

public class StaticVAriable2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Superclass.staticmethod();
		Subclass.staticmethod();
		
		Superclass obj = new Subclass();
		obj.staticmethod();

	}

}
