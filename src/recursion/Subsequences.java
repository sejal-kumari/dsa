package recursion;
import java.util.ArrayList;
import java.util.List;

public class Subsequences {
	public static void printSubsequences(int i, List<Integer> l, int[] arr) {
		int n = arr.length;
		if(i == n) {
			System.out.println(l);
			return;
		}
		
		l.add(arr[i]);
		printSubsequences(i + 1, l, arr);
		
		l.remove(l.size()- 1);
		printSubsequences(i+1,l,arr);
		
	}
	public static void main(String[] args) {
		int[] arr = {3,1,2};
		List<Integer> l = new ArrayList<>();
		printSubsequences(0,l,arr);
	}

}
