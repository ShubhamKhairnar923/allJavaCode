package innerclass;

interface Questech{
	
	public void display();
}

class AnonymousDEmo{
	
	public void info() {
		
		Questech q = new Questech() //Anonymous Inner Class
				{
			      public void display() {
			    	  System.out.println("Questech is IT training institute");
			      }
				};
				
				q.display();	
	}
}

public class AnonymousInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AnonymousDEmo obj = new AnonymousDEmo();
		obj.info();

	}

}
