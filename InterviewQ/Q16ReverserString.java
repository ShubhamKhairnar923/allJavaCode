package InterviewQ;

import java.util.Scanner;

public class Q16ReverserString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Shubham";
		
		System.out.println(reverse(str));

	}

	public static String reverse(String in) {
		
		if(in == null) {
			throw new IllegalArgumentException("Null is not valid number"); 
		}
		
			StringBuilder out = new StringBuilder(); 
		
		char[] chars = in.toCharArray();
		
		for(int i = chars.length - 1;i>=0;i--) {
			out.append(chars[i]);
		}
		
		return out.toString();
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the string");
//		String name = sc.nextLine();
//		
//		String reverse = reverseString(name);
//		System.out.println(reverse);
//		
//		sc.close();
//	}
//
//	
//	public static String reverseString(String str) {
//		
//		String[] words = str.split("\\s+");
//		
//		StringBuilder sb = new StringBuilder();
//		
//		for(int i = 0;i<=words.length-1;i++) {
//			sb.append(findString(words[i])).append(" ");
//		}
//		
//		return sb.toString().trim();
//	}
//	
//	public static String findString(String str1) {
//
//		StringBuilder sb1 = new StringBuilder(str1);
//		return sb1.reverse().toString();
	}
	
}
