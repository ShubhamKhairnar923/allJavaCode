package Oops;

import java.util.Scanner;

class Area{
	
	int area;
	double ar;
	
	Area(){
		System.out.println("default constructor");
	}
	Area(int side){
		area = side*side;
		System.out.println("area of squre is : "+area);
	}
	Area(double radius){
		
		ar = 3.14*radius*radius;
		System.out.println("area of circle is "+ar);
	}
	Area(int length , int breath){
		
		area = length*breath;
		System.out.println("area of rectangle is "+area);
	}
	Area(Area a){
		System.out.println("copy constructor called ");
	}
}

public class AreaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int s , len , bre;
		double rad;
		
		Scanner sc = new Scanner(System.in);
		Area obj = new Area();//default constructor
		System.out.println("Enter side of sqaure : ");
		s = sc.nextInt();
		Area obj1 = new Area(s);
		System.out.println("Enter radius of circle : ");
		rad = sc.nextDouble();
		Area obj2 = new Area(rad);
		System.out.println("Enter length and brath of rectangle :");
		len = sc.nextInt();
		bre = sc.nextInt();
		Area obj3 = new Area(len,bre);
		Area obj4 = new Area(obj);
		
		

	}

}
