package collectionframeworks;

import java.util.ArrayList;
import java.util.Collections;

public class StringSortTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> list = new ArrayList<>();
		list.add("F");
		list.add("C");
		list.add("Z");
		list.add("A");
		
		System.out.println(list);
		
		Collections.sort(list);
		System.out.println(list);
		

	}

}
