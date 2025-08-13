package Quetions;

import java.util.Scanner;

public class SevenQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int num;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number to check");
		num=s.nextInt();
		
		if(num%2==0) {
			System.out.println("is divisible by 2");
		}
		else if(num%3==0) {
			System.out.println("it is divisible by 3");
		}
		else {
			System.out.println("it is not divisible");
		}

	}

}
