package Encapsulation;

import java.util.Scanner;

class Student1
{
	private int rno;
	private String name;
	private int std;
	private long fees;
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getStd() {
		return std;
	}
	public void setStd(int std) {
		this.std = std;
	}
	public long getFees() {
		return fees;
	}
	public void setFees(long fees) {
		this.fees = fees;
	}
	@Override
	public String toString() {
		return "Student1 [rno=" + rno + ", name=" + name + ", std=" + std + ", fees=" + fees + "]";
	}
	
	
}

public class EncapsulationStudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		
		
		
		int n ,srno , sstd ;
		long sfees;
		String sname;
		
		
		
		Student1 s[] = new Student1[25];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many student");
		
		n = sc.nextInt();
		
		System.out.println("Enter "+n+" student in formation");
		
		for(int i=0;i<n;i++) {
			
			s[i].srno = sc.nextInt();
			s[i].sname = sc.next();
			s[i].sstd = sc.nextInt();
			s[i].sfees = sc.nextLong();
		}
		
		System.out.println(n+" Student details are as follow ");
		
		for( int i=0;i<n;i++) {
			
			System.out.println(i+" ");
		}
		
		

	}

}
