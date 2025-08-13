package iopk;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter your name");
		
		try {
			int i = System.in.read();
			char c =(char)i;
			System.out.println("Hi "+c);
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
