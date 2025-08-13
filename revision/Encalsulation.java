package revision;

class Person
{
	private String name;
	private int age;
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
		if(age > 0) {
			this.age = age;
		}
	}
	
	
}

public class Encalsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person p = new Person();
		p.setName("Shubham");
		p.setAge(24);
		
		System.out.println("My name is: "+p.getName());
		System.out.println("my age is: "+p.getAge());
		

	}

}
