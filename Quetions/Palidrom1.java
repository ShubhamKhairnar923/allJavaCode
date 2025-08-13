package Quetions;

import java.util.Scanner;

public class Palidrom1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int n , num ,t , rev=0;
//		Scanner s = new Scanner(System.in);
//		System.out.println("Enter any number : ");
//		
//		n = s.nextInt();
//		System.out.println("Number is : "+n);
//		num = n;
//		
//		while(n != 0) 
//		{
//			t = n % 10;
//			rev = (rev*10)+t;
//			n = n/10;
//		}
//		if(num == rev) {
//			System.out.println("It is a Palidrom Number");
//		}
//		else {
//			System.out.println("It is a not a palidrom number");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int t , rev=0;
		int num = n;
		while(n != 0) {
			
			t = n % 10;
			rev = (rev*10)+t;
			n = n/10;
		}
		
		if(rev == num ) {
			System.out.println("Its a palidrom");
		}
		else {
			System.out.println("it is not a palidrom");
		}
		
		
		
		
		
		

	}

}
