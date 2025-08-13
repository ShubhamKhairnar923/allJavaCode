package basics;
import java.util.Scanner;
public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , fact=1 , n;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any number: ");
		
		n = s.nextInt();
		System.out.println("Number for Factorial is: "+n);
		
		for(i=n;i>=1;i--)
		{
			fact = fact*i;
		}
		System.out.println("Factorial of "+n+" is "+fact);

	}

}
