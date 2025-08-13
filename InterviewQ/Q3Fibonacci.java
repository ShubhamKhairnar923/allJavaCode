package InterviewQ;

import java.util.Scanner;

public class Q3Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		int i , n , a=0, b=1, c=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limite of number");
		n = sc.nextInt();
		System.out.println("The number is : "+n);
		
		for(i=1;i<=n;i++) {
			
			System.out.println(c);
			c=a+b;
			a=b;
			b=c;
		}

	}

}
