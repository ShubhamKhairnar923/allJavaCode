package Interfaces;

interface First{
	public void info();
}

interface Second{
	public void show();
}

interface Third extends First,Second{
	
	public void display();
}

class Extdemo implements Third{
	
	public void info() {
		System.out.println("First interface implementation");
	}
	
	public void show() {
		System.out.println("second interface implementation");
	}
	
	public void display() {
		System.out.println("third interface implementation");
	}
	
	

	
	
}

public class Extendedinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Extdemo obj = new Extdemo();
		obj.info();
		obj.show();
		obj.display();

	}

}
