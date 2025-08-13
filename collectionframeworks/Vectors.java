package collectionframeworks;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;

//import javax.swing.text.html.HTMLDocument.Iterator;

public class Vectors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Vector<String> v = new Vector<>();
//		v.add("one");
//		v.add("two");
//		v.add("three");
//		v.add("four");
//		
//		
//		Iterator<String> it = v.iterator();
//		
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
		
//		Vector v = new Vector();
//		
//		for(int i=0;i<10;i++)
//		{
//			v.addElement(i);
//		}
//		System.out.println(v);
//		
//		Enumeration en = v.elements();
//		
//		while(en.hasMoreElements())
//		{
//			Integer i = (Integer)en.nextElement();
//			System.out.println(i);
//		}
		
		
		
		
//		Vector<Integer> list = new Vector<Integer>(5,3);
//		list.add(1);
//		list.add(1);
//		list.add(1);
//		list.add(1);
//		list.add(1);
//		System.out.println(list.capacity());
//		list.add(1);
//		System.out.println(list.capacity());
//		list.add(1);
//		list.add(1);
//		System.out.println(list.capacity());
//		list.add(1);
//		System.out.println(list.capacity());
		
//		LinkedList<Integer> linkedlist = new LinkedList<Integer>();
//		linkedlist.add(1);
//		linkedlist.add(2);
//		linkedlist.add(3);
//		Vector<Integer> vector1 = new Vector<Integer>(linkedlist);
//		System.out.println(vector1);
//		for(int i=0;i<vector1.size();i++) {
//			System.out.println(vector1.get(i));
//		}
//		vector1.clear();
//		System.out.println(vector1);
		
		
		
		
		
		
		  Vector<Integer> list = new Vector<>();
	        Thread t1 = new Thread(() -> {
	            for (int i = 0; i < 1000; i++) {
	                list.add(i);
	            }
	        });
	        Thread t2 = new Thread(() -> {
	            for (int i = 0; i < 1000; i++) {
	                list.add(i);
	            }
	        });

	        t1.start();
	        t2.start();

	        try {
	            t1.join();
	            t2.join();
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        System.out.println("Size of list: " + list.size()); // Output: 2000
		
		
		
		
		
		
		
		
		

	}

}
