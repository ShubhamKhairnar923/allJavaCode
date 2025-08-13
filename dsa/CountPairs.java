package dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountPairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int numsArray[] = {-1,1,2,3,1};
		
		int target = 2;
		

        // Convert array to a List
//        List<Integer> nums = Arrays.stream(numsArray).boxed().toList();
		
		  List<Integer> nums = new ArrayList<>(Arrays.stream(numsArray).boxed().toList());

		
		System.out.println(countPairs(nums, target));

	}
	
	public static int countPairs(List<Integer> nums , int target) {
		
		nums.sort((a,b)->a-b);
//		 nums.sort(Integer::compareTo);

		
		int res = 0;
		int l = 0;
		int r = nums.size()-1;
		
		while(l < r) {
			if(nums.get(l) + nums.get(r) < target) {
				res += r - 1;
				l++;
			}
			else {
				r--;
			}
			
		}
		
		return res;
	}

}
