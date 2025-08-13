package nastedclass1;

interface OuterInterface{
	
	void show();
	
	interface InnerInterface{
		
		void display();
	}
}

public class NastedInterface1 implements OuterInterface , OuterInterface.InnerInterface {
	
	public void show() {
		System.out.println("show method called");
	}
	
	public void display()
	{
		System.out.println("display method called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		OuterInterface.InnerInterface  intf = new NastedInterface1();
		intf.display();
		
		OuterInterface intf1 = new NastedInterface1();
		intf1.show();
		
		
		

	}

}
