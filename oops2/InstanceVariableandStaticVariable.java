package oops2;

class Student{
	
	String sname;
	int sid;
	static String collegename = "theem college";
	
	public Student(String sname , int sid) {
		
		this.sname = sname;
		this.sid = sid;
	}
	
	public void display() {
		System.out.println(sname+"      "+sid);
	}
}

public class InstanceVariableandStaticVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s1 = new Student("Shubham",25);
//		s1.display();
		
//		System.out.println(s1.sname);
//		System.out.println(s1.sid);
		
		Student s2 = new Student("Rohit",45);
//		s2.display();
//		
//		System.out.println(s2.sname);
//		System.out.println(s2.sid);
		
		//static 
		
		System.out.println(Student.collegename);//class name . static variable name
		
		System.out.println(s1.collegename);
		System.out.println(s2.collegename);
		
		s1.collegename = "katghara college"; //to save memory
		System.out.println(s1.collegename);
		System.out.println(s2.collegename);

	}

}
