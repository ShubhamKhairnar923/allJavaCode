package InterviewQ;

import java.util.Scanner;

public class Q5Palidrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , num , rev=0 , t;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		
		n = sc.nextInt();
		System.out.println("Number is : "+n);
		
		num = n;
		
		while(n != 0) {
			t = n % 10;
			rev = (rev*10) + t;
			n = n/10;
		}
		
		if(num == rev) {
			System.out.println("It is a palidrom number");
		}
		else {
			System.out.println("It is not palidrom number");
		}

	}

}
