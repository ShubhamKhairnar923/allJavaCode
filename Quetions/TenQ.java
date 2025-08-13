package Quetions;

import java.util.Scanner;

public class TenQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int num;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number to check");
		num=s.nextInt();
		
		if(num%4==0) {
			System.out.println("it is leap year");
		}
		else {
			System.out.println("is not leap year");
		}


	}

}
