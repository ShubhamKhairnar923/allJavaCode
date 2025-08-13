package basics;

import java.util.Scanner;

public class WhileTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , num ,count=0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number : ");
		n = s.nextInt();
		System.out.println("Number is : "+n);
		num= n;
		
		while(n!=0)
		{
			count++;
			n = n/10;
		}
		
		System.out.println("Total number of digits "+num+" is "+count);
		

	}

}
