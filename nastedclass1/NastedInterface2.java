package nastedclass1;

class A
{
	interface MyInterface{
		 
		void display();
	}
}

public class NastedInterface2 implements A.MyInterface {
	
	public void display(){
		System.out.println("display method called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A.MyInterface interf = new NastedInterface2();
		interf.display();

	}

}
