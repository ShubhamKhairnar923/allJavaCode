package collectionframeworks;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> a1 = new ArrayList<>();
		a1.add("Shubham");
		a1.add("Rohit");
		a1.add("Virat");
		a1.add("Rahul");
		a1.add("Shubham");
		System.out.println(a1);
		System.out.println(a1.size());
		a1.add(1,"Sheyash");
		System.out.println(a1);
		System.out.println(a1.size());
		a1.remove("Rahul");
		System.out.println(a1);
		System.out.println(a1.size());
		
		ArrayList a2 = new ArrayList();
		a2.add("Shubham");
		a2.add(25);
		System.out.println(a2);			

	}

}
