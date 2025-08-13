package collectionframeworks;

import java.util.ArrayDeque;

public class ArrayDequeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayDeque<String>  deque = new ArrayDeque<String>();
		deque.add("Shubham");
		deque.add("Rohit");
		deque.add("Rahul");
		deque.add("Axar");
		deque.add("Ishan");
		
		for(String s : deque)
		{
			System.out.println(s);
		}
		

	}

}
