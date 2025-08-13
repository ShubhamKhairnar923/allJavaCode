package collectionFrameworkPractice;

import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentLinkedDequeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
	        deque.add("Element1");
	        deque.addFirst("Element0");
	        deque.addLast("Element2");
	        System.out.println(deque);

	        String first = deque.removeFirst();
	        String last = deque.removeLast();

	}

}
