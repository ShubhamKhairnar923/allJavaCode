package Encapsulation;

class Student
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
		return "Student [rno=" + rno + ", name=" + name + ", std=" + std + ", fees=" + fees + "]";
	}
	
	
}

public class EncapsulationStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student obj = new Student();
		obj.setRno(25);
		obj.setName("Shubham Khairnar");
		obj.setStd(12);
		obj.setFees(15000);
		
//		obj.toString();
		
		System.out.println("Student details are follow ");
		System.err.println("Student name is "+obj.getName());
		System.err.println("Student roll number is "+obj.getRno());
		System.err.println("Student standar is "+obj.getStd());
		System.err.println("Student Fees is "+obj.getFees());

	}

}
