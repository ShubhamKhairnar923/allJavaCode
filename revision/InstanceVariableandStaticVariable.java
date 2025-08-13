package revision;

class Student
{
	String name;
	int sid;
	static String collegename = "Theem college";
	
	public Student(String name,int sid)
	{
		this.name = name;
		this.sid = sid;
	}
	
	public void diplay()
	{
		System.out.println("sname "+name);
	}
}

public class InstanceVariableandStaticVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//call to instance variable
		
		Student obj = new Student("Shubham",24);
//		obj.diplay();
//		System.out.println(obj.name);
//		System.out.println(obj.sid);
		
		Student obj1 = new Student("Rohit",45);
//		obj1.diplay();
//		System.out.println(obj1.name);
//		System.out.println(obj1.sid);
		
		//call to static vaiable
		
		System.out.println(Student.collegename);
		
		System.out.println(obj.collegename);
		System.out.println(obj1.collegename);
		
		obj1.collegename = "Katghara polytechnic";//no save in memory
		System.out.println(obj.collegename);
		System.out.println(obj1.collegename);
		
		
		
		
		

	}

}
