package array2;

import java.util.Arrays;

public class EvenOddSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {12,3,45,2,34,8};
		
		for(int i = 0;i<arr.length;i++) {
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println(arr);
		System.out.println(Arrays.toString(arr));

	}

}
