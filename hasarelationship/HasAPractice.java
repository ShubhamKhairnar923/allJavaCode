package hasarelationship;


class Engine1{
	
	public void start() {
		
		System.out.println("Engine started");
	}
}

class Car1{
	
	private Engine1 engine1;
	
	public Car1() {
		
		this.engine1 = new Engine1();
	}
	
	public void startCar() {
		
		engine1.start();
		System.out.println("car started");
	}
}

public class HasAPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car1 Mycar = new Car1();
		Mycar.startCar();

	}

}
