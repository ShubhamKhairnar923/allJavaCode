package basics;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int r;
		Double pi = 3.14,a;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number of the radius : ");
		r = s.nextInt();
		
		a = pi * r *r; 
		
		System.out.println("Area of Cirle is : "+a);
		

	}

}
