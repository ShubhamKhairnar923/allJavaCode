package basics;

import java.util.Scanner;

public class ArrayDemo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , i , even = 0, odd = 0;
//		int a[] = new int[30];
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter size of Array : ");
		n = s.nextInt();
		System.out.println("enter "+n+" element in array");
		int a[] = new int[n];
		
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
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println("Total number of even elemnet in array is "+even);
		
		System.out.println("Total number of odd elemnet in array is "+odd);



	}

}
