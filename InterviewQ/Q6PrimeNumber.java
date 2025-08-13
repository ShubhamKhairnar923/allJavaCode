package InterviewQ;

import java.util.Scanner;

public class Q6PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n ,c=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		n=sc.nextInt();
		
		if(n<=1) {
			System.out.println(n+" it is not a prime number");
		}else {
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					c++;
					break;
				}
			}
			if(c==0) {
				System.out.println(n+" it is a prime number");
			}
			else {
				System.out.println(n+" it is a not prime number");
			}
		}

	}

}
