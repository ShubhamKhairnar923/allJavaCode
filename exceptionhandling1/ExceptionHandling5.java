package exceptionhandling1;

public class ExceptionHandling5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = new int[2];
		System.out.println("out of try");
		try
		{
			System.out.println("Access invalid element"+a[3]);
		}
		catch(ArrayIndexOutOfBoundsException aa)
		{
			System.out.println("exception handled");
		}
		finally
		{
			System.out.println("finally is always executed.");
		}

	}

}
