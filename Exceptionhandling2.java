import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

class MyException extends Exception{
	MyException(String msg){
		super(msg);
	}
}

class Pappu{
	static void pass(int marks) throws MyException {
		if(marks < 30) {
			throw new MyException("Pappu pass ho gaya");
		}
	}
}

public class Exceptionhandling2 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		System.out.println(1);
		System.out.println(2);
		System.out.println(3);
//		System.out.println(4/0);
		System.out.println(5);
		System.out.println(6);
		
//		ArrayList<Integer> a1 = new ArrayList<>();
//		while(true) {
//			a1.add(1);
//		}	
		
		
//		try {
//			FileReader f1 = new FileReader("abc.txt");
//		}catch(Exception e) {
//			System.out.println(e.fillInStackTrace());
//		}finally {
//			System.out.println("Hi i am from finally");
//		}
		
		
//		FileReader f1 = new FileReader("abc.txt");
		
		int arr[] = {0,1};
//		System.out.println(arr[3]);
		
//		String l = null;
//		System.out.println(l.length());
		
//		try {
//			System.out.println(4/0);
//		}catch(Exception e){
//			System.out.println(e);
//		}finally{
//			System.out.println("Hi i am from finally");
//		}
		
//		try {
////			System.out.println(4/0);
//			System.out.println(arr[3]);
//		}
//		catch(ArithmeticException ae) {
//			System.out.println(ae);
//		}catch(NullPointerException e){
//			System.out.println(e);
//		}catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println(e);
//		}
		
		
//		try{
////			System.out.println(4/0);
//			System.out.println(arr[3]);
//		}
//		catch( ArithmeticException|NullPointerException | ArrayIndexOutOfBoundsException e){
//			System.out.println(e);
//		}
		
		
//		try{
////			System.out.println(4/0);
//			System.out.println(arr[3]);
//		}
//		catch( ArithmeticException|NullPointerException | Exception e){ //Exception csn not be used
//			System.out.println(e);
//		}
		
//		try(FileReader f1 = new FileReader("abc.txt");
//				BufferedReader bf  = new BufferedReader(f1);) {
////		System.out.println(4/0);
////		System.out.println(arr[3]);
//			String line;
//			while((line = bf.readLine())!=null) {
//				System.out.println(line);
//			}
//	     }catch(Exception e) {
//		System.out.println(e);
//	  }
		
		
		
//		Scanner sc = new Scanner(System.in);
//		try(sc){
//			
//		}catch(Exception e) {
//			System.out.println(e);
//		}
		
		
		
//		throw new Exception("Hello i am Shubham Khairnar");
		
		
		try {
			Pappu.pass(20);
		}catch(MyException e) {
			System.out.println(e);
		}
		

	}

}
