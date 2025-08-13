package revision1;

public class String4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s1 = "This is our string topic java lecture";
//		String[] word = s1.split("\\s",3);
//		for(String w:word)
//		{
//			System.out.println(w);
//		}
//		
//		System.out.println(s1.contains("topic"));
//		System.out.println(s1.contains("javascript"));
//		
//		String dt = String.join("-","7","4","2024");
//		System.out.println(dt);
//		
//		String dt1 = String.join("/","7","4","2024");
//		System.out.println(dt1);
//		
//		System.out.println(String.join("@","This","is","over"));
		
//		==============================
		
//		String s1 = "Hello";
//		System.out.println(s1.replace("H", "F"));
//		
//		String s2 = "This is our string java our lecture";
//		System.out.println(s2.replaceAll("our", "your"));
//		
//		System.out.println(s2.replaceFirst("our", "ours"));
		
//		===============================
		
//		String s1 = "abcdcba";
//		System.out.println(s1.length());
//		String st = "";
//		for(int i = s1.length()-1;i >= 0;i--)
//		{
//			st = st + s1.charAt(i);
//		}
//		System.out.println(st);
//		if(s1.equals(st)) {
//			System.out.println("Its a palidrom");
//		}
//		else {
//			System.out.println("Its a not palidrom");
//		}
		
		
//		=============================
		
//		String s = "Hello World";
//		int count = 0;
//		for(int i = 0;i<s.length();i++) {
//			if(s.charAt(i)!= ' ')
//			{
//			   count++;
//			}
//		}
//		System.out.println(count);
		
		
//		===========================
		
//		String s = "abcdcba";
//		int count = 0;
//		for(int i = 0;i<s.length();i++) {
//			if(s.charAt(i)== 'a')
//			{
//			   count++;
//			}
//		}
//		System.out.println(count);
		
		
// 
//		=======================
		
		
//		String s = "Hello World";
//		int count = 0;
//		for(int i = 0;i<s.length();i++) {
//			if(s.charAt(i)== ' ')
//			{
//			   count++;
//			}
//		}
//		System.out.println(count);
		
//		==============================
		
		String s = "abced";
		
		int v=0,c=0;
		
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			
			if(Character.isLetter(ch))
			{
				if(ch=='a'||ch=='e'||ch=='0'||ch=='m'||ch=='n')
				{
					v++;
				}
				else{
					c++;
				}
			}
		}
		System.out.println("number of vowel "+v);
		System.out.println("number of consonants "+c);
		
	}

}
