package collectionFrameworkPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;

class MComparator implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		
//		return o1 - o2;
		return o2 - o1;
	}
	
	
}

class StringLenghtComparator implements Comparator<String>{

	@Override
	public int compare(String o1, String o2) {
		// TODO Auto-generated method stub
	
//		return o1.length() - o2.length();
		return o2.length() - o1.length();
	}
	
}

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		ArrayList<Integer> list = new ArrayList<Integer>();
//		System.out.println(list.getClass().getName());
//		
//		List<String> list1 = Arrays.asList("Monday","Tuesday");
//		System.out.println(list1.getClass().getName());
//		list1.set(1, "wensday");
//		System.out.println(list1);
//		
//		String[] array = {"apple","banana"};
//		List<String> list2 = Arrays.asList(array);
//		System.out.println(list2.getClass().getName());
//		
//		List<String> list4 = new ArrayList<String>(list2);
//		list4.add("mango");
//		System.out.println(list4);
//		 
//		List<Integer> list3 = List.of(1,2,3,4);
		
		
		
//		list.add(1);
//		list.add(5);
//		list.add(80); 
//		System.out.println(list.get(2));
//		System.out.println(list.size());
//		for(int i=0;i<list.size();i++) {
//			System.out.println(list.get(i));
//		}
//		
//		for(int x : list) {
//			System.out.println(x);
//		}
//		
//		System.out.println(list.contains(5));
//		System.out.println(list.contains(50));
		
//		list .remove(2);
//		
//		for(int x : list) {
//			System.out.println(x);
//		}
		
//		list.add(2,50);
//		
//		for(int x : list) {
//			System.out.println(x);
//		}
		  
//		list.set(2, 50);
//		for(int x : list) {
//			System.out.println(x);
//		}
		
		
		List<String> words = Arrays.asList("banana","apple","data");
//		words.sort(new StringLenghtComparator());
		words.sort((a , b) -> a.length() - b.length());
		System.out.println(words);
		
//		List<Integer> list = new ArrayList<Integer>();
//		list.add(2);
//		list.add(1);
//		list.add(3);
//		list.add(0,0);
//		System.out.println(list);
		
//		Collections.sort(list);
//		list.sort(null);
//		list.sort(new MyComparator());
//		System.out.println(list);
		
		
		
//		list.remove(Integer.valueOf(1));
//		System.out.println(list);
		
//		Object[] array =  list.toArray();
//		Integer[] array1 = list.toArray(new Integer[0]);
		
		
//		
//		List<Integer> list1 =  List.of(4,5,6,7,8,9);
//		list.addAll(list1);
//		System.out.println(list);
		
//		List<String> fruits = new ArrayList<String>();
//		fruits.add("Apple");
//		fruits.add("Apple");
//		fruits.add("Banana");
//		fruits.add("Cherry");
//		fruits.add("Banana");
//		fruits.add("Date");
//		
//		fruits.remove("Apple");
//		System.out.println(fruits);
		
		
		
		
		
		

	}

}
