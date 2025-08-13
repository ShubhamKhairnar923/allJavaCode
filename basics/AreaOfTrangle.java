package basics;

import java.util.Scanner;

public class AreaOfTrangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int b , h;
		Double  a =  0.5;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any two numbers : ");
		
		b = s.nextInt();
		h = s.nextInt();
		
		System.out.println("Are of Trangle is : "+a*b*h);
		
		

	}

}
