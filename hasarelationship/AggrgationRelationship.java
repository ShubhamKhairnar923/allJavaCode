package hasarelationship;

//aggrigation relationship
//

class Department
{
	private String name;
	
	public Department(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
}

class Employee{
	
	private String name;
	private Department department;
	
	public Employee(String name, Department department) {
		
		this.name = name;
		this.department = department;
	}
	
	public String getName() {
		return name;
	}
	
	public Department getDepartment() {
		return department;
	}
}

public class AggrgationRelationship {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Department salesDept = new Department("sales");
		
		Employee employee1 = new Employee("Shubham",salesDept);
		
		System.out.println(employee1.getName()+" work in the "+employee1.getDepartment().getName()+" department");

	}

}
