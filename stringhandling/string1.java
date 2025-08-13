package stringhandling;

public class string1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Hello";
		String s2 = "Hello";
		String s3 = "Hello";
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		
		String s4 = new String("Hi");
		String s5 = new String("Hi");
		System.out.println(s4.hashCode());
		System.out.println(s5.hashCode());
		
		System.out.println(s4==s5);
		
		String s6 = new String("Shubham");
		String s7 = new String("Rohit");
		System.out.println(s6.hashCode());
		System.out.println(s7.hashCode());
		
		System.out.println(s6==s7);
		
		
		
		
		

	}

}
