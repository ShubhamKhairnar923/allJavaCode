package revision;


public class Demo3 {
	
	private static Demo3 demo3;
	
	private Demo3()
	{
		
	}
	
	public static Demo3 getInstance()
	{
		if(demo3 == null)
		{
			demo3 = new Demo3();
		}
		return demo3;
	}
	
	public void m1()
	{
		System.out.println("m1 method called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo3 obj = Demo3.getInstance();
		obj.m1();

	}

}
