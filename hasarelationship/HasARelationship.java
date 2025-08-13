package hasarelationship;
//has a relationship
//car has a engine
//strong relationship
class Engine{
	
	public void start() {
		
		System.out.println("Engine started");
	}
	
}

class Car{
	
	private Engine engine; //composition
	
	public Car() {
		
		this.engine=new Engine();
	}
	
	public void startCar() {
		engine.start();
		System.out.println("Car Started");
	}
}

public class HasARelationship {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car mycar = new Car();
		mycar.startCar();

	}

}
