package basics;

import java.util.Scanner;

public class FactiralWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n , sum=0, fact = 1;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number : ");
		
		n = s.nextInt();
		System.out.println("Number for Factorial is: "+n);
		
//		i =1;
//		while(i<=n)
//		{
//			fact = fact*i;
//			i++;
//		}
		
		for( i=1;i<=n;i++)
		{
			fact = fact*i;
		}
		System.out.println("Factorial of "+n+" is "+fact);
		
		

	}

}
