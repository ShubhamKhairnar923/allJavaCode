package basics;

import java.util.Scanner;

public class Voting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your age");
		age = s.nextInt();
		System.out.println("person age is "+age);
		if(age>=18) {
			System.out.println("Your eligible for voting");
		}
		else {
			System.err.println("Your not eligible for voting");
		}

	}

}
