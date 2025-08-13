package revision;

interface A6
{
	void m1();
	
	default void m2()
	{
		System.out.println("This is default method");
		m4();
	}
	
	static void m3()
	{
		System.out.println("This is static method");
	}
	
	private void m4()
	{
		System.out.println("This is private method");
	}
}

class B5 implements A6
{
	public void m1()
	{
		System.out.println("This is m1 method");
	}
}
public class Interface3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A6 obj = new B5();
		obj.m1();
		obj.m2();
		A6.m3();

	}

}
