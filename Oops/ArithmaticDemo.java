package Oops;

import java.util.Scanner;

class Arithmatic{
	
	int add , sub , mul=0;
	double div , mod;
	
	public int addition(int num1 , int num2)
	{
		add = num1+num2;
		return add;
	}
	
	public int subtraction(int num1 , int num2)
	{
		sub = num1-num2;
		return sub;
	}
	
	public int multiplication(int num1 , int num2)
	{
		mul = num1*num2;
		return mul;
	}
	
	public double division(int num1 , int num2)
	{
		div = num1/num2;
		return div;
	}
	
	public double module(int num1 , int num2)
	{
		mod = num1%num2;
		return mod;
	}
}
public class ArithmaticDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n1 , n2 , a , b , c;
		double d , e;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any two number");
		n1 = s.nextInt();
		n2 = s.nextInt();
		System.out.println("First number is : "+n1);
		System.out.println("Second number is : "+n2);
		
		Arithmatic obj = new Arithmatic();
		a = obj.addition(n1,n2);
		System.out.println("additon is "+a);
		
		b = obj.subtraction(n1,n2);
		System.out.println("subtraction is "+b);
		
		c = obj.multiplication(n1,n2);
		System.out.println("multiplication is "+c);
		
		d = obj.division(n1,n2);
		System.out.println("division is "+d);
		
		e = obj.module(n1,n2);
		System.out.println("module is "+e);
		
		
		
	

	}

}
