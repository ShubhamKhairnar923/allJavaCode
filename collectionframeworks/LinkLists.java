package collectionframeworks;

import java.util.LinkedList;

public class LinkLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> l1 = new LinkedList<>();
		
		l1.add("B");
		l1.add("C");
		l1.add("D");
		System.out.println(l1);
		
		l1.addFirst("A");
		l1.addLast("E");
		System.out.println(l1);
		
		
		l1.removeFirst();
		l1.removeLast();
		System.out.println(l1);

	}

}
