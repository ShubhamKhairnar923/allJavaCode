package basics;

import java.util.Scanner;

public class ArrayDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		double avg;
		int n , i , sum = 0;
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
		
		for(i=0;i<n;i++)
		{
			sum = sum + a[i];
		}

		avg = sum/n;
		System.out.println("sum of array element is : "+sum);
		
		System.out.println("avg of array element is : "+avg);
	}

}
