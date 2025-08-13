package Interfaces;


class One{
	
	public void info()
	{
		
	}
	
	interface Two{
		
		public void show();
	}
}

class Three implements One.Two{

	public void info() {
		System.out.println("Class info method");
	}
	
	public void show() {
		System.out.println("interface show method");
	}
	
	public void display() {
		System.out.println("class display method");
	}
	
}

public class NastedInterfceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Three obj = new Three();
//		obj.info();
//		obj.show();
//		obj.display();
		
		One.Two ref;
		ref=new Three();
		ref.show();
		
		
	
		

	}

}

