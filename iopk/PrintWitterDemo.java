package iopk;

import java.io.FileNotFoundException;
import java.io.*;

public class PrintWitterDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		PrintWriter pw = new PrintWriter(System.out);
		pw.write("Welcome to online sesseion...");
		pw.flush();
		pw.close();
		
		PrintWriter pw1 = new PrintWriter(new File("sample2.text"));
		pw1.write("This is File I/O chapter...");
		pw1.flush();
		pw1.close();
		
		

	}

}
