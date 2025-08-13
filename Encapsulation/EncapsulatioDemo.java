package Encapsulation;

class Employee
{
	private int id;
	private String name;
	private int age;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
	
}

public class EncapsulatioDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee obj = new Employee();
		obj.setId(101);
		obj.setName("Shubham Khairnar");
		obj.setAge(23);
		
		System.out.println("Employee details are follow");
		System.out.println("Employee id is "+obj.getId());
		System.out.println("Employee name is "+obj.getName());
		System.out.println("Employee age is "+obj.getAge());
		
		
		Employee obj1 = new Employee();
		obj1.setId(102);
		obj1.setName("Rohit Sharma");
		obj1.setAge(35);
		
		System.out.println("Employee details are follow");
		System.out.println("Employee id is "+obj1.getId());
		System.out.println("Employee name is "+obj1.getName());
		System.out.println("Employee age is "+obj1.getAge());

	}

}
