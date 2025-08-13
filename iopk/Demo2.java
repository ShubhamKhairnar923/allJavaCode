package iopk;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter your name");
		
		byte[] b = new byte[50]; //byte aaray will store all byte of name.
		
		try
		{
			int i = System.in.read(b); //parameterised read method of InputStream
			
			System.out.println(i);
			
			String s = new String(b,0,i-2);//String(byte array , int index , int lenght)
			
			System.out.println("Hi "+s);
		}catch(Exception e)
		{
			System.out.println(e);
		}
		
		

	}

}
