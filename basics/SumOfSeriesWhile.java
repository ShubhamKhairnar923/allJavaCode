package basics;

import java.util.Scanner;

public class SumOfSeriesWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n , sum=0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any limit of series");
		
		n = s.nextInt();
		
		i = 1;
		while(i<=n) {
			sum = sum + i;
			i++;
		}
		System.out.println("Answer  : "+sum);

	}

}
