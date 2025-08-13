package basics;

class Myclass{
	
	int num=10;
	static int count;
	
	static
	{
		count=0;
	}
	
	public void show() {
		
		System.out.println("no static variable num value is : "+num);
	}
	
	public static void info() {
		
		count++;
		System.out.println("static variable count value is : "+count);
		display();
	}
	
	public static void display()
	{
		System.out.println("static variable display method");
	}
}

public class StaticDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Myclass obj = new Myclass();
		obj.show();
		Myclass.info();

	}

}
