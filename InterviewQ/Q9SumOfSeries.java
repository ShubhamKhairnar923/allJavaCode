package InterviewQ;

import java.util.Scanner;

public class Q9SumOfSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , sum = 0 , n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of series");
		n = sc.nextInt();
		System.out.println("Limit of series is : "+n);
	   
		for(i=1;i<=n;i++) {
		sum = sum + i;
	   }
	   System.out.println(sum);

	}

}
