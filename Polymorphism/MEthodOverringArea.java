package Polymorphism;

import java.util.Scanner;

class AreaDemo{
	
	public void calculatecircle(double radius) {
		
		System.out.println("base class calculatecircle() method");
	}
	
    public void calculatesquare(int side) {
		
		System.out.println("base class calculatarea() method");
	}
    
    public void calculaterectangle(int lenght , int breath) {
		
		System.out.println("base class calculatrectangle() method");
	}
    
    public void calculatetrangle(double breath , double height) {
		
		System.out.println("base class calculatetrangle() method");
	}
}


class AreaDemo1 extends AreaDemo{
	
	double cir , tran;
	int sq , rec;
	
	public void calculatecircle(double radius) {
		
		cir = 3.14*radius*radius;
		System.out.println("area of circle is : "+cir);
	}
	
	public void calculatesquare(int side) {
		
		sq = side*side;
		System.out.println("area of sqare is : "+sq);
	}
	
	public void calculaterectangle(int lenght , int breath) {
		
		rec = lenght*breath;
		System.out.println("area of rectangle is : "+rec);
	}
	
	 
    public void calculatetrangle(double breath , double height) {
		
    	tran = 0.5*breath*height;
		System.out.println("area of trangle is :"+tran);
	}
}

public class MEthodOverringArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double radius , breath1 , height;
		int side , lenght , breath;
		
		AreaDemo1 obj = new AreaDemo1();
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter area of radius is : ");
		radius = s.nextDouble();
		obj.calculatecircle(radius);
		
		System.out.println("Enter area of side is :");
		side = s.nextInt();
		obj.calculatesquare(side);
		
		System.out.println("Enter area of lenght and breath :");
		lenght = s.nextInt();
		breath = s.nextInt();
		obj.calculaterectangle(lenght,breath);
		
		System.out.println("Enter area of breath and height : ");
		breath1 = s.nextDouble();
		height = s.nextDouble();
		obj.calculatetrangle(breath1,breath);
		
		
		
		

	}

}
