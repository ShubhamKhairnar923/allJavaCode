package basics;

import java.util.Scanner;

public class ArrayDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n , i , num , flag = 0;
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
		
		System.out.println("Enter an element to be search");
		
		num = s.nextInt();
		
		for(i=0;i<n;i++)
		{
			if(a[i]==num)
			{
				flag = 1;
			}
		}
		if(flag == 1) {
			System.out.println(num+" is present in array");
		}
		else {
			System.out.println(num+" is not present in array");
		}

	}

}
