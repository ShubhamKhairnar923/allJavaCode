package collectionframeworks;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TreaaHashTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap hs = new TreeMap();
		hs.put(1,"Ramesh");
		hs.put(3,"Rakesh");
		hs.put(2,"Rishite");
		hs.put(4,"Rushali");
		hs.put(4,"Reshma");
		
		Set set = hs.entrySet();
		
		Iterator itr = set.iterator();
		while(itr.hasNext())
		{
			Map.Entry entry = (Map.Entry)itr.next();
			
			System.out.println(entry.getKey()+": "+entry.getValue());
		}

	}

}
