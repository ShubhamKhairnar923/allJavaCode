package revision;

class Vehical1
{
	int speed;
	
	public Vehical1() {
		System.out.println("Constructor executed");
		System.out.println("speed "+speed);
	}
	
	{
		System.err.println("instance initialize block executed");
		speed=100;
	}
}

public class InitializerBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehical1 v = new Vehical1();
		Vehical1 v1 = new Vehical1();

	}

}
