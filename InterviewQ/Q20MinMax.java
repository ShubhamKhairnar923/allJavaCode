package InterviewQ;

public class Q20MinMax {
//	
//	static int getMin(int arr[] , int n) {
//		
//		int res = arr[0];
//		
//		for(int i=0;i<n;i++) {
//			res = Math.min(res, arr[i]);
////			return res;
//		}
//		return res;
//	}
	
	
//static int getMax(int arr[] , int n) {
//		
//		int res = arr[0];
//		
//		for(int i=0;i<n;i++) {
//			res = Math.max(res, arr[i]);
////			return res;
//		}
//		return res;
//	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int arr[] = { 12, 1234, 45, 67, 1 };
//	        int n = arr.length;
//	        System.out.println("Minimum element of array: " + getMin(arr, n));
//	        System.out.println("Maximum element of array: " + getMax(arr, n));
		 
		 int max = arr[0];
		 int min = arr[0];
		 
		 for(int i=0;i<=arr.length-1;i++) {
			 
			 if(arr[i]>=max) {
				 max = arr[i];
			 }
			 else if(arr[i]<=min) {
				 min = arr[i];
			 }
		 }
		 System.out.println("max "+max);
		 System.out.println("min "+min);


	}

}
