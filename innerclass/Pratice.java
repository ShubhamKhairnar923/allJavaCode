package innerclass;

interface Cool{
	
	public void show();
}

class Nice{
	
	public void info() {
		
		Cool c = new Cool() {
			
			public void show() {
				System.out.println("My name is shubham");
			}
		};
		c.show();
	}
}

public class Pratice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Nice n = new Nice();
		n.info();

	}

}
