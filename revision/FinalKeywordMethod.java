package revision;

class X
{
	public final void m1()
	{
		System.out.println("Final method");
	}
	
	public void m2()
	{
		System.out.println("Instace method");
	}
}

class Y extends X
{
	public final void m1()
	{
		System.out.println("Final method");
	}
	
	public void m2()
	{
		System.out.println("Instace method");
	}
}

public class FinalKeywordMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
