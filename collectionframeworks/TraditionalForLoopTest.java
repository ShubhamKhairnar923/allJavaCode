package collectionframeworks;

import java.util.LinkedList;

public class TraditionalForLoopTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> ls = new LinkedList<String>();
		ls.add("one");
		ls.add("two");
		ls.add("three");
		ls.add("four");
		
		System.out.println(ls.size());
		
		for(int i=0;i<ls.size();i++)
		{
			System.out.println(ls.get(i));
		}

	}

}
