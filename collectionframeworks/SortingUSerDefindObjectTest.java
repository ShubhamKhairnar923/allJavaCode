package collectionframeworks;

import java.util.ArrayList;
import java.util.*;

class Employee implements Comparable<Employee>{
	int empid;
	String name;
	
	public Employee(int empid , String name)
	{
		this.empid=empid;
		this.name=name;
	}
	
	public String toString()
	{
		return this.empid + " "+ this.name;
	}
	
	public int compareTo(Employee std)
	{
		return this.empid - std.empid;
	}
}





public class SortingUSerDefindObjectTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(2,"Shubham"));
		list.add(new Employee(1,"Rahul"));
		list.add(new Employee(3,"Dinesh"));
		
		
		//displaying
		for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i));
		}
		
		//sorting
        Collections.sort(list);	
        
        System.out.println("\nAfter Sorting :\n");
        for(int i=0;i<list.size();i++)
        {
        	System.out.println(list.get(i));
        }

	}

}
