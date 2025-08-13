package basics;

public class VowelConsonent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char ch = 'a';
		System.out.println("Character is "+ch);
		if(ch == 'a' || ch == 'e' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'O' || ch == 'U') {
			System.out.println(ch+" is a vowel");
		}
		else {
			System.out.println(ch+" is a consonent");
		}

	}

}
