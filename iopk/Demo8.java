package iopk;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Demo8 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		FileReader fr = new FileReader("Demo7.text");
		int i;
		while((i=fr.read())!= -1)
		{
			System.out.print((char)i);
		}
		fr.close();

	}

}
