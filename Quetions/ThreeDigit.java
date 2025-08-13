package Quetions;

import java.util.Scanner;

public class ThreeDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   int num ; 
			
			Scanner s = new Scanner(System.in);
			System.out.println("Enter the number");
			num=s.nextInt();
			
			if(num >= 100 && num <= 999) {
				System.out.println("three digit number");
			}
			
			else {
				System.out.println("it is not three digit number");
			}

	}

}
