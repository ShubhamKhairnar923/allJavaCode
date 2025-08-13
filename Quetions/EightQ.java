package Quetions;

import java.util.Scanner;

public class EightQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int age1 , age2 , age3 , age4;
			
			Scanner s = new Scanner(System.in);
			System.out.println("Enter the number to check");
			age1=s.nextInt();
			age2=s.nextInt();
			age3=s.nextInt();
			age4=s.nextInt();
			
			if(age1 < age2 && age1<age3 && age1<age4 ) {
				System.out.println("age1 is a youngest one");
			}
			else if(age2 < age1 && age2<age3 && age2<age4 ) {
				System.out.println("age2 is a youngest one");
			}
			
			else if(age3 < age1 && age3<age2 && age3<age4 ) {
				System.out.println("age3 is a youngest one");
			}
			else if(age4 < age1 && age4<age2 && age4<age3 ) {
				System.out.println("age4 is a youngest one");
			}
			else {
				System.out.println("it is not youngest");
			}
		
		

	}

}
