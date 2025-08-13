package collectionFrameworkPractice;

import java.util.Stack;
import java.util.Vector;

public class StatckDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stack<Integer> stack = new Stack<Integer>();
		stack.push(1);
		stack.push(2);
		stack.push(3);
		stack.push(4);
		stack.push(5);
		System.out.println(stack);
		Integer removeElement = stack.pop();
		System.out.println(removeElement);
		Integer peek =  stack.peek();
		System.out.println(peek);
		System.out.println(stack);
		System.out.println(stack.isEmpty());
		System.out.println(stack.size());
		
		int search =  stack.search(3);
		System.out.println(search);
//		4 - index 1
//		3 - index 2
//		2 -  index 3
//		1 - index 4

	}

}
