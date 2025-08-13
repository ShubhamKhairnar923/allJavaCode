package revision;

class A2
{
	private int x = 10;
	private int y = 20;
	
	private void m1()
	{
		System.out.println("M1 method");
	}
	
	public void m2()
	{
		System.out.println("M2 method");
		System.out.println("x= "+x);
		System.out.println("y= "+y);
		m1();
	}
}

public class PrivateKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A2 obj = new A2();
		obj.m2();

	}

}
