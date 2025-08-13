package basics;

import java.util.Scanner;

public class ArrayTwo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m , n , i , j;
		int a[][] = new int[10][10];
		int b[][] = new int[10][10];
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
		
		
		
		
		
		for(j=0;j<n;j++)
		{
			for(i=0;i<m;i++)
			{
				b[j][i] = a[i][j];
			}
		}
		
		System.out.println("Transpose of matrix A is :");
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				System.out.print(b[i][j]+" ");
			}
			System.out.println();
		}

	}

}
