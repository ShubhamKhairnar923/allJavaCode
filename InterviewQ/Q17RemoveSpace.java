package InterviewQ;

public class Q17RemoveSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		public String removeWhiteSpaces(String input) {
			StringBuilder output = new StringBuilder();
			
			char[] charArray = input.toCharArray();
			
			for (char c : charArray) {
				if (!Character.isWhitespace(c))
					output.append(c);
			}
			
			return output.toString();
		}
	
	}

}
