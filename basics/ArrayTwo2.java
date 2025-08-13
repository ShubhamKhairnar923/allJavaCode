package basics;

import java.util.Scanner;

public class ArrayTwo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m , n , i , j;
		int a[][] = new int[10][10];
		int b[][] = new int[10][10];
		int even[][] = new int [10][10];
		int odd[][] = new int[10][10];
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
			for(j=0;j<n;j++)
			{
				even[i][j] = 0;
			}
		}
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				odd[i][j] = 0;
			}
		}
		
		
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				if(a[i][j]%2==0)
				{
					even[i][j] = a[i][j];
				}
				else
				{
					odd[i][j] = a[i][j];
				}
			}
		}
		
		System.out.println("Even elements are :");
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++) {
				System.out.print(even[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		System.out.println("odd elements are :");
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++) {
				System.out.print(odd[i][j]+ " ");
			}
			System.out.println();
		}
		
		

	}

}
