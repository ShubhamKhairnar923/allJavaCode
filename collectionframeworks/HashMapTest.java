package collectionframeworks;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap hs = new HashMap();
		hs.put(1,"Ramesh");
		hs.put(3,"Akshay");
		hs.put(2,"Rishite");
		hs.put(4,"Rushali");
		hs.put(5,"Reshma");
		
		Set set = hs.entrySet();
		
		Iterator itr = set.iterator();
		while(itr.hasNext())
		{
			Map.Entry entry = (Map.Entry)itr.next();
			
			System.out.println(entry.getKey()+": "+entry.getValue());
		}


	}

}
