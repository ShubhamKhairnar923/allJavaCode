package Abstraction;

abstract class Shape{
	
	abstract public void area();
	
	public void display() {
		
		System.out.println("non abstract display( method )");
	}
}

class Square extends Shape{
	int side , ar;
	Square(int side)
	{
		this.side = side;
	}
	public void area(){
		ar = side*side;
		System.out.println("Area of square is "+ar);
	}
	{	
	}	
}



class Rectangle extends Shape{
	int len , widt , rec;
	Rectangle(int len ,int widt)
	{
		this.len = len;
		this.widt = widt;
	}
	public void area(){
		rec = len*widt;
		System.out.println("Area of rectangle is "+rec);
	}
	{	
	}	
}



class Trangle extends Shape{
	double bre , hei , tri;
	Trangle(double bre ,double hei)
	{
		this.bre = bre;
		this.hei = hei;
	}
	public void area(){
		tri = 0.5/bre*hei;
		System.out.println("Area of trangle is "+tri);
	}
	{	
	}	
}



class Circle extends Shape{
	double rad,cir;
	Circle(double rad)
	{
		this.rad =rad;
	}
	public void area(){
		cir = 3.14*rad*rad;
		System.out.println("Area of circle is "+cir);
	}
	{	
	}	
}






public class ACDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shape s;
		s=new Square(52);
		s.area();
		
		s=new Rectangle(12,5);
		s.area();
		
		s=new Trangle(10,2);
		s.area();
		
		s=new Circle(10);
		s.area();
		
//		s.display();

	}

}
