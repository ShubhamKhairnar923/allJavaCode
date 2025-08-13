package basics;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n;
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any number ");
		n = s.nextInt();
		
		System.out.println("Table for: "+n+" is as follow : ");
		
		for(i=1;i<=10;i++)
		{
			System.out.println(n+" x "+i+" = "+(n*i));
		}

	}

}
