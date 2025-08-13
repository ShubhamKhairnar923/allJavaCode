package hasarelationship;

class Dept{
	
	private String name;
	
	public Dept(String name) {
		this.name = name;
	}
	
	public String getName() {
		
		return name;
	}
}

class Emp {
	
	private String name;
	private Dept dept;
	
	public Emp(String name , Dept dept) {
		
		this.name = name;
		this.dept = dept;
	}
	
	public String getName() {
		
		return name;
	}
	
	public Dept getDept() {
		
		return dept;
	}
}

public class AggrgationRpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dept salesDept = new Dept("Sales");
		
		Emp emp1 = new Emp("Shubham",salesDept);
		
		System.out.println(emp1.getName()+" work in the "+emp1.getDept().getName()+" department");

	}

}
