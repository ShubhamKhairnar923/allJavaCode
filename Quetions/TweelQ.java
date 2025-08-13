package Quetions;

import java.util.Scanner;

public class TweelQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       int age ; 
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the age");
		age=s.nextInt();
		
		if(age >= 60) {
			System.out.println("Person is senior citizen");
		}
		
		else {
			System.out.println("Person is not senior citizen");
		}


	}

}
