package basics;

import java.util.Scanner;

public class ArrayDemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n , i , count = 0,num;
		int a[] = new int[30];
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter size of Array : ");
		n = s.nextInt();
		System.out.println("enter "+n+" element in array");
		
		for(i=0;i<n;i++)
		{
			a[i] = s.nextInt();
		}
		System.out.println("Verify your array");

		for(i=0;i<n;i++)
		{
			System.out.println(a[i]+" ");
		}
		 System.out.println("Enter your number is occurace is presence");
		 num = s.nextInt();
		 for(i=0;i<n;i++)
			{
				if(a[i]==num)
				{
					count++;
				}
			}
		 if(count > 0) {
			 System.out.println("array of "+count+" count will be present");
		 }
		 else {
			 System.out.println("Not presents");
		 }
	}

}
