package Practice;

import java.util.Scanner;

public class ArithmaticWithSwitchcase {
	
	public static void main(String[] args) {
	
	int add=0,mul=1,sub,choice,n1,n2;
	double div,mod;
	
	Scanner s = new Scanner(System.in);
	
	System.out.println("Enter any 2 number");
	n1 = s.nextInt();
	n2 = s.nextInt();
	System.out.println("First number is "+n1);
	System.out.println("Second number is "+n2);
	
	System.out.println("1.for addition");
	System.out.println("2.for subtraction");
	System.out.println("3.for multiplication");
	System.out.println("4.for division");
	System.out.println("5.for module");
	
	System.out.println("Enter your choice");
	choice=s.nextInt();
	
	switch(choice) {
	case 1:
		add=n1+n2;
		System.out.println("Addition is "+add);
		break;
		
	case 2:
		sub=n1-n2;
		System.out.println("Subtraction is "+sub);
		break;
		
	case 3:
		mul=n1*n2;
		System.out.println("Multiplication is "+mul);
		break;
		
	case 4:
		div=n1/n2;
		System.out.println("Division is "+div);
		break;
		
	case 5:
		mod=n1%n2;
		System.out.println("module is "+mod);
		break;
	}
	
	
	
	
    
	}
}
