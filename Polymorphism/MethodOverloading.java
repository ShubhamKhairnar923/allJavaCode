package Polymorphism;

import java.util.Scanner;

class Area{
	
	int area , rect;
	double circle;
	
	public void calculatearea(int side) {
		
		area = side*side;
		System.out.println("area of square is : "+area);
	}
	
	public void calculatearea(double radius) {
		
		circle=3.14*radius*radius;
		System.out.println("area of circle is : "+circle);
	}
	
	public void calculatearea(int length , int breath) {
		
		rect = length*breath;
		System.out.println("area of rectangle is : "+rect);
	}
}

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int side , lenght , breath;
		double radius;
		
		Area obj = new Area();
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter area of side is : ");
		side = s.nextInt();
		obj.calculatearea(side);
		
		System.out.println("Enter area of radius is : ");
		radius = s.nextDouble();
		obj.calculatearea(radius);
		
		System.out.println("Enter area of lenght and breath is : ");
		lenght = s.nextInt();
		breath = s.nextInt();
		obj.calculatearea(lenght,breath);
		
		
		
		
		
	
		

	}

}
