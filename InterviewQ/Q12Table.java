package InterviewQ;

import java.util.Scanner;

public class Q12Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		n = sc.nextInt();
		System.out.println("Number is : "+n);
		
		for(i=1;i<=10;i++)
		{
			System.out.println(n+ " x "+i+" = "+(n*i));
		}

	}

}
