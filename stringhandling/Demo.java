package stringhandling;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = new String("Java");
		String s2 = "Java";
		System.out.println(s1.equals(s2));
		
		StringBuffer sbf1 = new StringBuffer("Java");
		StringBuffer sbf2 = new StringBuffer("Java");
		System.out.println(sbf1.equals(sbf2));
		
		StringBuilder sb1 = new StringBuilder("Java");
		StringBuilder sb2 = new StringBuilder("Java");
		System.out.println(sb1.equals(sb2));
		
		

	}

}
