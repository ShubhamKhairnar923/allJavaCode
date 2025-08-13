package java8features;

interface MyInterface1{
	void showinfo();
}


public class ConstructorMethodReffernce1 {
	
	ConstructorMethodReffernce1(){
		System.out.println("Constructor using method reference");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyInterface1 ref = ConstructorMethodReffernce1::new;
		ref.showinfo();

	}

}
