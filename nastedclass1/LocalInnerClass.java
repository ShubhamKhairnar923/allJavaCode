package nastedclass1;

//Local innerClass = the class created inside the method

public class LocalInnerClass {
	
	private int s = 200;
	
	void display()
	{
		class Local{
			
			void show()
			{
				System.out.println("The Value is : "+s);
			}
		}
		
		Local l = new Local();
		l.show();
	}

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalInnerClass t = new LocalInnerClass();
		t.display();

	}

}
