package basics;

import java.util.*;

public class Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num;
		Scanner s = new Scanner(System.in);
		System.out.println("enter any number");
		num = s.nextInt();
		System.out.println("number is"+num);
		if(num>0) {
			System.out.println(num+" is positive number");
		}
		if(num<0) {
			System.out.println(num+" is negative number");
		}
		if(num == 0) {
			System.out.println(num+" is zero number");
		}
		

	}

}
