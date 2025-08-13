package Quetions;

import java.util.Scanner;

public class ThirdQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int num;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number to check");
		num=s.nextInt();
		
		if(num%7==0) {
			System.out.println("This is divisible  number");
		}
		else {
			System.out.println("This is not divisible  number");
		}

	}

}
