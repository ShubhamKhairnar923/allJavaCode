package oops2;

public class StatocBlock {
	
	static int x;
	
	static
	{
		System.out.println("static block executed");
		x=100;
	}

	public static void main(String[] args) {	
		// TODO Auto-generated method stub
		System.out.println("main method executed");
		System.out.println("x="+x);
	}

}
