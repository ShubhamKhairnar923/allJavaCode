package Quetions;

import java.util.Scanner;

public class FiveQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int unit;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the unit");
		unit = s.nextInt();
		
		
		if(unit <= 100)
		{
			System.out.println("No charge");
		}
		else if(unit > 100 && unit <= 200) {
			unit = unit-100;
			System.out.println(unit*5);
		}
		else if(unit > 200)
		{
			unit = unit-200;
			System.out.println(unit*10+500);
		}
		else {
			System.out.println("Invalid units ");
		}
		
		

	}

}
