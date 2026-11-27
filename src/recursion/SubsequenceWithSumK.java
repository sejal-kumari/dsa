package recursion;

import java.util.ArrayList;
import java.util.List;

public class SubsequenceWithSumK {
	public static void printSubsequenceWithSumK(int i,List <Integer> l,int[] arr, int s,int sum) {
		int n = arr.length;
		if(i == n) {
			if(s == sum) {
				System.out.println(l);
			}
		return;
		}
	l.add(arr[i]);
	s+=arr[i];
	printSubsequenceWithSumK(i+1,l,arr,s,sum);
	
	l.remove(l.size()-1);
	s-=arr[i];
	printSubsequenceWithSumK(i+1,l,arr,s,sum);
		
	}
	
	public static boolean PrintAnyOneSubsequenceWithSumK(int i,List<Integer> l,int[] arr, int k, int sum) {
		int n = arr.length;
		if(i == n) {
			if( k == sum) {
				System.out.println(l);
				return true;
			}
			return false;
		}
		l.add(arr[i]);
		k+=arr[i];
		if(PrintAnyOneSubsequenceWithSumK(i+1,l,arr,k,sum)== true) {
			return true;
		}
		
		l.remove(l.size()-1);
		k-=arr[i];
		if(PrintAnyOneSubsequenceWithSumK(i+1,l,arr,k,sum)== true) {
			return true;
		}
		 return false;	
	}
	
	public static int printcountSubsequenceWithSumK(int i, int[] arr,int k,int sum) {
		int n = arr.length;
		if(i == n) {
			if(k == sum) return 1;
			else return 0;
		}
		
		k+=arr[i];
		int l = printcountSubsequenceWithSumK(i+1,arr,k,sum);
		
		k-=arr[i];
		int r = printcountSubsequenceWithSumK(i+1,arr,k,sum);
		
		return l+r;
		
	}
	
	public static void main(String[] args) {
		int[] arr = {1,2,1};
		List<Integer> l = new ArrayList<>();
		printSubsequenceWithSumK(0,l,arr,0,2);
		PrintAnyOneSubsequenceWithSumK(0,l,arr,0,2);
		int sum= 2;
		System.out.println(printcountSubsequenceWithSumK(0,arr,0,sum));
	}

}
