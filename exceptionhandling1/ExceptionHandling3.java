package exceptionhandling1;

public class ExceptionHandling3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
//			Integer i = new Integer("abc");
//			i.intValue();
			int i = Integer.parseInt("xyz");
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		catch(NumberFormatException n)
		{
			System.out.println(n);
		}

	}

}
