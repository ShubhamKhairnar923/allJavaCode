package revision;

class Engine
{
	public void start()
	{
		System.out.println("Engine started");
	}
}

class Cars
{
	private Engine engine;
	public Cars(){
		this.engine = new Engine();
	}
	
	public void enginestart()
	{
		engine.start();
		System.out.println("Car started");
	}
}

public class HasARelationship {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cars c = new Cars();
		c.enginestart();

	}

}
