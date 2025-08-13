package iopk;

import java.io.FileInputStream;

public class Demo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			FileInputStream fin = new FileInputStream("Demo4.txt");
			int i;
			while((i=fin.read())!=-1)
			{
				System.out.print((char)i);
			}
			
			fin.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
		
		

	}

}
