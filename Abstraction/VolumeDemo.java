package Abstraction;

abstract class ThreeDimensionalShape{
	
abstract public void volume();
	
	public void display() {
		
		System.out.println("non abstract display( method");
	}
}


class Cube extends ThreeDimensionalShape {
	int side , cu;
	Cube(int side)
	{
		this.side = side;
	}
	public void volume(){
		cu = side*side*side;
		System.out.println("volume of cube is "+cu);
	}
	{	
	}	
}



class Cylender extends ThreeDimensionalShape {
	double radius , hei , cyle;
	Cylender(double radius , double hei)
	{
		this.radius = radius;
		this.hei = hei;
	}
	public void volume(){
		cyle = 3.14*radius*radius*hei;
		System.out.println("volume of cylender is "+cyle);
	}
	{	
	}	
}


class Sphere extends ThreeDimensionalShape {
	double rad , sp ;
	Sphere(double rad)
	{
		this.rad = rad;
	}
	public void volume(){
		sp = 1.33*3.14*rad*rad*rad;
		System.out.println("volume of sphere is "+sp);
	}
	{	
	}	
}


class Cone extends ThreeDimensionalShape {
	double radius , hei , cone;
	Cone(double radius , double hei)
	{
		this.radius = radius;
		this.hei = hei;
	}
	public void volume(){
		cone = 0.33333*3.14*radius*radius*hei;
		System.out.println("volume of cone is "+cone);
	}
	{	
	}	
}

class Cuboid extends ThreeDimensionalShape {
	int len , wid , he , cub;
	Cuboid(int len , int wid , int he)
	{
		this.len = len;
		this.wid = wid;
		this.he = he;
	}
	public void volume(){
		cub =len * wid *he;
		System.out.println("volume of cuboid is "+cub);
	}
	{	
	}	
}






public class VolumeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThreeDimensionalShape s ;
		s=new Cube(20);
		s.volume();
		
		s=new Cylender(20,23);
		s.volume();
		
		s = new Sphere(20);
		s.volume();
		
		s = new Cone(20,23);
		s.volume();
		
		s= new Cuboid(20,12,12);
		s.volume();
		
		
		

	}

}
