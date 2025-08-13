package basics;

import java.util.Scanner;

public class AreaOfRectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int l , b;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any two number : ");
		
		l = s.nextInt();
		b = s.nextInt();
		
		System.out.println("Area of Rectangle value is : "+l*b);

	}

}
