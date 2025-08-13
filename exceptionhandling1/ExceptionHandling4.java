package exceptionhandling1;

public class ExceptionHandling4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			int arr[] = {1,2};//0 1
			arr[2]=3/0;
		}catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("exception caught");
		}
		catch(ArithmeticException e)
		{
			System.out.println("inside Arithmetic exception block");
		}
		catch(Exception e)
		{
			System.out.println("inside Exception block");
		}

	}

}
