package Abstraction;

abstract class Flats{
	
	abstract public void price();
	
	public void society() {
		
		System.out.println("Socited name is nidhi apartment and locted at dahanu");
	}
}

class BHK1 extends Flats{
	
	public void price() {
		
		System.out.println("1 bhk flats area is 590 and price is 4500000");
	}
}

class BHK2 extends Flats{
	
	public void price() {
		
		System.out.println("2 bhk flats area is 790 and price is 7500000");
	}
}

class BHK3 extends Flats{
	
	public void price() {
		
		System.out.println("3 bhk flats area is 990 and price is 100000000");
	}
}

public class FlatsAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Flats f;
		f = new BHK1();
		f.price();
		
		f = new BHK2();
		f.price();
		
		f = new BHK3();
		f.price();
		
		f.society();
		
		
		
		

	}

}
