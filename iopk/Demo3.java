package iopk;

import java.io.FileOutputStream;

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			FileOutputStream fout = new FileOutputStream("Demo3.txt");
			fout.write(65);
			fout.close();
			System.out.println("done");
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
