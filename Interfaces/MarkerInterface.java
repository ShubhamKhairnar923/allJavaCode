package Interfaces;

interface Bike{
	
}

interface Car{
	
}

class Twoheeler implements Bike{
	
	public void riding() {
		System.out.println("riding a bike");
	}
}

class Fourwheeler implements Car{
	
	public void driving() {
		System.out.println("driving a car");
	}
}

public class MarkerInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Twoheeler obj = new Twoheeler();
		obj.riding();
		
		Fourwheeler obj1 = new Fourwheeler();
		obj1.driving();
		
		

	}

}
