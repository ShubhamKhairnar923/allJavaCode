package collectionframeworks;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetTtest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeSet<String> ts = new TreeSet<String>();
	
		ts.add("D");
		ts.add("A");
		ts.add("C");
		ts.add("B");
		System.out.println(ts);
		
		Iterator it = ts.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		
     TreeSet<Integer> ts1 = new TreeSet<Integer>();
		
		ts1.add(50);
		ts1.add(100);
		ts1.add(20);
		ts1.add(5);
		System.out.println(ts1);
		
		Iterator it1 = ts1.iterator();
		while(it1.hasNext()) {
			System.out.println(it1.next());
		}
		
		
		//Calculted ASCII values and campared to method is called //ouput is:Ajay, Vijay, raj, ram
		TreeSet<String> ts2 = new TreeSet<String>();
		ts2.add("raj");
		ts2.add("Vijay");
		ts2.add("ram");
		ts2.add("Ajay");
		System.out.println(ts2);

	}

}
