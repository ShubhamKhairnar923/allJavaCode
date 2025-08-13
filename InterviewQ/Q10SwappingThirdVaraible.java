package InterviewQ;

import java.util.Scanner;

public class Q10SwappingThirdVaraible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a , b ,t;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any two number");
		a = sc.nextInt();
		b = sc.nextInt();
		
		System.out.println("Befor swapping value are "+a+ " and "+b);
		
		t=a;
		a=b;
		b=t;
		System.out.println("After swapping value are "+a+ " and "+b);

	}

}
