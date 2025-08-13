package dsa;

public class BinerySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(binerySearch(new int[] {2,3,4,7,55,99,555},7));

	}
	
	public static int binerySearch(int[] arr , int x) {
		
		int l = 0 ;
		int r = arr.length -1;
		
		while(l <= r) {
			int mid = (l + r)/2;
			if(arr[mid] == x) {
				return mid;
			}
			else if(x < arr[mid]) {
				r = mid - 1;
			}
			else {
				l = mid + 1;
			}
		}
		return -1;
	}

}
