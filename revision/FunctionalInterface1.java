package revision;
@FunctionalInterface

interface A3
{
	 void m1();
}

class B3 implements A3
{
	public void m1()
	{
		System.out.println("m1 method");
	}
}

public class FunctionalInterface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A3 r = new B3();
		r.m1();

	}

}
