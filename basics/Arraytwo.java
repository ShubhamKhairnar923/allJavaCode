package basics;

import java.util.Scanner;

public class Arraytwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m , n , i , j , sum = 0;
		double avg;
		int a[][] = new int[10][10];
		Scanner s = new Scanner(System.in);
		System.out.println("Enter order of matrix A ");
		
		m = s.nextInt();
		n = s.nextInt();
		
		System.out.println("Enter matrix element ");
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				a[i][j] = s.nextInt();
			}
		}
		
		System.out.println("Element in matrix formate are as follows : ");
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++) {
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}
		
		for(i=0;i<m;i++)
		{
//			sum = sum + a[i];
			for(j=0;j<n;j++) {
				sum = sum + a[i][j];
			}
		}
		System.err.println("Sum of elements : "+sum);
		avg = sum/(m*n);
		System.err.println("Average of elements : "+avg);

	}

}
