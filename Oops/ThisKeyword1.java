package Oops;

class Second{
	
	String name;
	
	public void show(String name) {
		 
		this.name = name;
		System.out.println("Name is : "+this.name);
	}
}

public class ThisKeyword1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Second d = new Second();
		
		d.show("Shubham");

	}

}
