package ShallowAndDip;

import java.util.Arrays;

public class ShallowDeep {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int[] arr = {23,45,32,12,3};
//		int[]arr2 = arr; //shallowcopy
//		arr2[0]=90;
//		System.out.println(Arrays.toString(arr));
//		System.out.println(Arrays.toString(arr2));
//		System.out.println(arr.hashCode());
//		System.out.println(arr2.hashCode());
	
		
		
		//Deep Copy
//		int[] arr = {23,45,32,12,3};
//		int[] arr2 = new int[arr.length];
//		for(int i=0;i<arr2.length;i++) {
//			
//			arr2[i]=arr[i];
//		}
//		arr2[0]=90;
//		System.out.println(Arrays.toString(arr));
//		System.out.println(Arrays.toString(arr2));
//		System.out.println(arr.hashCode());
//		System.out.println(arr2.hashCode());
		
		
		
		
		
		
		
		
		
		int[] arr = {23,45,32,12,3};
		int[] arr2 = Arrays.copyOf(arr,arr.length);
		arr2[0]=90;
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(arr2));
		System.out.println(arr.hashCode());
		System.out.println(arr2.hashCode());
		
		
	    
		
		

	}

}
