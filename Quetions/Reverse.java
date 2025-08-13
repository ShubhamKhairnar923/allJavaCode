package Quetions;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int a = 123  , s;
//		
//		  while (a != 0)
//	        {
//	            s =  a % 10;
//	            System.out.print(s);
//	            a = a/10;
//	        
//	}
		
		
		String name = "aabbesf";
		
		String count = StringCount(name);
		System.out.println(count);
		
	}
	
	public static String StringCount(String str) {
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
			
			int count = 1;
			
			while(i+1 < str.length() && str.charAt(i) == str.charAt(i+1)) {
				
				count++;
				i++;
			}
//			sb.append(str.charAt(i)).append(count);
			sb.append(count);
		}
		return sb.toString();
	}
}
