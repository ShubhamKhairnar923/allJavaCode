package iopk;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class MyReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			FileInputStream fis = new FileInputStream("new.ser");
			ObjectInputStream ois = new ObjectInputStream(fis);
			Employee e = (Employee)ois.readObject();
			System.out.println(e);
			
		}catch(Exception e){
			System.out.println(e);
		}

	}

}
