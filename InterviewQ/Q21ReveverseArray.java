package InterviewQ;

import java.util.Arrays;

public class Q21ReveverseArray {
	
//	static void reverseArray(int arr[] , int start , int end) {
//		int temp;
//		
//		while(start < end) {
//			temp = arr[start];
//			arr[start] = arr[end];
//			arr[end] = temp;
//			start++;
//			end--;
//		}
//	}
//	
//	static void printArray(int arr[] , int size) {
//		for(int i = 0;i<size;i++) {
//			System.out.print(arr[i]+" ");
//			System.out.println();
//		}
//	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,2,3,4,5,6};
//		printArray(arr,6);
//		reverseArray(arr,0,5);
//		System.out.print("Reverse Array is \n");
//		printArray(arr,6);
		
		int start=0,end=arr.length-1;
		int temp;
		
		while(start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
		System.out.println(Arrays.toString(arr));
		

	}

}
