package InterviewQ;

import java.util.Scanner;

public class Q18CountDigit {
	
//	public static int countDigit(int n) {
		
//		if(n == 0) {
//			return 1;
//		}
//		
//		if(n < 0) {
//			n = -n;
//		}
		
//		int count = 0;
//		
//		while(n!=0) {
//			n = n/10;
//			count = count + 1;
//		}
//		
//		return count;
//	}
//
	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the number");
//		int N = sc.nextInt();
//		System.out.println("The total digit in number "+N+" are "+countDigit(N));

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int count = 0;
		
		while(n != 0) {
			
			n = n/10;
			count = count + 1;
		}
		System.out.println(count);
	}

}
