 package Polymorphism;

 class Complex{
	
//	final int pi = 3.14;
//	pi=3.12;
	
	public  void price1bhk() {
		System.out.println("base class price1bhk() method");
	}
	
	public void price2bhk() {
		System.out.println("base class price2bhk() method");
	}
	
	public void price3bhk() {
		System.out.println("base class price3bhk() method");
	}
}


class FaltsPrice extends Complex{
	
	public  void price1bhk() {
		System.out.println("area and price of 1bhk flats is 590 and 45,000");
	}
	
	public void price2bhk() {
		System.out.println("area and price of 2bhk flats is 790 and 55,000");
	}
	
	public void price3bhk() {
		System.out.println("area and price of 3bhk flats is 1090 and 65,000");
	}
}



public class MethodOverrindingFlats {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FaltsPrice obj = new FaltsPrice();
		
		obj.price1bhk();
		obj.price2bhk();
		obj.price3bhk();
		

	}

}
