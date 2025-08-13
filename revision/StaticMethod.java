package revision;

public class StaticMethod {
	
	public static int square(int num)
	{
		return num*num;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 100;
		int result = square(number);
	     System.out.println("squre of "+number+" is "+result);
	     
	 int s = StaticMethod.square(2);
	 System.out.println(s);

	}

}
