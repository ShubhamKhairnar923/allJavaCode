package basics;

//import java.util.Scanner;

public class ArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n;
		
		int a[] = {7,8,9,4,5};
//		int a[] = new int[25];
//		Scanner s = new Scanner(System.in);
//		System.out.println("Enter limit of array");
//		
//		n = s.nextInt();
//		System.out.println("Enter "+n+" element in aary");
//		
//		for(i = 0;i <n;i++)
//		{
//			a[i] = s.nextInt();
//		}
		System.out.println("Array element are : ");
		
		for(i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}

	}

}
