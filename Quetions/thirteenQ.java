package Quetions;

import java.util.Scanner;

public class thirteenQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double num1 , num2;
		char operator;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the two number ");
		num1=s.nextDouble();
		num2=s.nextDouble();
		System.out.println("Enter the operator ");
		
		 operator = s.next().charAt(0);
		
		double result=0;
		switch(operator) {
		case '+':
			result=num1+num2;
			break;
			
		case '-':
			result=num1-num2;
			break;
			
		case '*':
			result=num1*num2;
			break;
			
		case '/':
			if(num2!=0) {
				result=num1/num2;
			}
			else {
				System.out.println("Invalid input.");
			}
			break;	
		}
		System.out.println("Your result is : "+result);
		
		

	}

}
