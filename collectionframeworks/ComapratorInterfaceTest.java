package collectionframeworks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

class Student{
	
	int roll;
	String name;
	
	 Student(int roll , String name)
	{
		this.roll=roll;
		this.name=name;
	}
	
	public String toString()
	{
		return roll + " "+name;
	}
}

class MyComparator implements Comparator<Student>
{
	public int compare(Student s1 , Student s2)
	{
		if(s1.roll == s2.roll)
			return 0;
		else if(s1.roll > s2.roll)
			return 1;//this is for ascending
		else return -1;
		
//		if(s1.roll == s2.roll)
//			return 0;
//		else if(s1.roll > s2.roll)
//			return -1;//this is for desascending
//		else return 1;
	}
}


public class ComapratorInterfaceTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		TreeSet<Student> ts = new TreeSet<Student>(new MyComparator());
//		ts.add(new Student(45,"Rahul"));
//		ts.add(new Student(11,"Adam"));
//		ts.add(new Student(13,"Alex"));
//		
//		System.out.println(ts);
		
		ArrayList<Student> ts = new ArrayList<Student>();
		ts.add(new Student(45,"Rahul"));
		ts.add(new Student(11,"Adam"));
		ts.add(new Student(13,"Alex"));
		
		Collections.sort(ts,new MyComparator());
		System.out.println(ts);
		
		
		
		
		
		

	}

}
