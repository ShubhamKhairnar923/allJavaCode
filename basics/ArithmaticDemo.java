package basics;
import java.util.*;

public class ArithmaticDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int n1,n2,add=0,sub,mul=1,choice;
		double div,mod;
		String ch;
		
		Scanner s = new Scanner(System.in);
		do 
		{
		System.out.println("Enter any 2 number");
		n1 = s.nextInt();
		n2 = s.nextInt();
		
		System.out.println("first number is "+ n1);
		System.out.println("second second is "+ n2);
		
		System.out.println("1.for addition");
		System.out.println("2.for subtraction");
		System.out.println("3.for multiplication");
		System.out.println("4.for division");
		System.out.println("5.for module");
		
		System.out.println("Enter your choice");
		choice = s.nextInt();
		
		switch(choice) {
		case 1:
			add = n1 + n2;
			System.out.println("addition is "+ add);
			break;
			
		case 2:
			sub = n1 - n2;
			System.out.println("subtraction is "+ sub);
			break;
			
		case 3:
			mul = n1 + n2;
			System.out.println("multiplication is "+ mul);
			break;
			
		case 4:
			div = n1 + n2;
			System.out.println("division is "+ div);
			break;
			
		case 5:
			mod = n1 % n2;
			System.out.println("MODULE is "+ mod);
			break;
			
			default:
				System.out.println("Enter your choice 1 to 5 ");
				break;
			
		}
		System.out.println("Do your want to continue : yes or no");
		ch = s.next();
		}while(ch.equalsIgnoreCase("yes"));
		}
}
