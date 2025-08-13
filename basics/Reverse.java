package basics;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , t;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number : ");
		
		n = s.nextInt();
		System.out.println("Original number is "+n);
		
		System.out.println("Reverse of "+n);
		while(n!=0)
		{
			t = n % 10;
			System.out.print(t);
			n = n/10;
		}
		

	}

}
