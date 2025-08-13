package collectionFrameworkPractice;

import java.net.Inet4Address;
import java.util.LinkedList;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vector<Integer> vector = new Vector<Integer>(5,3);
		vector.add(1);
		vector.add(1);
		vector.add(1);
		vector.add(1);
		vector.add(1);
		System.out.println(vector.capacity());
		vector.add(1);
		System.out.println(vector.capacity());
		vector.add(1);
		vector.add(1);
		System.out.println(vector.capacity());
		vector.add(1);
		System.out.println(vector.capacity());
		
		LinkedList<Integer> linkedList = new LinkedList<Integer>();
		linkedList.add(1);
		linkedList.add(2);
		linkedList.add(3);
		Vector<Integer> vector1 = new Vector<Integer>(linkedList);
		System.out.println(vector1);

	}

}
