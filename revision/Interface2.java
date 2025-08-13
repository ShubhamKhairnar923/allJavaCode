package revision;

interface AA1
{
	void m1();
}

interface BB1
{
	void m2();
}

interface CC1 extends AA1,BB1
{
	void m3();
}

class DD1 implements CC1
{
	public void m1()
	{
		System.out.println("m1 method");
	}
	public void m2()
	{
		System.out.println("m2 method");
	}
	public void m3()
	{
		System.out.println("m3 method");
	}
}
public class Interface2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CC1 r = new DD1();
		r.m1();
		r.m2();
		r.m3();

	}

}
