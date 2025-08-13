package basics;

import java.util.Scanner;

public class YearMonths {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int year;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any YearMonth number");
		year = s.nextInt();
		System.out.println("Enter number is "+year);
		if(year == 1) {
			System.out.println("Month is January");
		}
		else if(year == 2) {
			System.out.println("Month is feb");
		}
		else if(year == 3) {
			System.out.println("Month is march");
		}
		else if(year == 4) {
			System.out.println("Month is april");
		}
		else if(year == 5) {
			System.out.println("Month is may");
		}
		else if(year == 6) {
			System.out.println("Month is june");
		}
		else if(year == 7) {
			System.out.println("Month is july");
		}
		else if(year == 8) {
			System.out.println("Month is aug");
		}
		else if(year == 9) {
			System.out.println("Month is sep");
		}
		else if(year == 10) {
			System.out.println("Month is oct");
		}
		else if(year == 11) {
			System.out.println("Month is nov");
		}
		else if(year == 12) {
			System.out.println("Month is dec");
		}
		else {
			System.out.println("Please Enter number between 1 to 7 only");
		}
	

	}

}
