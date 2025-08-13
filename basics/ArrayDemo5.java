package basics;

import java.util.Scanner;

public class ArrayDemo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , i ,  even = 0, odd = 0;
		int a[] = new int[30];
		int b[] = new int[30];
		int c[] = new int[30];
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter size of Array : ");
		n = s.nextInt();
		System.out.println("enter "+n+" element in array");
		
		for(i=0;i<n;i++)
		{
			a[i] = s.nextInt();
		}
		System.out.println("verify elemnt are as follow");
		for(i=0;i<n;i++)
		{
			System.out.println(a[i]+" ");
		}
		
		for(i=0;i<n;i++)
		{
			if(a[i]%2==0)
			{
				b[i] = a[i];
			}
			else {
				c[i] = a[i];
			}
		}
		System.out.println("Even elements of array  ");
		for(i=0;i<n;i++)
		{
			System.out.print(b[i]+" ");
		}
		
		System.out.println("\nodd elements of array ");
		
		for(i=0;i<n;i++)
		{
			System.out.println(c[i]+" ");
		}
		
		
		

	}

}
