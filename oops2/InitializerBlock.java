package oops2;

class Vehicle1{
	
	int speed;
	
	public Vehicle1(){
		System.out.println("constructor executed");
		System.out.println("speed "+speed);
	}
	
	{
		System.out.println("instance initialize block executed");
		speed=100;
	}
    
}

public class InitializerBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehicle1 v1 = new Vehicle1();
		Vehicle1 v2 = new Vehicle1();

	}

}
