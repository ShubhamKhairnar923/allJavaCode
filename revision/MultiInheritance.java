package revision;

//we declared method which do not have immplementation
interface A1 //we declared method which does not body
{
	void methodA();
}

interface B1
{
	void methdoB();
}

class C implements A1,B1
{
	public void methodA()
	{
		System.out.println("Method A");
	}
	
	public void methodB()
	{
		System.out.println("Method B");
	}
}

class D extends C
{
	int d = 200;
	public void methodD()
	{
		System.out.println("Method D");
	}
}

public class MultiInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		D c = new D();
		c.methodA();
		c.methodB();
		c.methodD();
		System.out.println(c.d);

	}

}
