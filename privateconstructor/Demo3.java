package privateconstructor;

//private constructor
//only one instance of the class is created

public class Demo3 {
	
	private static Demo3 demo3; //singleton instance
	
	private Demo3() { // call is given from inside class only
		
	}
	
	public static Demo3 getInstance() {
		
		if(demo3 == null) {
			 demo3 = new Demo3();
		}
		return demo3;
	}
	
	public void m1() {
		System.out.println("m1 method called");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo3 d3 = Demo3.getInstance();//only one instace is created and returned each time
		d3.m1();

	}

}
