package basics;

import java.util.Scanner;

public class EvenOdd2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num;
		Scanner s = new Scanner(System.in);
		System.out.println("enter any number");
		num = s.nextInt();
		System.out.println("number is "+num);
		if(num%2==0) {
			System.out.println(num+" is an even number");
		}
		else {
			System.err.println(num+" is an odd number");
		}

	}

}
