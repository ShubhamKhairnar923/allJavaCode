package basics;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , b = 2;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number");
		
		n = s.nextInt();
		System.out.println("Number : "+n);
		
		while(n%b!=0)
		{
			b++;
		}
		if(n == b)
		{
			System.out.println(n+" its a Prime number");
		}
		else {
			System.out.println(n+" It is not prime number");
		}
		

	}

}
