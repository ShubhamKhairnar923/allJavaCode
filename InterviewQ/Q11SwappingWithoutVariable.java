package InterviewQ;

import java.util.Scanner;

public class Q11SwappingWithoutVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a , b ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any two number");
		a = sc.nextInt();
		b = sc.nextInt();
		
		System.out.println("Befor swapping value are "+a+ " and "+b);
		
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After swapping value are "+a+ " and "+b);


	}

}
