package basics;

import java.util.Scanner;

public class ArrayTwo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m , n , i , j , p ,q;
		int a[][] = new int[10][10];
		int b[][] = new int[10][10];
		int c[][] = new int [10][10];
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
		
	System.out.println("Display matrix A elemensts : ");
		
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++) {
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		
		
		
		
		
       System.out.println("Enter order of matrix B ");
		
		p = s.nextInt();
		q = s.nextInt();
		
		System.out.println("Enter matrix element ");
		
		for(i=0;i<p;i++)
		{
			for(j=0;j<q;j++)
			{
				b[i][j] = s.nextInt();
			}
		}
		
	System.out.println("Display matrix B elemensts : ");
		
		for(i=0;i<p;i++)
		{
			for(j=0;j<q;j++) {
				System.out.print(b[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		
		if(m==p && n==q) {
			for(i=0;i<m;i++)
			{
				for(j=0;j<n;j++)
				{
					c[i][j]=0;
				}
			}
			
			
			for(i=0;i<m;i++)
			{
				for(j=0;j<n;j++)
				{
					c[i][j] = c[i][j]+a[i][j]+b[i][j];
				}
			}
			
			
			
			System.out.println("Addition of matrix A and B are as follows : ");
			
			for(i=0;i<m;i++)
			{
				for(j=0;j<n;j++)
				{
					System.out.print(c[i][j]+" ");
				}
				System.out.println();
			}
			
		}
		else
		{
			System.out.println("Matrix Addition is not possible becuase order of matrix A And b is not equal");
		}

		
		
		
		
		
		

	}

}
