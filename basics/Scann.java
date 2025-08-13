package basics;

import java.util.Scanner;

public class Scann {

	public static void main(String[] args) {
		
		int n1,n2;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any two numbers ");
		n1 = s.nextInt();
		n2 = s.nextInt();
		int addition = 0;
		int multiplication = 0;
		System.out.println("first number is "+n1);
		System.err.print("\nsecond number is "+n2);
		addition = n1 + n2;
		System.err.println("Addition is"+addition);
	    System.err.println("subtraction is "+(n1-n2));
	    multiplication = n1 + n2;
	    System.err.println("mumtiplication is"+multiplication);
	    System.err.println("divison is"+(n1/n2));
	    System.err.println("modulus is"+(n1%n2));
	    
	    
	    
		
	}
}
