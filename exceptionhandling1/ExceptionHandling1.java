package exceptionhandling1;

public class ExceptionHandling1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int a=50/0; //ArithmaticException
		
		String s1 = null;
		System.out.println(s1.length());//nullpointexception
		
		String s2 = "abc";
		int i = Integer.parseInt(s2);//NumberFormateException
		
		int a1[] = new int[5];
		a1[10]=50;//ArrayindexException
		
		
		
		
		

	}

}
