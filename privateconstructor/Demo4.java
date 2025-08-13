package privateconstructor;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo3 obj = new Demo3(); //it will through error becuase it is private constuctor
		
		Demo3 d3 = Demo3.getInstance();//only one instace is created and returned each time
		d3.m1();

	}

}
