package basics;

import java.util.Scanner;

public class SumOfSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , sum=0 , n;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter limit of Series: ");
		n = s.nextInt();
		
		System.out.println("Limit of Series is: "+n);
		
		for(i=1;i<=n;i++)
		{
			sum = sum+i;
		}
		
		System.out.println("Answer : "+sum);

	}

}
