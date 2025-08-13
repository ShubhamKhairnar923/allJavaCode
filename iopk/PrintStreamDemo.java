package iopk;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class PrintStreamDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		FileOutputStream fout = new FileOutputStream("Demo.text");
		
		PrintStream ps = new PrintStream(fout);
		ps.println(2024);
		ps.println("This is file io");
		ps.println(false);
		ps.close();
		fout.close();
		System.out.println("done");

	}

}
