package Inharitance;

@FunctionalInterface

interface X{
	public void display();
}

class Myclass implements X{
	
	public void display() {
		System.out.println("Interface Display method");
	}
}

public class FunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		X ref;
		ref=new Myclass();
		ref.display();

	}

}
