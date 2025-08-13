package basics;

import java.util.Scanner;

public class Fibonacci {
	
	public static void main(String[] args) {
		
		int i , n , a = 0 , b=1, c=1;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enetr the limit of Fibonacci series :  ");
		n = s.nextInt();
		
		System.out.println("Fibonacci series of "+n+" numbers ");
		for(i=1 ; i<=n ; i++)
		{
			System.out.println(c);
			c=a+b;
			a=b;
			b=c;
		}
		
		
		
	}

}
