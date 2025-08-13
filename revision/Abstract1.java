package revision;

abstract class Shape
{
	String color;
	
	public Shape(String color)
	{
		this.color = color;
	}
	
	public abstract double getArea();
	
	public abstract double getPerimeter();
	
	public void display()
	{
		System.out.println("color "+color);
		System.out.println("Area "+getArea());
		System.out.println("perimter "+getPerimeter());
	}
	
}

class Circle extends Shape
{
	private double radius;
	
	public Circle(double radius , String color)
	{
		super(color);
		this.radius = radius;
	}
	
	public double getArea()
	{
		return Math.PI*radius*radius;
	}
	
	public double getPerimeter ()
	{
		return 2*Math.PI*radius;
	}
}

class Rectangle extends Shape
{
	private double lenght;
	private double width;
	
	public Rectangle(double lenght , double width ,String color)
	{
		super(color);
		this.lenght = lenght;
		this.width = width;
	}
	
	public double getArea()
	{
		return lenght * width;
	}
	
	public double getPerimeter()
	{
		return 2*(lenght+width);
	}
	
}

public class Abstract1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shape obj = new Circle(10.25,"Aqua");
		obj.display();
		
		Shape obj1 = new Rectangle(12.5,52.2,"Blue");
		obj1.display();
	}

}
