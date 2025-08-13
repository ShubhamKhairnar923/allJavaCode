package iopk;

import java.io.FileOutputStream;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			FileOutputStream fout = new FileOutputStream("Demo4.txt");
			String s = "This is our java lecture";
			byte[] b = s.getBytes();
			fout.write(b);
			fout.close();
			System.out.println("done");
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
