package basics;

import java.util.Arrays;
import java.util.Scanner;

public class ArrarDemo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , i , j , t;
		int a[] = new int[30];
		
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
		
//		for(i=0;i<n-1;i++)
//		{
//			for(j=0;j<n-1;j++)
//			{
//				if(a[j]>a[j+1])
//				{
//					t = a[j];
//					a[j] = a[j+1];
//					a[j+1]=t;
//				}
//			}
//		}
		
		for(i=0;i<n;i++) {
			
			for(j=i+1;j<n;j++) {
				
				if(a[i]>a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
			
		}
		
//		System.out.println(Arrays.toString(a));
		
		System.out.println("\narray elements after are as follow : ");
		 for(i=0;i<n;i++)
		 {
			System.out.print(a[i]+" ");
		 }

	}

}
