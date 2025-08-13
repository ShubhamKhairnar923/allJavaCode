package InterviewQ;

import java.util.Scanner;

public class Q4Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		num = sc.nextInt();
		System.out.println("Number is : "+num);
		
		if(num>0) {
			System.out.println("Positive number");
		}
		else if(num<0) {
			System.out.println("Negative number");
		}
		else if(num == 0) {
			System.out.println("Zero number");
		}

	}

}
