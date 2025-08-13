package collectionFrameworkPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
	
	private String name;
	
	private double gpa;

	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	
	
	
	
	
}

public class ComparatorP {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Student> studnets = new ArrayList<Student>();
		studnets.add(new Student("Charlie", 3.5));
		studnets.add(new Student("Bob", 3.7));
		studnets.add(new Student("Alice", 3.5));
		studnets.add(new Student("Akshit", 3.9));
		
//		Comparator<Student> comparator = Comparator.comparing(Student::getGpa);
//		Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed();
		Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName);
		studnets.sort(comparator);
		
		studnets.sort((o1 , o2) -> {
			if(o2.getGpa() - o1.getGpa() > 0) {
				return 1;
			}
			else if(o2.getGpa() - o1.getGpa() < 0) {
				return -1;
			}else {
//				return 0;
				return o2.getName().compareTo(o1.getName());
			}
		});
		for(Student s : studnets) {
			System.out.println(s.getName()+": "+s.getGpa());
		}
		
		Collections.sort(studnets,comparator);
	}

}
