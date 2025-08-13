package Quetions;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first String");
		String str1 = sc.next();
		System.out.println("Enter the second String");
		String str2 = sc.next();
		
		// Remove all whitespace and convert to lowercase for uniform comparison
		str1 = str1.replaceAll("\\s", "").toLowerCase();
		str2 = str2.replaceAll("\\s", "").toLowerCase();
		
		 // If lengths differ, they can't be anagrams
		if(str1.length()!=str2.length()) {
			 System.out.println("lenght are differ");
		}
		
		// Convert strings to  character arrays
		char[] charArray1 = str1.toCharArray();
		char[] charArray2 = str2.toCharArray();
		
		  // Sort the character arrays
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		
		 // Compare the sorted arrays
//		Arrays.equals(charArray1, charArray2);
		
		if(Arrays.equals(charArray1, charArray2)) {
			System.out.println(str1+" and " + str2 + " are anagrams.");
		}
		else {
			System.out.println(str1+" and " + str2 + " are not anagrams.");
		}
		
		
				
		
		
		
		
		

	}

}
