package Practice;

import java.util.Scanner;

public class AreaOFCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int radius;
		double pi = 3.14 ,  ac;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the radius");
		radius=s.nextInt();
		ac=3.14 * radius * radius;
		System.out.println("Area of circle is "+ac);
		

	}

}
