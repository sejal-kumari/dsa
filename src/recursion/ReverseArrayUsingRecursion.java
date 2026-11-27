package recursion;

public class ReverseArrayUsingRecursion {
	public static int[] arrayReverse(int i, int j,int[] arr){
		if(i>=j) {
			return arr;
		}
		
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
		
		return arrayReverse(i+1,j-1,arr);		
	}
	
	public static void printArray(int[] arr) {
		for(int num : arr) {
			System.out.print(num + " " );
		}
		System.out.print("\n");
	}
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		printArray(arrayReverse(0,arr.length-1,arr));
		printArray(arrayReverse(0,arr));
	}
	
	//Reverse Array Using Single Variable
	public static int[] arrayReverse(int i,int[] arr) {
		int n = arr.length;
		
		if(i>= n/2) {
			return arr;
		}
		
		int temp = arr[i];
		arr[i] = arr[n-1-i];
		arr[n-1-i] = temp;
		
		return arrayReverse(i+1,arr);
		
		
		
		
		
	}
	

}
