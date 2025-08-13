package Quetions;

import java.util.Scanner;

public class LeapCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		 int i , c=0;
//			
//	        for(i=1900;i<=2050;i++) {
//	        	if((i%4==0 && i%100!=0)||(i%400==0)) {
//	        		c++;
//	        	}
//	        }
//	        System.out.println("Total number of leap year "+c);
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the number");
//		int n = sc.nextInt();
//		
//		if((n%4==0 && n%400 != 0) || (n%400==0)) {
//			System.out.println("Its a leap year");
//		}
//		else {
//			System.out.println("not a leap year");
//		}
	    
		
		for(int i=1990;i<=2025;i++) {
			if((i%4==0 && i%400!=0)||i%400==0) {
				System.out.println(i);
			}
		}

	}

}
