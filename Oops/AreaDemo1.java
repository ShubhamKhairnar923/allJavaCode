package Oops;

import java.util.Scanner;

class Area1{
	
	int sq , rec;
	double cir;
	
	public int square(int side) {
		sq = side*side;
		return sq;
	}
	
	public double circle(double radius)
	{
		cir = 3.14*radius*radius;
		return cir;
	}
	
	public int rectangle(int lenght , int width)
	{
		rec = lenght*width;
		return rec;
	}
}

public class AreaDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int s  ,a , b , l , w;
		double c ,r;
		
		Scanner sc = new Scanner(System.in);
		Area1 obj = new Area1();
		
		System.out.println(obj.hashCode());
		
		System.out.println("Enter side of Square : ");
		s = sc.nextInt();	
//		Area1 obj = new Area1();
		a = obj.square(s);
		System.err.println("Area of square is "+a);
		
		System.out.println("Enter radius of circle : ");
		r = sc.nextDouble();
		c = obj.circle(r);
		System.out.println("Area of circle is : "+c);
		
		System.out.println("Enter lenght and width of rectangle : ");
		l = sc.nextInt();
		w = sc.nextInt();
		b = obj.rectangle(l, w);
		System.out.println("Area of rectangle is : "+b);
		
		
	}

}
