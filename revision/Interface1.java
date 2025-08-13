package revision;

interface One1
{
	void m1();
}

interface Two extends One1
{
	void m2();
}

class Three implements Two
{
	public void m1()
	{
		System.out.println("m1 method");
	}
	
	public void m2()
	{
		System.out.println("m2 method");
	}
}
public class Interface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Two r = new Three();
		r.m1();
		r.m2();

	}

}
