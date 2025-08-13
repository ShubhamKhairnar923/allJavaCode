package java8features;

interface MyInterface{
	void showInterfaceInfo();
}

public class MethodInterface1 {
	
	static void show() {
		System.out.println("This is called using method reference");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyInterface ref = MethodInterface1::show;
		ref.showInterfaceInfo();
		
		

	}

}
