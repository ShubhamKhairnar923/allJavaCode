package Interfaces;



interface Shape{
	
	public static final double pi = 3.14;
	public void area();
}

class Square implements Shape{
	
	int side , area;
	Square(int side){
		this.side = side;
	}
	public void area() {
		area=side*side;
		System.out.println("Area of square is "+area);
	}
}

class Rectangle implements Shape{
	
	int len , widt , rec;
	Rectangle(int len ,int widt)
	{
		this.len = len;
		this.widt = widt;
	}
	public void area() {
		rec = len*widt;
		System.out.println("Area of rectangle is "+rec);
	}
}


class Trangle implements Shape{
	
	double bre , hei , tri;
	Trangle(double bre ,double hei)
	{
		this.bre = bre;
		this.hei = hei;
	}
	
	public void area() {
		tri = 0.5/bre*hei;
		System.out.println("Area of trangle is "+tri);
	}
}

class Circle implements Shape{
	
	double rad,cir;
	Circle(double rad)
	{
		this.rad =rad;
	}
	
	public void area() {
		cir = pi*rad*rad;
		System.out.println("Area of circle is "+cir);
	}
}







public class InterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Shape ref;
	ref = new Square(3);
	ref.area();
	
	ref = new Rectangle(2 ,5);
	ref.area();
	
	ref = new Trangle(2,4);
	ref.area();
	
	ref = new Circle(5);
	ref.area();

	}

}
