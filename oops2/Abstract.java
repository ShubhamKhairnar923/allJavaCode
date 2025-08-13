package oops2;

abstract class Shape{
	
	String color;
	
	public Shape(String color) {
		this.color = color;
	}
	
	public abstract double getArea();
	
	public abstract double getPerimeter();
	
	public void display() {
		 System.out.println("color "+color);
		 System.out.println("Area "+getArea());
		 System.out.println("perimeter "+getPerimeter());
	}
}

class Circle extends Shape
{
	private double radius;
	public Circle(String color , double radius) {
		super(color);
		this.radius = radius;
	}
	
	public double getArea() {
		return Math.PI*radius*radius;
	}
	
	public double getPerimeter() {
		return 2*Math.PI*radius;
	}
}

class Rectangle extends Shape
{
	private double len;
	private double width;
	
	public Rectangle(String color , double len ,double width ) {
		super(color);
		this.len = len;
		this.width = width;
	}
	
	public double getArea() {
		return len * width;//len*wid
	}
	
	public double getPerimeter() {
		return 2*(len+width);
	}
}


public class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shape circle=new Circle("red",10.0);
		circle.display();
		
		Shape circle1=new Rectangle("blue",10.0,12);
		circle1.display();

	}

}
