package revision;

class One
{
	int x = 10;
	static int y = 20;
	
	public void m1()
	{
		System.out.println("instance variable "+x);
		System.out.println("static variable "+y);
		m2();
	}
	
	public static void m2()
	{
//		System.out.println("instance variable "+x);error
		System.out.println("static variable "+y);
//		m1();error
	}
}

public class StaticMethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		One obj = new One();
		obj.m1();
		System.out.println(obj.x);
		System.out.println(obj.y);
		
		One.m2();
		System.out.println(One.y);

	}

}
