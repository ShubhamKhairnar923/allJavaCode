package collectionframeworks;

import java.util.*;

public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> list = new ArrayList<String>();
		list.add("Ankit");
		list.add("Rahul");
		list.add("Rohit");
		list.add("Shubham");
		list.forEach(
				
			(n)->System.out.println(n)
				
		);
		

	}

}
