

import java.util.Scanner;

//import Oops.Area;

class Volume{
	
	int cube , cuboid;
	double cylender , sphere;
	
	Volume(int side)
	{
		cube = side*side*side;
		System.out.println("volume of cube is : "+cube);
	}
	Volume(double radius , double height)
	{
		cylender = 3.14*radius*radius*height;
		System.out.println("volume of cylender is : "+cylender);
	}
	Volume(int lenght , int breath , int height){
		cuboid = lenght*breath*height;
		System.out.println("volume of cuboid is : "+cuboid);
	}
	Volume(double radius1)
	{
		sphere = 1.33*3.14*radius1*radius1*radius1;
		System.out.println("volume of sphere is : "+sphere);
	}
}
public class VolumeDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int s , len , bre , hei;
		double ra , he , ra1 ;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter side of cube : ");
		s = sc.nextInt();
		Volume obj = new Volume(s);
		System.out.println("Enter radius and height of cylender is : ");
		ra = sc.nextDouble();
		he = sc.nextDouble();
		Volume obj1 = new Volume(ra,he);
		System.out.println("Enter volume of cuboid is : ");
		len = sc.nextInt();
		bre = sc.nextInt();
		hei = sc.nextInt();
		Volume obj2 = new Volume(len,bre,hei);
		System.out.println("Enter volume of sphere is : ");
		ra1 = sc.nextInt();
		Volume obj3 = new Volume(ra1);

		
		

	}

}
