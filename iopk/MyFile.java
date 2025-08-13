package iopk;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable
{
	transient int id;
//	int id;
	String name;
	double salary;
	public Employee(int id , String name , double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public Employee()
	{
		
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}
	
	public void setName(String name) {
		this.name = name;
	}


	public String getName() {
		return name;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}

	
	public double getSalary() {
		return salary;
	}

	
//	public boolean equals(Object o)
//	{
//		if(o instanceof Employee);
////		return false;
//	}
	
	public String toString()
	{
		return "id of Employee is = "+id+" name "+name+" salary "+salary;
	}
	

	

	
}

public class MyFile  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp = new Employee(1,"Shubham",100000);
		try
		{
			FileOutputStream fos = new FileOutputStream("new.ser");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			System.out.println(emp);
			oos.writeObject(emp);	
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
