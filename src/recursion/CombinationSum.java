package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {
	public static void combinationSumI(int ind,List<Integer> ds,int target,int[] arr) {
		if(arr.length == ind || target < 0) {
			return;
		}
		if(target == 0) {
			System.out.println(ds);
			return;
		}
		
		if(arr[ind]<=target) {
			ds.add(arr[ind]);
			combinationSumI(ind,ds,target-arr[ind],arr);
			ds.remove(ds.size()-1);
		}
		combinationSumI(ind+1,ds,target,arr);	
		}
	
	//CombinationSum2-unique value,sorted order
	public static List<List<Integer>> combinationSumII(int[] candidates, int target) {
		List<List<Integer>> ans = new ArrayList<>();
		findCombinations(0,candidates,target,new ArrayList<>(),ans);
		return ans;
	}
	
	public static void findCombinations(int ind,int[] arr,int target,List<Integer> ds,List<List<Integer>> ans){
		if(target == 0) {
			ans.add(new ArrayList<>(ds));
			return;
		}
		for(int i =ind;i<arr.length;i++) {
			if(i>ind && arr[i]== arr[i-1]) continue;
			
			if(arr[i]>target) break;
			
			ds.add(arr[i]);
			findCombinations(i+1,arr,target-arr[i],ds,ans);
			ds.remove(ds.size()-1);
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr1 = {2,3,6,7};
		int[] arr2 = {1,1,2,3,4,5};
		Arrays.sort(arr2);
		combinationSumI(0,new ArrayList<>(),7,arr1);	
		System.out.println(combinationSumII(arr2,7));
		
	}
}
