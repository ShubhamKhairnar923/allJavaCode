package Interfaces;



//interface Dog{
//	public void display();
//}
//
//interface Cat{
//	public void display();
//}
//
//class Lion implements Dog,Cat{
//	public void display() {
//		System.out.println("Shubham");
//	}
//}

class AA{
	public void display() {
		System.out.println("Shubham");
	}
}

class BB{
	public void display() {
		System.out.println("Rohit");
	}
}

class CC extends AA{
	public void display() {
		System.out.println("Overriding");
	}
}




public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Lion obj = new Lion();
//		obj.display();
		
		CC obj = new CC();
		obj.display();
		
		

	}

}
