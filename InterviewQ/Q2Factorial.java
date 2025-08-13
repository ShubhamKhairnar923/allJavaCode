package InterviewQ;

import java.util.Scanner;

public class Q2Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n , fact=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		n = sc.nextInt();
		System.out.println("The number is : "+n);
		
		for(i=1;i<=n;i++) {
			
			fact = fact*i;
		}
		System.out.println(fact);

	}

}
