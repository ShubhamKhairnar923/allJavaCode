package Interfaces;

interface ThreeDiemntionalShape{
	
	public static final double pi=3.14;
	public void volume();
}

class Cube implements ThreeDiemntionalShape{
	
	int side , cub;
	Cube(int side){
		this.side = side;
	}
	public void volume() {
		
		cub = side*side*side;
		System.out.println("Volume of cube is : "+cub);
	}
}


class Cylender implements ThreeDiemntionalShape{
	
	double radius , hei , cyle;
	Cylender(double radius , double hei)
	{
		this.radius = radius;
		this.hei = hei;
	}
	public void volume() {
		
		cyle = pi*radius*radius*hei;
		System.out.println("volume of cylender is "+cyle);
	}
}


class Sphere implements ThreeDiemntionalShape{
	
	double rad , sp;
	Sphere(double rad)
	{
		this.rad = rad;
//		this.rad = rad;
	}
	public void volume() {
		
		sp = 1.33*pi*rad*rad*rad;
		System.out.println("volume of sphere is "+sp);
	}
}


class Cone implements ThreeDiemntionalShape{
	
	double radius , hei , cone;
	Cone(double radius , double hei)
	{
		this.radius = radius;
		this.hei = hei;
	}
	public void volume() {
		
		cone = 0.33333*pi*radius*radius*hei;
		System.out.println("volume of cone is "+cone);
	}
}

class Cuboid implements ThreeDiemntionalShape{
	
	int len , wid , he , cub;
	Cuboid(int len , int wid , int he)
	{
		this.len = len;
		this.wid = wid;
		this.he = he;
	}
	public void volume() {
		
		cub = len * wid * he;
		System.out.println("volume of cuboid is "+cub);
	}
}












public class VolumeInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ThreeDiemntionalShape ref;
		ref = new Cube(10);
		ref.volume();
		
		ref = new Cylender(10,12);
		ref.volume();
		
		ref = new Sphere(10);
		ref.volume();
		
		ref = new Cone(2,2);
		ref.volume();
		
		ref =  new Cuboid(2,3,4);
		ref.volume();
		
		
		

	}

}
