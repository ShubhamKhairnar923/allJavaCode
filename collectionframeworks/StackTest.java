package collectionframeworks;

import java.util.Stack;

import java.util.*;

public class StackTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<String> st = new Stack<String>();
		st.push("Shubham");
		st.push("Rohit");
		st.push("Soham");
		st.push("Virat");
		st.push("Ishan");
		System.out.println(st.pop());
		
		
//		st.pop();
		Iterator<String> itr = st.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
