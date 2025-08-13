package collectionFrameworkPractice;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	     LinkedList<Integer> linkedList = new LinkedList<Integer>();
	     linkedList.add(1);
	     linkedList.add(2);
	     linkedList.add(3); 
	     linkedList.get(2);//0(n)
	     linkedList. addLast(4);//0(1)
	     linkedList.addFirst(0);//0(1)
	     linkedList.getFirst();
	     linkedList.getLast();
	     System.out.println(linkedList);
//	     linkedList.removeFirst();
//	     linkedList.removeLast();
	     linkedList.removeIf(x -> x % 2 == 0);
	     System.out.println(linkedList);
	     
	     LinkedList<String> animals = new LinkedList<String>(Arrays.asList("Cat","Dog","Elephant"));
	     LinkedList<String> animalsRemove = new LinkedList<String>(Arrays.asList("Dog","Lion"));
	     animals.removeAll(animalsRemove);
	     System.out.println(animals);
	     
	}
}
	
	


