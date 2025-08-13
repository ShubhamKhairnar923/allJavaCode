package Polymorphism;

import java.util.Scanner;

class Volume {
	int cu , cub;
	double cy , sp;
	
	public void calculatevolume(int side) {
		
		cu = side*side*side;
		System.out.println("volume of cube is : "+cu);
	}
	
	public void calculatevolume(double radius , double height)
	{
		cy = 3.14*radius*radius*height;
		System.out.println("volume of cylender is : "+cy);
	}
	
	public void calculatevolume(int lenght , int breath , int height) {
		cub = lenght*breath*height;
		System.out.println("volume of cuboide is : "+cub);
		
	}
	
	public void calculatevolume(double radius) {
		sp= 1.33*3.14*radius*radius*radius;
		System.out.println("volume of sphere is : "+sp);
	}
}

public class MethodOverlaoding1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int side , lenght , breath , height;
		double radius , height1;
		
		Scanner s = new Scanner(System.in);
		Volume obj = new Volume();
		
		System.out.println("Enter volume of side is : ");
		side = s.nextInt();
		obj.calculatevolume(side);
		
		System.out.println("Enter volume of radius and height : ");
		radius = s.nextDouble();
		height1 = s.nextDouble();
		obj.calculatevolume(radius,height1);
		
		System.out.println("Enter volume of lenght , breath and height : ");
		lenght = s.nextInt();
        breath = s.nextInt();
        height = s.nextInt();
        obj.calculatevolume(lenght,breath,height);
        
        System.out.println("Enter volume of radius : ");
        radius = s.nextDouble();
        obj.calculatevolume(radius);
        
        
        
        
		
		
		
		

	}

}
