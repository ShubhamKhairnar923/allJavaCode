package basics;

import java.util.Scanner;

public class SwappingWithoutVaraible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a , b;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any two number : ");
		a = s.nextInt();
		b = s.nextInt();
		
		System.out.println("Befor Swapping value are: "+a+" and "+b);
		
		a = a + b;
		b = a - b;
		a = a - b;
		
		System.out.println("After Swapping value are: "+a+" and "+b);

	}

}
