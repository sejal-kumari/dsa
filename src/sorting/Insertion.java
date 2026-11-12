package sorting;

public class Insertion {
	public static int[] insertionSort(int[] arr) {
		int n = arr.length;
		for(int i = 0;i<=n-1;i++) {
			int j=i;
			while(j>0 && arr[j-1]>arr[j]) {
				int temp = arr[j-1];
				arr[j-1]= arr[j];
				arr[j]=temp;
				j--;
			}		
			
		}
		return arr;	
	}
	
	public static void printArray(int[] arr) {
		for(int numbers : arr) {
			System.out.print(numbers + " ");
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {9,14,15,12,6,8,13};
		printArray(insertionSort(arr));
	}

}
