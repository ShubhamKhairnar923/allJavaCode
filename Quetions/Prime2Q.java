package Quetions;

import java.util.Scanner;

//import java.util.Scanner;

public class Prime2Q {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//        int i , j;
//		
//		for(i=1;i<=100;i++)
//		{
//			int n=i;
//			int c=0;
//			
//			for(j=2;j<n;j++)
//			{
//				if(n%j==0) {
//					c++;
//				}
//			}
//			if(c==0) {
//				System.out.println(n+" it is a prime number");
//			}
//		}
		
		
		for(int i=1;i<=100;i++) {
			
			int n = i;
			int c = 0;
			
			for(int j=2;j<n;j++) {
				
				if(n%j==0) {
					c++;
				}
			}
			if(c==0) {
				System.out.println(n+" prime number");
			}
			else {
				System.out.println(n+" not prime number");
			}
		}
		
		
		
		
		
		
		



	}

}
