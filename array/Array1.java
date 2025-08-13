package array;

import java.util.Arrays;

import com.mysql.cj.x.protobuf.MysqlxDatatypes.Array;

public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String[]  name = new String[10];
//		name[0]="shubham";
//		name[1]="rohit";
//		System.out.println(Arrays.toString(name));
//		System.out.println(name.length);
//		System.out.println(name[0]);
		
		
		
//		System.out.println("==========================================");
		
//		name2[0]="bhumrah";
//		System.out.println(Arrays.toString(name2));
//		System.out.println(name2.length);
//		System.out.println(name2[0]);
		
	
		
		
		
		int[] nums = {23,45,6,78,98,7,88 , 2 , 100};
//		
//		for(int i =1;i<nums.length;i++) {
//			if(nums[i] % 2 == 0) {
//				System.out.print(nums[i]);
//			}
//			System.out.println();
//		}
		
		
		
		
//		==================
		
//		int sum=0;
//		
//		for(int i=0;i<nums.length;i++) {
//			
//			sum = sum + nums[i];
//		}
//		System.out.println(sum);
		
		
		
//		==========================
		
//		prime number
//		int  c=0;
//		for(int i = 0;i<nums.length;i++) {
////			c=0;
//			for(int j=2;j<nums[i]/2;j++) {
//				if(nums[i] % j == 0) {
//					c++;
//					break;
//				}
//			}
////			System.out.println(nums[i]+" - "+(c==0 ? "Prime" : "Not Prime"));
//			if(c == 0) {
//				System.out.println(nums[i]+" its a prime number");
//			}
//			else {
//				System.out.println(nums[i]+" its a not prime number");
//			}
//		}

		
		
		//palidrom
//		int num , t ,rev=0;
//		for(int i=0;i<nums.length;i++) {
//			
//			num = nums[i];
//			
//			while(num != 0) {
//				
//				t = num % 10;
//				rev = (rev*10)+t;
//				num = num/10;
//			}
//			if(num == rev)
//			{
//				System.out.println(num);
//			}
//			else {
//				System.out.println(num+" It is a not palindrome number");
//			}
//			
//		}
		
		
//		even odd
		
//		int[] even = new int[10];
//		int[] odd = new int[10];
//		
//		for(int i =0 ;i<nums.length;i++) {
//			
//			if(nums[i]%2 == 0) {
//				even[i]=nums[i];
//			System.out.println(even[i]+" its a even number");
//			}
//			else {
//				odd[i]=nums[i];
//				System.out.println(odd[i]+" its a odd number");
//			}
//		}
		
		
		
		
		//highest number
		
//		int highest_value = nums[0];
//		
//		for(int i=0;i<nums.length;i++) {
//			if(nums[i]>highest_value) {
//				highest_value = nums[i];
//			}
//		}
//		System.out.println(highest_value);
		
//		int highestvalue = nums[0];
//		
//		for(int i=0;i<nums.length;i++) {
//			if(nums[i]>highestvalue) {
//				highestvalue = nums[i];
//			}
//		}
//		System.out.println(highestvalue);
		
		
		//Second highest value
//		int[] nums = {23,45,6,78,98,7,88 , 2 , 100};
		
//        int highest_value = nums[0];
//        int Second_value = nums[0];
//		
//		for(int i=0;i<nums.length;i++) {
//			if(nums[i]>highest_value) {
//				Second_value = highest_value;
//				highest_value = nums[i];
////				System.out.println(nums[i]+" nums");
////				System.out.println(highest_value+" high");
////				System.out.println(Second_value+" second");
//			}
//			else if(nums[i]>Second_value) {
//				Second_value = nums[i];
////				System.out.println(nums[i]+" nums2");
////				System.out.println(Second_value+" second2");
//			}
//		}
//		System.out.println(highest_value);
//		System.out.println(Second_value);
		
		
		
		
		
		//lowest value in array
		
//		int lowest_value = nums[0];
//		
//		for(int i = 0;i<nums.length;i++) {
//			
//			if(nums[i]<lowest_value) {
//				
//				lowest_value = nums[i];
//			}
//		}
//		System.out.println(lowest_value);
		
		
		
		
		//highest even number in array
		
//		int[] even = new int[10];
//		int[] odd = new int[10];
//		int highest_value = nums[0];
//		
//		for(int i =0 ;i<nums.length;i++) {
//			
//			if(nums[i]%2 == 0) {
//				even[i]=nums[i];
//			System.out.println(even[i]+" its a even number");
//			}
//			
//			for(int j =0 ;j<even.length;j++) {
//				 if(even[j] > highest_value) {	
//				highest_value = even[j];
//				System.out.println(highest_value);
//			}
//			}
//		}
		
	//sort
//		int[] nums = {12,3,45,2,34,8} ;
		int temp=0;
		
		System.out.println("original array : ");
		System.out.println(Arrays.toString(nums));
		for(int i=0;i<nums.length;i++) {
			
			for(int j=i+1;j<nums.length;j++) {
				
				 if(nums[i] > nums[j]) {
					 temp = nums[i];    
	                   nums[i] = nums[j];    
	                   nums[j] = temp;  
				 }
			}
		}
//		System.out.println();
		System.out.println(Arrays.toString(nums));
		
		
		
		
		
		
//		=======evenoddsort========
		
//		int[] arr = {12,3,45,2,34,8};
		
//		int incrementindex=0;
//		
//		for(int i=0 ; i<arr.length;i++) {
//			
//			if(arr[i]%2 == 0) {
//				int temp = arr[i];
//				arr[i]=arr[incrementindex];
//				arr[incrementindex]=temp;
//				incrementindex++;
//			}
//		}
//		
//		System.out.println(Arrays.toString(arr));
		
		
		
		

     
     
   

		
		
		
					
			
	
		
		
	
		
		
		
	
		
		
		
		
	}

}
