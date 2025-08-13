package exceptionhandling1;

public class ExceptionHandling6 {
	
	static void avg()
	{
		try
		
		{
			System.out.println("hello");
			throw new ArithmeticException("demo");
		}
		catch(ArithmeticException e)
		{
//			System.out.println("Exception caught");
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		avg();

	}

}
