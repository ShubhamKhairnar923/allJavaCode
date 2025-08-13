package java8features;

import java.io.*;

public class TryWithResources1 {

	public static void main(String[] args)throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		FileOutputStream fileStream = new FileOutputStream("quastech.txt");
		try(fileStream){
			String greeting = "Welcome To Quastech";
			byte b[] = greeting.getBytes();
			fileStream.write(b);
			System.out.println("File Written");
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
