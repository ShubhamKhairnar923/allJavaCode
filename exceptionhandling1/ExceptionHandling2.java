package exceptionhandling1;

public class ExceptionHandling2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println("hello");
		}catch(ArithmeticException e)
		{
			System.out.println("exception handled inside catch block");
			System.out.println(e);
		}
	}

}
