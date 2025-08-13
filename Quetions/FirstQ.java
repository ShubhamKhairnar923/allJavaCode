package Quetions;

import java.util.Scanner;

public class FirstQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age ; 
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the age");
		age=s.nextInt();
		
		if(age >= 18) {
			System.out.println("Person is eligible to voting");
		}
		
		else {
			System.out.println("Person is not eligible to voting");
		}

	}

}
