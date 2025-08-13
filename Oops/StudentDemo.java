package Oops;

class Students
{
	int rollno , std , age ;
	String name;
}

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Students s1 = new Students();
		s1.rollno = 5;
		s1.std = 10;
		s1.age = 18;
		s1.name = "Shubham Khairnar";
		
		Students s2 = new Students();
		s2.rollno = 4;
		s2.std = 12;
		s2.age = 20;
		s2.name = "Abhishek sharma";
		
		Students s[] = new Students[2];
		
		s[0]=s1;
		s[1]=s2;
		
		System.out.println("Student details are as follow : ");
		
		for(int i = 0;i<s.length;i++)
		{
			System.out.println(s[i].rollno+" "+s[i].std+" "+s[i].age+" "+s[i].name);
		}

	}

}
