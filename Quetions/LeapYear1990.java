package Quetions;

import java.util.Scanner;

public class LeapYear1990 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int i;
			
	        for(i=1900;i<=2050;i++) {
	        	if((i%4==0 && i%100!=0)||(i%400==0)) {
	        		System.out.println(i+" It is a leap year");
	        	}
	        }
	    

	}

}
