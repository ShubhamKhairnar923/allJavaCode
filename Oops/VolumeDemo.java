package Oops;

import java.util.Scanner;

class Volume{
	
	int cu , cub;
	double cy;
	
	public int cube(int side)
	{
		cu = side*side*side;
		return cu;
	}
	
	public double cylender(double radius ,double height)
	{
		cy = 3.14*radius*radius*height;
		return cy;
	}
	
	public int cuboid(int lenght , int width , int height)
	{
		cub = lenght*width*height;
		return cub;
	}
	
	
}

public class VolumeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int s,l,w ,h1, a ,c;
		double r,h,b;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter side of cube");
		s=sc.nextInt();
		
		Volume obj = new Volume();
		a = obj.cube(s);
		System.out.println("volume of cube is "+a);
		
		System.out.println("Enter radius and height ");
		r = sc.nextDouble();
		h = sc.nextDouble();
		b = obj.cylender(r, h);
		System.out.println("volume of cylender is "+b);
		
		System.err.println("Enter lenght , width and height : ");
		l = sc.nextInt();
		w = sc.nextInt();
		h1 = sc.nextInt();
		c = obj.cuboid(l, w, h1);
		System.out.println("volume of cuboid is "+c);
		

	}

}
