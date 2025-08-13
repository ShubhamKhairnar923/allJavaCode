package Quetions;

import java.util.Scanner;

public class SixQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num , n;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number to check");
		num=s.nextInt();
		n=num%10;
		
		if(n%3 == 0) {
			System.out.println("is divisible");
		}
		else {
			System.out.println("is not divisible");
		}

	}

}
