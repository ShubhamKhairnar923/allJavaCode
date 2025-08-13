package InterviewQ;

import java.util.Scanner;

public class Q15Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int n = 124 , t , sum=0;
		
		while(n!=0) {
			t = n % 10;//finds the last digit of the given number    
			sum = sum + t;//adds last digit to the variable sum  
			n = n/10;//removes the last digit from the number
		}
		System.out.println(sum);

	}

}
