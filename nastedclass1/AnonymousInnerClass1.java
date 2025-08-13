package nastedclass1;

abstract class Shape{
	
	abstract void area();
}

public class AnonymousInnerClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shape p = new Shape()
				{//Anonymous InnerClass
			         void area() {
			        	 
			        	 float pi=3.14f,circleArea;
			        	 int r = 10;
			        	 circleArea = pi*r*r;
			        	 System.out.println("Area of circle is : "+circleArea);
			        	 
			         }
				};
				p.area();

	}

}
