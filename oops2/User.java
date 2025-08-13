package oops2;

public class User {
	
	String name = "Shubham";
	int age = 24;
	String city = "Dahanu";
	String email = "khairnarshubham.gmail.com";
	
	public void intro() {
		System.out.println("hello my name is "+name+" i am "+age+" years old "+" i am from "+city+" my email is "+email);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		User obj;
		obj = new User();
		System.out.println(obj.name);
		System.out.println(obj.age);
		System.out.println(obj.city);
		System.out.println(obj.email);
		
		obj.intro();
		
		User obj1;
		obj1 = new User();
		System.out.println(obj1.name);
		System.out.println(obj1.age);
		System.out.println(obj1.city);
		System.out.println(obj1.email);
		
		obj1.intro();
		
		User obj2;
		obj2 = new User();
		System.out.println(obj2.name);
		System.out.println(obj2.age);
		System.out.println(obj2.city);
		System.out.println(obj2.email);
		
		obj2.intro();
		
		
		
		

	}

}
