package Quetions;

import java.util.Scanner;

public class FourthQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int num;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number to check");
		num=s.nextInt();
		
		if(num%5==0) {
			System.out.println("Hello");
		}
		else {
			System.out.println("Bye");
		}

	}

}
