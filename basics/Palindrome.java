package basics;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , num ,t , rev=0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number : ");
		
		n = s.nextInt();
		System.out.println("Number is : "+n);
		num = n;
		
		while(n != 0) 
		{
			t = n % 10;
			rev = (rev*10)+t;
			n = n/10;
		}
		if(num == rev)
		{
			System.out.println("It is a palindrome number");
		}
		else {
			System.out.println("It is a not palindrome number");
		}
		}
		

	}


