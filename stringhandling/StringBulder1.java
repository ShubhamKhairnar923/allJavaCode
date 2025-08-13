package stringhandling;

public class StringBulder1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder sb5 = new StringBuilder();
		System.out.println(sb5.capacity());
		
		StringBuilder sb=new StringBuilder("Hello");
		sb.append("World");
		System.out.println(sb);
		
		StringBuilder sb1 = new StringBuilder("Hello");
		sb1.insert(2, "World");
		System.out.println(sb1);
		
		StringBuilder sb2 = new StringBuilder("Hello");
		sb2.replace(1, 3, "World");//from 1 (3-1)
		System.out.println(sb2);
		
		StringBuilder sb3 = new StringBuilder("Hello");
		sb3.delete(1, 3);
		System.out.println(sb3);
		
		sb3.delete(1, 4);
		System.out.println(sb3);
		
		StringBuilder sb4 = new StringBuilder("Hello");
		sb4.reverse();
		System.out.println(sb4);

	}

}
