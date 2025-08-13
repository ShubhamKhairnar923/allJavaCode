package java8features;

import java.util.StringJoiner;

public class StringJoiner1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringJoiner joinNames = new StringJoiner(",");
		joinNames.add("Shubham");
		joinNames.add("Rohit");
		joinNames.add("Rahul");
		joinNames.add("Subhman");
		
		System.out.println(joinNames);

	}

}
