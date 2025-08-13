package revision;

class Vehicle
{
	
}

class Car extends Vehicle
{
	
}

class Bicycle extends Vehicle
{
	
}

public class InstanceOF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehicle obj = new Car();
		Vehicle obj1 = new Bicycle();
		
		if(obj instanceof Car)
		{
			System.out.println("obj is car");
		}
		else if(obj instanceof Bicycle)
		{
			System.out.println("obj is bicycle");
		}
		else {
			System.out.println("obj is unkown type");
		}
		
		
		
		if(obj1 instanceof Car)
		{
			System.out.println("obj1 is car");
		}
		else if(obj1 instanceof Bicycle)
		{
			System.out.println("obj1 is bicycle");
		}
		else {
			System.out.println("obj1 is unkown type");
		}
		

	}

}
