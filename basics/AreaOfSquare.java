package basics;

import java.util.Scanner;

public class AreaOfSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a , b;
		Scanner s = new Scanner(System.in);
		System.out.println("Enetr any two Numbers : ");
		
		a = s.nextInt();
		b = s.nextInt();
		
		System.out.println("Area of Square value is : "+a*b);

	}

}
