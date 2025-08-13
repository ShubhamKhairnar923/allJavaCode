package innerclass;

class D{ //outer class
	
	public void info() {
		
		System.out.println("outer class D info method");
	}
	
	class E { //inner class
		
		int s;
		public void show() {
			s=2;
			System.out.println("non static inner class E show method value is "+s);
		}
	}
	
	static class F{ //static inner class
		
		int z;
		public void display() {
			z=8;
			System.out.println("static inner class F display method value is "+z);
		}
	}
} 

class G //external class 
{
	public void demo()
	{
		System.out.println("external class G demo method ");
	}
}


public class StaticinnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		D d = new D(); // object creation of outer class
		d.info();
		
		D.F objdf = new D.F(); //pbject creation of static inner class with help of outer class
		objdf.display();
		
		G g = new G(); // object creation of external class
		g.demo();
		
		D.E objde = d.new E(); // object creation of inner class
		objde.show();

	}

}
