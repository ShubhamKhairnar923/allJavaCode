package basics;

import java.util.Scanner;

public class Palindrome1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , sum = 0 , t , num;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any one number ");
		
		n = s.nextInt();
		System.out.println("n is : "+n);
		
		num = n;
		
		while(n!=0)
		{
			t = n % 10;
			sum = sum + t;
			n = n/10;
		}
		System.out.println("num is "+num+" is "+sum);
		
		

	}

}
