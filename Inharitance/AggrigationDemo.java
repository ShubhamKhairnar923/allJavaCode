package Inharitance;

class Address{
	String city , state , country ;
	
	Address(String city,String state , String country){
		this.city = city;
		this.state = state;
		this.country = country;
	}
}

class Employee{
	
	int id , age;
	String name;
	Address addr;
	
	Employee(int id , String name , int age , Address addr)
	{
		this.id = id;
		this.name = name;
		this.age = age;
		this.addr = addr;
	}
	
	public void Display() {
		System.out.println("Display Employees id is : "+id);
		System.out.println("Display Employees name is : "+name);
		System.out.println("Display Employees age is : "+age);
		System.out.println("Display city is  : "+addr.city);
		System.out.println("Display state is   : "+addr.state);
		System.out.println("Display country is  : "+addr.country);
	}
}

public class AggrigationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Address a = new Address("Mumbai","Maharashtra","India");
		
		Employee e = new Employee(101,"Shubham",23,a);
		
		e.Display();

	}

}
