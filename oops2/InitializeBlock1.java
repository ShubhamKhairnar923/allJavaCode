package oops2;

class Bike{
	
	int speed;
	public Bike() {
		
		System.out.println("constructor executed");
		System.out.println("speed "+speed);
	}
}

class Cars extends Bike{
	
	int area;
	
	public Cars() {
		
		System.out.println("constructor executed");
		System.out.println("Area "+area);
	}
	{
		System.out.println("instance initialize block executed");
		area=20;
	}
}


public class InitializeBlock1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Bike obj = new Bike();
		Cars obj1 = new Cars();

	}

}
