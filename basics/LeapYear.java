package basics;
import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int year;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any year");
		year = s.nextInt();
		System.out.println("Year is "+year);
		if((year%4==0 && year%100!=0)|| (year%400==0 && year%100==0)) {
			System.out.println(year+" is a leap year");
		}
		else {
			System.out.println(year+" is a not leap year");
		}

	}

}
