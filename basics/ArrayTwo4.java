package basics;

import java.util.Scanner;

public class ArrayTwo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k, m , n , p , q;
		int a[][] = new int[10][10];
		int b[][] = new int[10][10];
		int c[][] = new int[10][10];
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter order of matrix A");
		m = s.nextInt();
		n = s.nextInt();
		System.out.println("Enter element of matrix A ");
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				a[i][j] = s.nextInt();
			}
		}
		
		
		System.out.println("Enter order of matrix B");
		p = s.nextInt();
		q = s.nextInt();
		System.out.println("Enter element of matrix B ");
		for(j=0;j<p;j++)
		{
			for(k=0;k<q;k++)
			{
				b[j][k] = s.nextInt();
			}
		}
		
		System.out.println("Display matrix A Element : ");
		for(i=0;i<m;i++)
		{
			for(j=0;j<n;j++)
			{
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		System.out.println("Display matrix B Element : ");
		for(j=0;j<p;j++)
		{
			for(k=0;k<q;k++)
			{
				System.out.print(b[j][k]+" ");
			}
			System.out.println();
		}
		
		if(n==p)
		{
			
			for(i=0;i<m;i++)
			{
				for(k=0;k<q;k++)
				{
					c[i][k] = 0;
				}
			}
			
			
			
			
			
			
			for(i=0;i<m;i++)
			{
				for(j=0;j<n;j++)
				{
					for(k=0;k<q;k++)
					{
						c[i][k] = c[i][k]+a[i][j]*b[j][k];
					}
				}
			}
			System.out.println("Matrix multiplicatin result as follow : ");
			for(i=0;i<m;i++)
			{
				for(k=0;k<q;k++)
				{
					System.out.print(c[i][k]+" ");
				}
				System.out.println();
			}
		}
		else
		{
			System.out.println("Matrix Multiplication is not possible becuase order of matrix A And b is not equal");
		}
		
		
		

	}

}
