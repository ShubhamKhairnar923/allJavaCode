package iopk;

import java.io.FileWriter;
import java.io.IOException;

public class Demo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileWriter fw = null;//Filewriter class used to write character oriented data to a file.
		
		try
		{
			fw = new FileWriter("Demo7.text");
			fw.write("This is a core java lecture");
			System.out.println("done");
		}catch(Exception e)
		{
			System.out.println(e);
		}finally {
			try {
				fw.close();
			}catch(IOException e)
			{
				System.out.println(e);
			}
		}
		

	}

}
