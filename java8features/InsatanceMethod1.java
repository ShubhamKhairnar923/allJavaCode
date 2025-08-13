package java8features;

interface JavaInterface{
	void showInterfaceInfo();
}


public class InsatanceMethod1 {
	
	 void show() {
		System.out.println("This is called using instance method interface");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InsatanceMethod1 demo = new InsatanceMethod1();
		
		JavaInterface j1 = demo::show;
		j1.showInterfaceInfo();
		
		
		

	}

}
