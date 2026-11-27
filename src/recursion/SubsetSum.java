package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SubsetSum {
	public static List<Integer> subsetSumI(int[] arr){
		List<Integer> ds = new ArrayList<>();
		getSubsetSumI(0,arr,0,ds);
		Collections.sort(ds);
		return ds;
	}
	
	private static void getSubsetSumI(int ind,int[] arr,int sum,List<Integer> ds) {
		if(ind == arr.length) {
			ds.add(sum);
			return ;
		}
		//pick approach
		getSubsetSumI(ind+1,arr,sum+arr[ind],ds);
		//Non pick
		getSubsetSumI(ind+1,arr,sum,ds);	
	}
	public static List<List<Integer>> subsetSumII(int[] nums){
		Arrays.sort(nums);
		List<List<Integer>> ans = new ArrayList<>();
		getSubsetSumII(0,nums,new ArrayList<>(),ans);
		return ans;	
	}
	
	private static void getSubsetSumII(int ind,int[] nums,List<Integer> ds,List<List<Integer>> ans) {
		ans.add(new ArrayList<>(ds));
		for(int i = ind; i< nums.length;i++) {
			if(i!=ind && nums[i] == nums[i-1]) continue;
			ds.add(nums[i]);
			getSubsetSumII(ind+1,nums,ds,ans);
			ds.remove(ds.size()-1);
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {3,1,2};
		int[] nums = {1,2,2,3};
		System.out.println(subsetSumI(arr));
		System.out.println(subsetSumII(nums));
		
	}
	
	
	
	

}
