package Quetions;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , num , c=0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number");
		num = s.nextInt();
		
		for(i=2;i<num;i++) {
			if(num%i==0) {
				c++;
			}
		}
		if(c == 0) {
			System.out.println(num+" it is a prime number");
		}
		else {
			System.out.println(num+" it is a not prime number");
		}

	}

}
