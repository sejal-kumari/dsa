package sorting;

public class Selection {
	public static void main(String[] args) {
		int[] numbers = {13,46,24,52,20,9};
		printArray(selection_sort(numbers));	
	}
	
	public static void printArray(int[] arr) {
		for(int num : arr) {
			System.out.print(num + " ");
		}
	}
	
	public static int[] selection_sort(int[] arr) {
		int n = arr.length;
		for (int i = 0; i<=n-2;i++) {
			int minIndex = i;
			for (int j = i; j<=n-1;j++) {
				if (arr[minIndex]> arr[j]) {
					minIndex = j;	
				}	
			}
			int temp = arr[minIndex];
			arr[minIndex] = arr[i];
			arr[i] = temp;			
		}
		return arr;
	}

}
