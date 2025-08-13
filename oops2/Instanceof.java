package oops2;

class Vehicle
{
	
}

class Car extends Vehicle
{
	
}

class Bicycle extends Vehicle
{
	
}

public class Instanceof {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehicle vehicle1=new Car();
		Vehicle vehicle2=new Bicycle();
		
		if(vehicle1 instanceof Car) {
			System.out.println("vehicle1 is car");
		}
		else if(vehicle1 instanceof Bicycle)
		{
			System.out.println("vehicle1 is Bicycle");
		}
		else
		{
			System.out.println("vehicle1 is Unkown type");
		}
		
		
		if(vehicle2 instanceof Car) {
			System.out.println("vehicle2 is car");
		}
		else if(vehicle2 instanceof Bicycle)
		{
			System.out.println("vehicle2 is Bicycle");
		}
		else
		{
			System.out.println("vehicle2 is Unkown type");
		}

	}

}
