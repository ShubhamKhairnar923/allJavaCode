package basics;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n , num ,sum=0, t;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any 3 digit : ");

		n = s.nextInt();
		System.out.println("number is : "+n);
		num = n;
		
		while(n!=0)
		{
			t = n % 10;
			sum = sum +(t*t*t);
			n = n/10;
		}
		if(num == sum)
		{
			System.out.println("its a Armstrong number");
		}
		else
		{
			System.out.println("its not a Armstrong number");
		}
	}

}
