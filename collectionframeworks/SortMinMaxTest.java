package collectionframeworks;

import java.util.ArrayList;
import java.util.*;

public class SortMinMaxTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list = new ArrayList<>();
		list.add(100);
		list.add(2);
		list.add(66);
		list.add(22);
		list.add(10);
		
		System.out.println(list);
		
		//sorting
//		Collections.sort(list);
//		System.out.println(list);
		
		//minimum
		int minv = Collections.min(list);
//		System.out.println(minv);
		
		//maximum
		int maxv = Collections.max(list);
//		System.out.println(maxv);
		
		//swap
//		Collections.swap(list,0,4);
//		System.out.println(list);	
		
		
		//reverse
		 Collections.reverse(list);
		 System.out.println(list);

	}

}
