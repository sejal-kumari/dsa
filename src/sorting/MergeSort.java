//T.C=O(nlogn),S.C =O(n)
package sorting;

public class MergeSort {
	public static void mergeSort(int[] arr, int low,int high) {
		if( low >= high) {
			return;}
			int mid = (low + high)/ 2;
			mergeSort(arr, low, mid);
			mergeSort(arr, mid+1, high);
			merge(arr, low, mid, high);
	}
	
	public static void merge(int[] arr, int low, int mid, int high) {
		int[] temp = new int[high - low + 1];
		int k = 0;
		int left = low;
		int right = mid+1;
		
		while(left <= mid && right <=high) {
			if(arr[left] <= arr[right]) {
				temp[k] = arr[left];
				k++;
				left++;
			}
			
			if(arr[right] <= arr[left]) {
				temp[k++] = arr[right++];
			}
		}
		
		while(left <= mid) {
			temp[k++] = arr[left++];
		}
		
		while(right <= high) {
			temp[k++] = arr[right++];
		}
		
		for(int i = low; i<= high;i++) {
			arr[i]= temp[i-low];
		}	
	}
	
	public static void main(String[] args) {
		int[] arr = {3,2,4,3,1};
		mergeSort(arr,0,arr.length-1);
		for( int x : arr ) {
			System.out.print(x + " ");
		}
			
	}   
}
