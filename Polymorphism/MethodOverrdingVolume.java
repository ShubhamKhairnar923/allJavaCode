package Polymorphism;

import java.util.Scanner;

class VolumeDemo{
	
	public void calculatecube(int side) {
		
		System.out.println("base class calculatecube() method");
	}
	
    public void calculatecylender(double radius,double height) {
		
		System.out.println("base class calculatecylender() method");
	}
    
    public void calculatesphere(double radius) {
		
		System.out.println("base class calculatesphere() method");
	}
    
    public void calculatecone(double radius,double height) {
		
		System.out.println("base class calculatecylender() method");
	}
    
    public void calculatecuboid(int lenght , int width , int height) {
		
		System.out.println("base class calcultecuboide() method");
	}  
    
    
}


class VolumeDemo1 extends VolumeDemo{
	
	int cube , cuboid;
	double cyl , sp , cone;
	
   public void calculatecube(int side) {
		
	    cube = side*side*side;
		System.out.println("volume of cuboid is : "+cube);
	}
   
   public void calculatecylender(double radius,double height) {
		
	   cyl = 3.14*radius*height;
		System.out.println("volume of cylneder is : "+cyl);
	}
   
   public void calculatesphere(double radius) {
		
	   sp = 1.3333*3.14*radius*radius*radius;
		System.out.println("volume of sphere is : "+sp);
	}
   
   public void calculatecone(double radius,double height) {
		
	   cone = 0.333*3.14*radius*radius*height;
		System.out.println("volume of cone is : "+cone);
	}
   
   public void calculatecuboid(int lenght , int width , int height) {
	   cuboid = lenght*width*height;
 		System.out.println("volume of cuboid is :"+cuboid);
 	} 
  
   
}



public class MethodOverrdingVolume {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VolumeDemo1 obj = new VolumeDemo1();
		Scanner s = new Scanner(System.in);
		
		int side , lenght , width , height2 ;
		double radius , height , radius1 , radius2 , height1;
		
		
		
	  System.out.println("Enter volume of side : ");
	  side = s.nextInt();
	  obj.calculatecube(side);
	  
	  System.out.println("Enter volume of radius and height ");
	  radius = s.nextDouble();
	  height = s.nextDouble();
	  obj.calculatecylender(radius,height);
	  
	  System.out.println("Enter volume of radius ");
	  radius1 = s.nextDouble();
	  obj.calculatesphere(radius1);
	  
	  System.out.println("Enter volume radius and height : ");
	  radius2 = s.nextDouble();
	  height1 = s.nextDouble();
	  obj.calculatecone(radius2,height1);
	  
	  System.out.println("Enter volume length , width and hight : ");
	  radius2 = s.nextDouble();
	  height1 = s.nextDouble();
	  obj.calculatecone(radius2,height1);
	  
	  
	  

	}

}
