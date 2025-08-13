package InterviewQ;

import java.util.Scanner;

public class Q7Reveser1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , t;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		n = sc.nextInt();
		System.out.println("Number is : "+n);
		
		while(n != 0) {
			t = n%10;
			System.out.print(t);
			n=n/10;
		}
		

	}

}
