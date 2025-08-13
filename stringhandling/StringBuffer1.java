package stringhandling;

public class StringBuffer1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = new String("Hello");
		s.concat("World");
		System.out.println(s);
		
		StringBuffer sb=new StringBuffer("Hello");
		sb.append("World");
		System.out.println(sb);
		
		StringBuffer sb5 = new StringBuffer();
		System.out.println(sb5.capacity());
		
		StringBuffer sb1 = new StringBuffer("Hello");
		sb1.insert(1, "World");
		System.out.println(sb1);
		
		StringBuffer sb2 = new StringBuffer("Hello");
		sb2.replace(1, 3, "World");//from 1 (3-1)
		System.out.println(sb2);
		
		StringBuffer sb3 = new StringBuffer("Hello");
		sb3.delete(1, 3);
		System.out.println(sb3);
		
		sb3.delete(1, 4);
		System.out.println(sb3);
		
		StringBuffer sb4 = new StringBuffer("Hello");
		sb4.reverse();
		System.out.println(sb4);
		
		
		
		
	}

}
