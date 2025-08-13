package InterviewQ;

public class Q19PeakElement {
	
	public static int peakvalue(int arr[] , int n) {
		
        // Handle edge cases for first and last element  
		if(n == 1)
		return 0;
		
		if(arr[0] >= arr[1])
		return 0;
		
		if(arr[n-1] >= arr[n-2])
			return n-1;
		
	      // Check for a peak element in the middle of the array
		for(int i=1;i < n-1;i++) {
			
			if(arr[i] >= arr[i-1] && arr[i] >= arr[i+1] ) {
				return i;
			}
		}
		return 0;
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1, 3, 20, 4, 1, 0 };
		int n = arr.length;
		System.out.println("Index of a peak point is " + peakvalue(arr, n));
		
	
		
		

	}

}
