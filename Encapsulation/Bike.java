package Encapsulation;



public class Bike {
	
		private String name;
		private String color;
		private long price;
		private int speed;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
		public long getPrice() {
			return price;
		}
		public void setPrice(long price) {
			this.price = price;
		}
		
		
		public int getSpeed() {
			return speed;
		}
		public void setSpeed(int speed) {
			this.speed = speed;
		}
		public void bikeinfo() {
			
			System.out.println("bike name is "+name);
			System.out.println("bike color is "+color);
			System.out.println("bike price is "+price);
			System.out.println("bike speed is "+speed);
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Avenger avenger = new Avenger();
		avenger.setName("Avenger");
		avenger.setColor("Blue");
		avenger.setPrice(150000);
		avenger.setSpeed(120);
		avenger.bikeinfo();
		avenger.enginestatus();
		
//		avenger.bikeinfo();
//		Avenger a = new Avenger();
//		a.enginestatus();
		

	}

}

class Avenger extends Bike{
	public void enginestatus()
	{
		Engine eng = new Engine();
		eng.start();
		eng.stop();
		
	}
}

class Engine
{
	public void start() {
		System.out.println("Engine start");
	}
	public void stop() {
		System.out.println("Engine stop");
	}
}
