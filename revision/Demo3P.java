package revision;

public class Demo3P {
	
	private static Demo3P demo3;
	
	private Demo3P()
	{
		
	}
	
	public static Demo3P getInstance()
	{
		if(demo3 == null)
		{
			demo3 = new Demo3P();
		}
		return demo3;
		
	}
	
	public void m1()
	{
		System.out.println("M1 method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo3P obj =  Demo3P.getInstance();
		obj.m1();
		
	}

}
