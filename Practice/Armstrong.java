package Practice;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , num , sum=0 , t;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any three digits");
		n=s.nextInt();
		System.out.println("Number is "+n);
		
		num = n;
		while(n!=0) {
			
			t = n%10;
			sum = sum+(t*t*t);
			n = n / 10;
		}
		
		if(num == sum) {
			System.out.println("it is a armstrong number");
		}
		else {
			System.out.println("it is a not armstrong number");
		}

	}

}
