package collectionframeworks;

import java.util.LinkedHashSet;
//hashset
//equals()
//insertion order will be maintaion

public class LinkHasSetTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet<String> hs = new LinkedHashSet<String>();
	
		hs.add("B");
		hs.add("A");
		hs.add("D");
		hs.add("E");
		hs.add("C");
		hs.add("A");
		
		System.out.println(hs);

	}

}
